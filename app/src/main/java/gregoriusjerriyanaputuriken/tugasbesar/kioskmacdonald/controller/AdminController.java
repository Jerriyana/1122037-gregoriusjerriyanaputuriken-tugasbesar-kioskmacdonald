package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.controller;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.MenuItem;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.Order;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.OrderStatus;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.service.AdminService;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view.AdminView;

import java.util.List;

public class AdminController {
    private final AdminService service;
    private final AdminView view;

    public AdminController(AdminService service, AdminView view) {
        this.service = service;
        this.view = view;
    }

    public void start() { view.showLoginScreen(); }

    public void handleLogin(String username, String password) {
        if (service.authenticateAdmin(username, password)) {
            view.showDashboard();
            loadAllData();
        } else {
            view.showError("Login Gagal! Username atau Password salah.");
        }
    }

    public void loadAllData() {
        view.refreshOrderTable(service.getAllOrders());
        view.refreshMenuTable(service.getAllMenus());
    }

    public void markOrderAsFinished(int orderId) {
        Order order = service.getOrderById(orderId);
        if (order == null) return;
        
        // PERBAIKAN POIN 3: Validasi Exception jika pesanan sudah FINISHED
        if (order.getStatus() == OrderStatus.FINISHED) {
            view.showError("Gagal: Pesanan #" + orderId + " sudah berstatus FINISHED dan tidak bisa diubah lagi.");
            return;
        }

        if (service.updateOrderStatus(orderId, OrderStatus.FINISHED)) {
            view.showMessage("Order #" + orderId + " berhasil diselesaikan!");
            loadAllData(); 
        }
    }

    public String[] getCategoriesForDropdown() {
        return service.getCategoryArray();
    }

    public List<MenuItem> getAlaCarteMenus() {
        return service.getAlaCarteMenusOnly();
    }

    public void addAlaCarteMenu(String nama, String kategori, int harga) {
        service.addMenu(nama, kategori, harga);
        view.showMessage("Menu " + nama + " berhasil ditambahkan.");
        loadAllData();
    }

    public void addComboMenu(String nama, String kategori, int harga, List<Integer> bundledIds) {
        if (bundledIds.isEmpty()) {
            view.showError("Paket harus berisi minimal 1 menu Ala Carte!");
            return;
        }
        service.addComboMenu(nama, kategori, harga, bundledIds);
        view.showMessage("Menu Paket " + nama + " berhasil dirakit.");
        loadAllData();
    }

    public void updateMenuPrice(int menuId, int newPrice) {
        if (service.updateMenuPrice(menuId, newPrice)) {
            view.showMessage("Harga berhasil diubah.");
            loadAllData();
        } else {
            view.showError("Gagal mengubah harga.");
        }
    }

    public void deleteMenu(int menuId) {
        if (service.deleteMenu(menuId)) {
            view.showMessage("Menu berhasil dihapus.");
            loadAllData();
        }
    }
}
package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.controller;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.exception.MenuValidationException;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.exception.DatabaseOperationException;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.MenuItem;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.service.AdminService;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.utils.ImageUtil;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view.AdminPanel;
import java.io.File;
import java.util.List;

public class AdminController {
    private AdminService service;
    private AdminPanel view;

    public AdminController(AdminService service, AdminPanel view) {
        this.service = service;
        this.view = view;
    }

    public void start() {
        view.showLoginScreen();
    }

    public void handleLogin(String username, String password) {
        if (username.equals("admin") && password.equals("admin")) {
            view.showDashboard();
            loadAllData();
        } else {
            view.showError("Username atau password salah!");
        }
    }

    public void loadAllData() {
        view.refreshMenuTable(service.getAllMenus());
        view.refreshOrderTable(service.getAllOrders());
    }

    public String[] getCategoriesForDropdown() {
        return service.getUniqueCategories();
    }

    public String getOrderDetailsText(int orderId) {
        return service.getOrderDetails(orderId);
    }

    public List<MenuItem> getAlaCarteMenus() {
        return service.getAlaCarteMenusOnly();
    }

    public MenuItem getMenuById(int id) {
        return service.getMenuById(id);
    }

    public void addAlaCarteMenu(String nama, String kategori, int harga, File selectedFile) {
        if (service.isMenuNameExists(nama, -1)) {
            view.showError("Nama '" + nama + "' sudah terdaftar!");
            return;
        }

        String imgPath = "";
        if (selectedFile != null)
            imgPath = ImageUtil.copyImageToProject(selectedFile, nama);

        try {
            service.addMenu(nama, kategori, harga, imgPath);
            view.showMessage("Menu " + nama + " berhasil ditambahkan.");
            loadAllData();
        } catch (MenuValidationException e) {
            view.showError("Gagal menambahkan menu: " + e.getMessage());
        }
    }

    public void addComboMenu(String nama, String kategori, int harga, List<Integer> bundledIds, File selectedFile) {
        if (bundledIds.isEmpty()) {
            view.showError("Paket harus ada minimal 1 menu Ala Carte!");
            return;
        }
        if (service.isMenuNameExists(nama, -1)) {
            view.showError("Nama Paket '" + nama + "' sudah terdaftar!");
            return;
        }

        String imgPath = "";
        if (selectedFile != null)
            imgPath = ImageUtil.copyImageToProject(selectedFile, nama);

        try {
            service.addComboMenu(nama, kategori, harga, bundledIds, imgPath);
            view.showMessage("Menu Paket " + nama + " berhasil dirakit.");
            loadAllData();
        } catch (MenuValidationException e) {
            view.showError("Gagal merakit paket: " + e.getMessage());
        }
    }

    public void updateMenuDetails(int id, String name, String category, int price, String currentImagePath,
            File selectedFile) {
        if (service.isMenuNameExists(name, id)) {
            view.showError("Nama '" + name + "' dipakai menu lain!");
            return;
        }

        String finalPath = currentImagePath;
        if (selectedFile != null)
            finalPath = ImageUtil.copyImageToProject(selectedFile, name);

        if (service.updateMenuDetails(id, name, category, price, finalPath)) {
            view.showMessage("Detail berhasil diubah.");
            loadAllData();
        } else {
            view.showError("Gagal mengubah detail.");
        }
    }

    public void updateMenuPrice(int menuId, int newPrice) {
        if (service.updateMenuPrice(menuId, newPrice)) {
            view.showMessage("Harga diubah.");
            loadAllData();
        } else {
            view.showError("Gagal ubah harga.");
        }
    }

    public void deleteMenu(int menuId) {
        if (service.deleteMenu(menuId)) {
            view.showMessage("Menu dihapus.");
            loadAllData();
        } else {
            view.showError("Gagal hapus menu.");
        }
    }

    public void processOrderStatus(int orderId, String currentStatus) {
        if (currentStatus.equals("FINISHED")) {
            view.showError("Pesanan ini sudah selesai dan diserahkan!");
            return;
        }

        String nextStatus = currentStatus.equals("PENDING") ? "PAID" : "FINISHED";
        String successMsg = currentStatus.equals("PENDING")
                ? "Uang Tunai Diterima! Status menjadi PAID."
                : "Makanan Diserahkan! Status pesanan menjadi FINISHED.";

        try {
            if (service.updateOrderStatus(orderId, nextStatus)) {
                view.showMessage(successMsg);
                loadAllData();
            }
        } catch (DatabaseOperationException e) {
            view.showError("Terjadi kesalahan sistem: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
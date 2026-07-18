package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.controller;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.service.AdminService;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view.AdminView;

import java.util.ArrayList;
import java.util.List;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.OrderStatus;

public class AdminController {
    private final AdminService service;
    private final AdminView view;

    public AdminController(AdminService service, AdminView view) {
        this.service = service;
        this.view = view;
    }

    public void start() {
        String user = view.getStringInput("Username: ");
        String pass = view.getStringInput("Password: ");

        if (!service.authenticateAdmin(user, pass)) {
            view.showLoginFailedMessage();
            return;
        }

        boolean managing = true;
        while (managing) {
            view.displayAdminDashboard();
            int pilihan = view.getIntInput("Pilih aksi: ");

            switch (pilihan) {
                case 1 -> kelolaPesanan();
                case 2 -> view.displayAllMenus(service.getAllMenus());
                case 3 -> tambahMenuBaru();
                case 4 -> ubahHargaMenu();
                case 5 -> hapusMenu();
                case 0 -> {
                    managing = false;
                    view.showMessage("Berhasil logout dari Admin.");
                }
                default -> view.showMessage("Pilihan tidak valid.");
            }
        }
    }

    private void kelolaPesanan() {
        view.displayOrders(service.getAllOrders());
        int orderId = view.getIntInput("Masukkan ID Pesanan untuk diselesaikan (0 utk batal): ");
        if (orderId == 0) return;

        boolean success = service.updateOrderStatus(orderId, OrderStatus.FINISHED);
        if (success) {
            view.showMessage("Status pesanan " + orderId + " berhasil diupdate ke FINISHED.");
        } else {
            view.showMessage("Order ID tidak ditemukan.");
        }
    }

private void tambahMenuBaru() {
        // Tanya tipe menu agar rapi di layar
        int tipe = view.getIntInput("\n1. Menu Satuan (Ala Carte)\n2. Menu Paket (Combo Meal)\nPilih tipe menu: ");
        
        if (tipe != 1 && tipe != 2) {
            view.showMessage("Tipe tidak valid, dibatalkan.");
            return;
        }

        String nama = view.getStringInput("Nama Menu Baru: ");
        String kategori = view.getStringInput("Kategori (Misal: Burger, Minuman): ");
        int harga = view.getIntInput("Harga (Rp): ");

        if (harga < 0) {
            view.showMessage("Harga tidak valid!");
            return;
        }

        if (tipe == 1) {
            service.addMenu(nama, kategori, harga);
            view.showMessage("Menu Ala Carte [" + nama + "] berhasil ditambahkan.");
        } else {
            // Tampilkan HANYA menu satuan untuk dipilih
            view.showMessage("=== DAFTAR MENU SATUAN TERSEDIA ===");
            view.displayAllMenus(service.getAlaCarteMenusOnly()); 
            
            List<Integer> bundledIds = new ArrayList<>();
            boolean adding = true;
            
            view.showMessage("Masukkan ID item satuan untuk dimasukkan ke dalam paket.");
            while (adding) {
                int idItem = view.getIntInput("ID Item (0 utk selesai milih): ");
                if (idItem == 0) {
                    adding = false;
                } else {
                    bundledIds.add(idItem);
                }
            }
            
            if (bundledIds.isEmpty()) {
                view.showMessage("Gagal: Menu paket harus memiliki minimal 1 isi!");
                return;
            }
            
            service.addComboMenu(nama, kategori, harga, bundledIds);
            view.showMessage("Menu Paket Combo [" + nama + "] berhasil dirakit dan ditambahkan.");
        }
    }

    private void ubahHargaMenu() {
        view.displayAllMenus(service.getAllMenus());
        int menuId = view.getIntInput("Masukkan ID Menu yang harganya ingin diubah (0 utk batal): ");
        if (menuId == 0) return;

        int hargaBaru = view.getIntInput("Masukkan Harga Baru (Rp): ");
        if (hargaBaru < 0) {
            view.showMessage("Harga tidak valid!");
            return;
        }

        boolean success = service.updateMenuPrice(menuId, hargaBaru);
        if (success) {
            view.showMessage("Harga berhasil diubah.");
        } else {
            view.showMessage("ID Menu tidak ditemukan.");
        }
    }

    private void hapusMenu() {
        view.displayAllMenus(service.getAllMenus());
        int menuId = view.getIntInput("Masukkan ID Menu yang ingin dihapus (0 utk batal): ");
        if (menuId == 0) return;

        boolean success = service.deleteMenu(menuId);
        if (success) {
            view.showMessage("Menu berhasil dihapus.");
        } else {
            view.showMessage("ID Menu tidak ditemukan.");
        }
    }

    
}
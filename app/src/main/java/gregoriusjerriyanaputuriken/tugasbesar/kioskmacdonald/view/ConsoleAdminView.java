package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.MenuItem;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.Order;
import java.util.List;
import java.util.Scanner;

public class ConsoleAdminView implements AdminView {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void displayAdminDashboard() {
        System.out.println("\n=== DASHBOARD ADMIN ===");
        System.out.println("1. Lihat & Selesaikan Pesanan");
        System.out.println("2. Lihat Semua Menu");
        System.out.println("3. Tambah Menu Baru");
        System.out.println("4. Ubah Harga Menu");
        System.out.println("5. Hapus Menu");
        System.out.println("0. Logout");
    }

    @Override
    public void displayOrders(List<Order> orders) {
        System.out.println("\n=== DAFTAR PESANAN ===");
        if (orders.isEmpty()) System.out.println("Belum ada pesanan.");
        for (Order o : orders) {
            System.out.println("ID: " + o.getOrderId() + " | Status: " + o.getStatus() + " | Rp" + o.getTotal());
        }
    }

    @Override
    public void displayAllMenus(List<MenuItem> menus) {
        System.out.println("\n=== DAFTAR SEMUA MENU ===");
        for (MenuItem m : menus) {
            System.out.println(m.getId() + ". " + m.getName() + " - Rp" + m.getPrice() + " [" + m.getCategory() + "]");
        }
    }

    @Override
    public void showMessage(String msg) {
        System.out.println(">> " + msg);
    }

    @Override
    public void showLoginFailedMessage() {
        System.out.println(">> Login Gagal! Periksa kembali username dan password.");
    }

    @Override
    public int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    @Override
    public String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
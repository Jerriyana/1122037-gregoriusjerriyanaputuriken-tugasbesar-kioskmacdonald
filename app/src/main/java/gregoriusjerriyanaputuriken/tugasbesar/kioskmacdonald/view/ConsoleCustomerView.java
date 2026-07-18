package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.MenuItem;
import java.util.List;
import java.util.Scanner;

public class ConsoleCustomerView implements CustomerView {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void displayCategories(List<String> categories) {
        System.out.println("\n=== PILIH KATEGORI ===");
        for (int i = 0; i < categories.size(); i++) {
            System.out.println((i + 1) + ". " + categories.get(i));
        }
    }

    @Override
    public void displayMenu(List<MenuItem> menus) {
        System.out.println("\n=== KIOSK MCDONALD'S ===");
        for (MenuItem m : menus) {
            System.out.println(m.getId() + ". " + m.getName() + " - Rp" + m.getPrice() + " [" + m.getCategory() + "]");
        }
        System.out.println("0. Selesai & Bayar");
    }

    @Override
    public void displayCart(List<MenuItem> cart, int total) {
        System.out.println("\n=== KERANJANG ===");
        for (MenuItem m : cart) {
            System.out.println("- " + m.getName());
        }
        System.out.println("TOTAL: Rp" + total);
    }

    @Override
    public void displayPaymentMethods() {
        System.out.println("\n=== METODE PEMBAYARAN ===");
        System.out.println("1. QRIS\n2. Debit Card\n3. Credit Card\n4. Cash (Kasir)");
    }

    @Override
    public void showMessage(String msg) {
        System.out.println(">> " + msg);
    }

    @Override
    public void showInvalidChoiceMessage() {
        System.out.println(">> Pilihan tidak tersedia, coba lagi.");
    }

    @Override
    public void showItemAddedMessage(String itemName) {
        System.out.println(">> " + itemName + " masuk ke keranjang.");
    }

    @Override
    public void showPaymentSuccessMessage(int orderId) {
        System.out.println(">> Lunas! Nomor Pesanan Anda: " + orderId);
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
}
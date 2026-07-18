package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view;

import java.util.Scanner;

public class ConsoleMainView implements MainView {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void displayMainMenu() {
        System.out.println("\n=================================");
        System.out.println("      MESIN KIOSK MCDONALD       ");
        System.out.println("=================================");
        System.out.println("1. Masuk Layar Pemesanan (Customer)");
        System.out.println("2. Masuk Layar Dapur/Kelola (Admin)");
        System.out.println("3. Matikan Sistem Mesin");
    }

    @Override
    public void showShutdownMessage() {
        System.out.println(">> Sistem dimatikan. Sampai jumpa!");
    }

    @Override
    public void showInvalidChoiceMessage() {
        System.out.println(">> Pilihan tidak tersedia, coba lagi.");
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
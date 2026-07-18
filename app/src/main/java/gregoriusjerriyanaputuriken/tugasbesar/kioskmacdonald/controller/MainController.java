package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.controller;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view.MainView;

public class MainController {
    private final MainView view;
    private final CustomerController customerController;
    private final AdminController adminController;

    public MainController(MainView view, CustomerController customerController, AdminController adminController) {
        this.view = view;
        this.customerController = customerController;
        this.adminController = adminController;
    }

    public void startApp() {
        boolean isRunning = true;
        while (isRunning) {
            view.displayMainMenu();
            int pilihan = view.getIntInput("Pilih Mode Operasional: ");

            switch (pilihan) {
                case 1 -> customerController.start();
                case 2 -> adminController.start();
                case 3 -> {
                    isRunning = false;
                    view.showShutdownMessage();
                }
                default -> view.showInvalidChoiceMessage();
            }
        }
    }
}
package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.repository.MockDatabase;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.service.*;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view.*;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.controller.*;

public class App {
    public static void main(String[] args) {
        // 1. Inisialisasi Database Sentral
        MockDatabase database = new MockDatabase();

        // 2. Inisialisasi Service untuk masing-masing domain
        CustomerService customerService = new CustomerService(database);
        AdminService adminService = new AdminService(database);

        // 3. Inisialisasi View menggunakan Interface
        MainView mainView = new ConsoleMainView();
        CustomerView customerView = new ConsoleCustomerView();
        AdminView adminView = new ConsoleAdminView();

        // 4. Inisialisasi Sub-Controller
        CustomerController customerController = new CustomerController(customerService, customerView);
        AdminController adminController = new AdminController(adminService, adminView);

        // 5. Inisialisasi Main Controller dan jalankan
        MainController mainController = new MainController(mainView, customerController, adminController);
        mainController.startApp();
    }
}
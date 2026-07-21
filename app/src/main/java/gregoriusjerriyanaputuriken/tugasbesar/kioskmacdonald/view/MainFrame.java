package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.controller.AdminController;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.controller.CustomerController;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.service.AdminService;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.service.CustomerService;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private final JPanel mainContainer;
    private final CardLayout cardLayout;

    public MainFrame(CustomerService customerService, AdminService adminService) {
        setTitle("Kiosk McDonald's");
        setSize(1024, 768); // Diperlebar sedikit agar layarnya lebih lega
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);

        JPanel mainMenuPanel = createMainMenuPanel();

        // ==========================================
        // PERBAIKAN: Rakit PaymentPanel di sini
        // ==========================================
        CustomerPanel customerPanel = new CustomerPanel();
        PaymentPanel paymentPanel = new PaymentPanel();
        AdminPanel adminPanel = new AdminPanel(); // RAKIT PANEL ADMIN

        CustomerController customerController = new CustomerController(customerService, customerPanel);
        AdminController adminController = new AdminController(adminService, adminPanel); // RAKIT CONTROLLER ADMIN

        customerPanel.setController(customerController);
        paymentPanel.setController(customerController);
        adminPanel.setController(adminController); // SUNTIKKAN KE PANEL ADMIN

        mainContainer.add(mainMenuPanel, "MainMenu");
        mainContainer.add(customerPanel, "CustomerView");
        mainContainer.add(paymentPanel, "PaymentView");
        mainContainer.add(adminPanel, "AdminView"); // DAFTARKAN ADMIN VIEW KE LAYOUT

        customerController.initKiosk();
        adminController.start(); // Pastikan Admin start di layar Login

        add(mainContainer);
        cardLayout.show(mainContainer, "MainMenu");
    }

    private JPanel createMainMenuPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("Selamat Datang di McDonald's", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));

        JButton btnCustomer = new JButton("1. Mode Pelanggan");
        btnCustomer.setFont(new Font("Arial", Font.PLAIN, 18));

        JButton btnAdmin = new JButton("2. Mode Admin");
        btnAdmin.setFont(new Font("Arial", Font.PLAIN, 18));

        JButton btnExit = new JButton("0. Matikan Kiosk");
        btnExit.setBackground(new Color(200, 50, 50));
        btnExit.setForeground(Color.WHITE);

        btnCustomer.addActionListener(e -> cardLayout.show(mainContainer, "CustomerView"));
        btnAdmin.addActionListener(e -> cardLayout.show(mainContainer, "AdminView"));

        btnExit.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Mematikan sistem Kiosk...");
            System.exit(0);
        });

        gbc.gridy = 0;
        panel.add(lblTitle, gbc);
        gbc.gridy = 1;
        panel.add(btnCustomer, gbc);
        gbc.gridy = 2;
        panel.add(btnAdmin, gbc);
        gbc.gridy = 3;
        panel.add(btnExit, gbc);

        return panel;
    }
}
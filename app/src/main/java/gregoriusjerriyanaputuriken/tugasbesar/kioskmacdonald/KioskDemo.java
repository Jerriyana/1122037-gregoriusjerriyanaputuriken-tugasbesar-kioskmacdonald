package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class KioskDemo {
    public static void main(String[] args) {
        // Setup FlatLaf Theme
        FlatLightLaf.setup();

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("McDonald's Kiosk & Admin - Comprehensive Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);

            // Container Utama dengan CardLayout
            CardLayout cardLayout = new CardLayout();
            JPanel mainPanel = new JPanel(cardLayout);

            // =========================================================================
            // LAYAR 1: CUSTOMER KIOSK (Grid Menu, Search, & Cart Summary)
            // =========================================================================
            JPanel customerPanel = new JPanel(new BorderLayout(15, 15));
            customerPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

            // --- HEADER: Search Bar & Toggle Dine-In/Takeaway ---
            JPanel topBar = new JPanel(new BorderLayout(10, 10));

            // [FITUR 1: JTextField dengan Placeholder & Clear Button khas FlatLaf]
            JTextField txtSearch = new JTextField();
            txtSearch.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "🔍 Cari menu (misal: Big Mac)...");
            txtSearch.putClientProperty(FlatClientProperties.TEXT_FIELD_SHOW_CLEAR_BUTTON, true);
            topBar.add(txtSearch, BorderLayout.CENTER);

            // [FITUR 2: JRadioButton untuk Opsi Makan Di Mana]
            JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JRadioButton rbDineIn = new JRadioButton("Makan Di Sini", true);
            JRadioButton rbTakeAway = new JRadioButton("Bawa Pulang");
            ButtonGroup bgOrderType = new ButtonGroup();
            bgOrderType.add(rbDineIn);
            bgOrderType.add(rbTakeAway);
            typePanel.add(rbDineIn);
            typePanel.add(rbTakeAway);
            topBar.add(typePanel, BorderLayout.EAST);

            customerPanel.add(topBar, BorderLayout.NORTH);

            // --- CENTER: Grid Card Menu Makanan ---
            JPanel menuGrid = new JPanel(new GridLayout(2, 3, 15, 15));

            // [FITUR 3: Tombol Menu Bergaya Modern (Rounded Corners & Custom Style)]
            String[] sampleMenus = {"Big Mac\nRp 41.000", "PaNas 1\nRp 35.000", "McFlurry Oreo\nRp 14.000",
                                   "French Fries L\nRp 22.000", "Coca Cola L\nRp 15.000", "McNuggets 6pcs\nRp 30.000"};

            for (String item : sampleMenus) {
                JButton btnMenu = new JButton("<html><center>" + item.replace("\n", "<br><b>") + "</b></center></html>");
                // Bikin sudut tombol melengkung halus (arc: 15)
                btnMenu.putClientProperty(FlatClientProperties.STYLE, "arc: 15; font: 14");
                btnMenu.addActionListener(e -> 
                    JOptionPane.showMessageDialog(frame, "Ditambahkan ke keranjang!", "Informasi", JOptionPane.INFORMATION_MESSAGE)
                );
                menuGrid.add(btnMenu);
            }
            customerPanel.add(menuGrid, BorderLayout.CENTER);

            // --- BOTTOM: Cart Summary & Tombol Navigasi Admin ---
            JPanel bottomBar = new JPanel(new BorderLayout(10, 10));
            bottomBar.setBorder(new EmptyBorder(10, 0, 0, 0));

            JLabel lblCartStatus = new JLabel("Keranjang: 2 Item | Total: Rp 55.000");
            lblCartStatus.setFont(new Font("SansSerif", Font.BOLD, 14));
            bottomBar.add(lblCartStatus, BorderLayout.WEST);

            JPanel actionButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));

            // [FITUR 4: Tombol Aksen Merah McD (Round Pill Button)]
            JButton btnCheckout = new JButton("Checkout & Bayar (Mock) 🛒");
            btnCheckout.putClientProperty(FlatClientProperties.STYLE, 
                    "arc: 999; background: #DA291C; foreground: #FFFFFF; font: bold 13");
            
            // [FITUR 5: JOptionPane untuk Modal / Popup Pembayaran]
            btnCheckout.addActionListener(e -> {
                String[] options = {"QRIS", "Debit Card", "Cash (Kasir)"};
                int choice = JOptionPane.showOptionDialog(frame, 
                        "Pilih metode pembayaran mock:", 
                        "Metode Pembayaran", 
                        JOptionPane.DEFAULT_OPTION, 
                        JOptionPane.QUESTION_MESSAGE, 
                        null, options, options[0]);
                
                if (choice >= 0) {
                    JOptionPane.showMessageDialog(frame, ">> [MOCK] Pembayaran via " + options[choice] + " Berhasil!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                }
            });

            JButton btnToAdmin = new JButton("Layar Admin 🔒");
            btnToAdmin.addActionListener(e -> cardLayout.show(mainPanel, "ADMIN"));

            actionButtons.add(btnCheckout);
            actionButtons.add(btnToAdmin);
            bottomBar.add(actionButtons, BorderLayout.EAST);

            customerPanel.add(bottomBar, BorderLayout.SOUTH);

            // =========================================================================
            // LAYAR 2: ADMIN DASHBOARD (JTabbedPane, JTable, & Form Input)
            // =========================================================================
            JPanel adminPanel = new JPanel(new BorderLayout(10, 10));
            adminPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

            // Admin Header
            JPanel adminHeader = new JPanel(new BorderLayout());
            JLabel lblAdminTitle = new JLabel("DASHBOARD ADMIN / DAPUR");
            lblAdminTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
            JButton btnBackToCustomer = new JButton("<- Kembali ke Kiosk");
            btnBackToCustomer.addActionListener(e -> cardLayout.show(mainPanel, "CUSTOMER"));

            adminHeader.add(lblAdminTitle, BorderLayout.WEST);
            adminHeader.add(btnBackToCustomer, BorderLayout.EAST);
            adminPanel.add(adminHeader, BorderLayout.NORTH);

            // [FITUR 6: JTabbedPane untuk memisah Fitur Pesanan & Kelola Menu]
            JTabbedPane tabbedPane = new JTabbedPane();

            // TAB 1: Daftar Pesanan menggunakan JTable
            // [FITUR 7: JTable & DefaultTableModel untuk Tampilan Data Rapi]
            String[] tableColumns = {"Order ID", "Tipe", "Total", "Metode", "Status"};
            Object[][] tableData = {
                {1, "Dine In", "Rp 55.000", "QRIS", "PAID"},
                {2, "Take Away", "Rp 35.000", "CASH", "FINISHED"},
                {3, "Dine In", "Rp 41.000", "DEBIT", "PAID"}
            };
            DefaultTableModel tableModel = new DefaultTableModel(tableData, tableColumns);
            JTable orderTable = new JTable(tableModel);
            
            JPanel tabOrders = new JPanel(new BorderLayout(10, 10));
            tabOrders.setBorder(new EmptyBorder(10, 10, 10, 10));
            tabOrders.add(new JScrollPane(orderTable), BorderLayout.CENTER);

            JButton btnFinishOrder = new JButton("Selesaikan Pesanan Terpilih");
            btnFinishOrder.addActionListener(e -> {
                int selectedRow = orderTable.getSelectedRow();
                if (selectedRow != -1) {
                    tableModel.setValueAt("FINISHED", selectedRow, 4);
                    JOptionPane.showMessageDialog(frame, "Status pesanan diubah ke FINISHED!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Pilih baris pesanan dulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                }
            });
            tabOrders.add(btnFinishOrder, BorderLayout.SOUTH);

            // TAB 2: Form Input Tambah Menu Baru
            // [FITUR 8: Form Input Komplit (JTextField, JComboBox, JSpinner)]
            JPanel tabAddMenu = new JPanel(new GridBagLayout());
            tabAddMenu.setBorder(new EmptyBorder(20, 20, 20, 20));
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(8, 8, 8, 8);
            gbc.fill = GridBagConstraints.HORIZONTAL;

            // Input Nama Menu
            gbc.gridx = 0; gbc.gridy = 0;
            tabAddMenu.add(new JLabel("Nama Menu:"), gbc);
            gbc.gridx = 1;
            JTextField txtMenuName = new JTextField(15);
            tabAddMenu.add(txtMenuName, gbc);

            // Input Kategori (JComboBox)
            gbc.gridx = 0; gbc.gridy = 1;
            tabAddMenu.add(new JLabel("Kategori:"), gbc);
            gbc.gridx = 1;
            JComboBox<String> cbCategory = new JComboBox<>(new String[]{"Burger", "Ayam & Nasi", "Minuman", "Dessert"});
            tabAddMenu.add(cbCategory, gbc);

            // Input Harga (JSpinner)
            gbc.gridx = 0; gbc.gridy = 2;
            tabAddMenu.add(new JLabel("Harga (Rp):"), gbc);
            gbc.gridx = 1;
            JSpinner spinPrice = new JSpinner(new SpinnerNumberModel(20000, 0, 500000, 1000));
            tabAddMenu.add(spinPrice, gbc);

            // Tombol Submit
            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            JButton btnSaveMenu = new JButton("Simpan Menu Baru");
            btnSaveMenu.putClientProperty(FlatClientProperties.STYLE, "background: #2e7d32; foreground: #FFFFFF");
            btnSaveMenu.addActionListener(e -> 
                JOptionPane.showMessageDialog(frame, "Menu [" + txtMenuName.getText() + "] Berhasil Disimpan!")
            );
            tabAddMenu.add(btnSaveMenu, gbc);

            // Masukkan kedua tab ke JTabbedPane
            tabbedPane.addTab("📋 Kelola Pesanan (Table)", tabOrders);
            tabbedPane.addTab("➕ Tambah Menu (Form)", tabAddMenu);

            adminPanel.add(tabbedPane, BorderLayout.CENTER);

            // Register kedua layar ke CardLayout
            mainPanel.add(customerPanel, "CUSTOMER");
            mainPanel.add(adminPanel, "ADMIN");

            frame.add(mainPanel);
            frame.setVisible(true);
        });
    }
}
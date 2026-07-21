package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.controller.AdminController;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.MenuItem;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.Order;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AdminPanel extends JPanel implements AdminView {
    private AdminController controller;
    private final CardLayout cardLayout;

    private final JPanel loginPanel;
    private final JTextField txtUser;
    private final JPasswordField txtPass;

    private final JPanel dashboardPanel;
    private final JTable tableOrders;
    private final DefaultTableModel modelOrders;
    private final JTable tableMenus;
    private final DefaultTableModel modelMenus;

    public AdminPanel() {
        cardLayout = new CardLayout();
        setLayout(cardLayout);

        // ==========================================
        // 1. PANEL LOGIN (PERBAIKAN UI)
        // ==========================================
        loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBackground(Color.WHITE); // Background putih bersih
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.gridx = 0; gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblLogin = new JLabel("Admin Dashboard Login", SwingConstants.CENTER);
        lblLogin.setFont(new Font("Arial", Font.BOLD, 28));
        
        txtUser = new JTextField(20);
        txtUser.setFont(new Font("Arial", Font.PLAIN, 16));
        txtPass = new JPasswordField(20);
        txtPass.setFont(new Font("Arial", Font.PLAIN, 16));
        
        JButton btnLogin = new JButton("Login");
        btnLogin.setBackground(new Color(218, 41, 28));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 16));
        
        // PERBAIKAN Poin 6: Session Navigasi
        JButton btnBack = new JButton("Tutup Layar Admin (Ke Mode Kiosk)");
        btnBack.setFont(new Font("Arial", Font.PLAIN, 14));

        btnLogin.addActionListener(e -> {
            if (controller != null) controller.handleLogin(txtUser.getText(), new String(txtPass.getPassword()));
        });

        btnBack.addActionListener(e -> {
            CardLayout mainLayout = (CardLayout) getParent().getLayout();
            mainLayout.show(getParent(), "MainMenu");
        });

        gbc.gridy = 0; loginPanel.add(lblLogin, gbc);
        gbc.gridy = 1; loginPanel.add(new JLabel("Username:"), gbc);
        gbc.gridy = 2; loginPanel.add(txtUser, gbc);
        gbc.gridy = 3; loginPanel.add(new JLabel("Password:"), gbc);
        gbc.gridy = 4; loginPanel.add(txtPass, gbc);
        gbc.gridy = 5; loginPanel.add(btnLogin, gbc);
        gbc.gridy = 6; loginPanel.add(btnBack, gbc);

        // ==========================================
        // 2. PANEL DASHBOARD
        // ==========================================
        dashboardPanel = new JPanel(new BorderLayout());
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));

        // --- TAB A: KELOLA PESANAN ---
        JPanel orderTab = new JPanel(new BorderLayout(10, 10));
        orderTab.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        modelOrders = new DefaultTableModel(new String[]{"Order ID", "Status", "Metode Bayar", "Total (Rp)"}, 0);
        tableOrders = new JTable(modelOrders);
        tableOrders.setRowHeight(25); // Perbesar row table
        orderTab.add(new JScrollPane(tableOrders), BorderLayout.CENTER);

        JButton btnFinishOrder = new JButton("Tandai Pesanan Selesai (FINISHED)");
        btnFinishOrder.setFont(new Font("Arial", Font.BOLD, 14));
        btnFinishOrder.addActionListener(e -> {
            int row = tableOrders.getSelectedRow();
            if (row != -1 && controller != null) {
                controller.markOrderAsFinished((int) tableOrders.getValueAt(row, 0));
            } else {
                showMessage("Pilih baris pesanan terlebih dahulu.");
            }
        });
        orderTab.add(btnFinishOrder, BorderLayout.SOUTH);
        tabbedPane.addTab("Daftar Pesanan", orderTab);

        // --- TAB B: KELOLA MENU ---
        JPanel menuTab = new JPanel(new BorderLayout(10, 10));
        menuTab.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        modelMenus = new DefaultTableModel(new String[]{"Menu ID", "Nama Item", "Kategori", "Harga (Rp)"}, 0);
        tableMenus = new JTable(modelMenus);
        tableMenus.setRowHeight(25);
        menuTab.add(new JScrollPane(tableMenus), BorderLayout.CENTER);

        JPanel menuActions = new JPanel(new FlowLayout());
        JButton btnAddAlaCarte = new JButton("+ Tambah Ala Carte");
        JButton btnAddCombo = new JButton("+ Tambah Menu Paket");
        JButton btnEdit = new JButton("Ubah Harga");
        JButton btnDelete = new JButton("Hapus Menu");

        // ACTION: TAMBAH ALA CARTE (Poin 8, 9, 10, 11)
        btnAddAlaCarte.addActionListener(e -> {
            JTextField txtNama = new JTextField();
            JTextField txtHarga = new JTextField();
            
            // Poin 9: Dropdown Kategori yang bisa diketik
            JComboBox<String> cbKategori = new JComboBox<>(controller.getCategoriesForDropdown());
            cbKategori.setEditable(true);

            // Poin 11: Persiapan UI Upload Gambar
            JButton btnUpload = new JButton("Pilih File...");
            JLabel lblImageStatus = new JLabel("Belum ada gambar terpilih.");
            btnUpload.addActionListener(ev -> {
                JFileChooser chooser = new JFileChooser();
                if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                    lblImageStatus.setText(chooser.getSelectedFile().getName());
                }
            });
            JPanel imagePanel = new JPanel(new BorderLayout(5, 5));
            imagePanel.add(btnUpload, BorderLayout.WEST);
            imagePanel.add(lblImageStatus, BorderLayout.CENTER);

            Object[] msg = {
                "Nama Menu:", txtNama, 
                "Kategori (Pilih atau Ketik Baru):", cbKategori, 
                "Harga (Rp):", txtHarga,
                "Upload Gambar Menu (Opsional):", imagePanel
            };
            
            // Poin 10: PLAIN_MESSAGE menghilangkan tanda tanya (?)
            int opt = JOptionPane.showConfirmDialog(this, msg, "Tambah Menu Baru", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (opt == JOptionPane.OK_OPTION && controller != null) {
                try {
                    controller.addAlaCarteMenu(txtNama.getText(), cbKategori.getSelectedItem().toString(), Integer.parseInt(txtHarga.getText()));
                } catch (Exception ex) { showError("Input harga tidak valid!"); }
            }
        });

        // ACTION: TAMBAH COMBO MEAL (Poin 4)
        btnAddCombo.addActionListener(e -> {
            JTextField txtNama = new JTextField();
            JTextField txtKategori = new JTextField("Paket Hemat");
            JTextField txtHarga = new JTextField();

            // Ambil semua menu Ala Carte untuk dicentang
            List<MenuItem> alaCartes = controller.getAlaCarteMenus();
            JPanel checkboxPanel = new JPanel();
            checkboxPanel.setLayout(new BoxLayout(checkboxPanel, BoxLayout.Y_AXIS));
            List<JCheckBox> checkBoxes = new ArrayList<>();

            for (MenuItem item : alaCartes) {
                JCheckBox cb = new JCheckBox(item.getId() + " - " + item.getName() + " (Rp " + item.getPrice() + ")");
                cb.setActionCommand(String.valueOf(item.getId())); // Simpan ID di command
                checkBoxes.add(cb);
                checkboxPanel.add(cb);
            }
            JScrollPane scrollChecks = new JScrollPane(checkboxPanel);
            scrollChecks.setPreferredSize(new Dimension(300, 150));

            Object[] msg = {
                "Nama Paket:", txtNama, 
                "Kategori:", txtKategori,
                "Harga Paket (Rp):", txtHarga,
                "Pilih Isi Paket:", scrollChecks
            };

            int opt = JOptionPane.showConfirmDialog(this, msg, "Tambah Menu Paket", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (opt == JOptionPane.OK_OPTION && controller != null) {
                try {
                    List<Integer> selectedIds = new ArrayList<>();
                    for (JCheckBox cb : checkBoxes) {
                        if (cb.isSelected()) selectedIds.add(Integer.parseInt(cb.getActionCommand()));
                    }
                    controller.addComboMenu(txtNama.getText(), txtKategori.getText(), Integer.parseInt(txtHarga.getText()), selectedIds);
                } catch (Exception ex) { showError("Error saat merakit paket!"); }
            }
        });

        btnEdit.addActionListener(e -> {
            int row = tableMenus.getSelectedRow();
            if (row != -1 && controller != null) {
                int id = (int) tableMenus.getValueAt(row, 0);
                String hargaBaru = JOptionPane.showInputDialog(this, "Masukkan harga baru untuk " + tableMenus.getValueAt(row, 1) + ":");
                if (hargaBaru != null) {
                    try { controller.updateMenuPrice(id, Integer.parseInt(hargaBaru)); } 
                    catch (Exception ex) { showError("Input harga tidak valid!"); }
                }
            } else { showMessage("Pilih menu di tabel dulu."); }
        });

        btnDelete.addActionListener(e -> {
            int row = tableMenus.getSelectedRow();
            if (row != -1 && controller != null) {
                controller.deleteMenu((int) tableMenus.getValueAt(row, 0));
            } else { showMessage("Pilih menu di tabel dulu."); }
        });

        menuActions.add(btnAddAlaCarte);
        menuActions.add(btnAddCombo);
        menuActions.add(btnEdit);
        menuActions.add(btnDelete);
        menuTab.add(menuActions, BorderLayout.SOUTH);
        tabbedPane.addTab("Kelola Menu", menuTab);

        // HEADER DASHBOARD
        JPanel dashHeader = new JPanel(new BorderLayout());
        dashHeader.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel lblTitle = new JLabel("=== DASHBOARD ADMIN ===");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        dashHeader.add(lblTitle, BorderLayout.WEST);
        
        JPanel headerRight = new JPanel(new FlowLayout());
        
        // Poin 6: Tombol Switch tanpa Logout (Mempertahankan Sesi)
        JButton btnSwitch = new JButton("Ke Layar Kiosk");
        btnSwitch.addActionListener(e -> {
            CardLayout mainLayout = (CardLayout) getParent().getLayout();
            mainLayout.show(getParent(), "CustomerView"); // Pindah layar tanpa menghapus sesi login
        });
        
        JButton btnLogout = new JButton("Logout");
        btnLogout.setBackground(new Color(200, 50, 50));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.addActionListener(e -> {
            txtUser.setText(""); txtPass.setText(""); // Reset form saat benar-benar logout
            showLoginScreen();
            CardLayout mainLayout = (CardLayout) getParent().getLayout();
            mainLayout.show(getParent(), "MainMenu");
        });
        
        headerRight.add(btnSwitch);
        headerRight.add(btnLogout);
        dashHeader.add(headerRight, BorderLayout.EAST);

        dashboardPanel.add(dashHeader, BorderLayout.NORTH);
        dashboardPanel.add(tabbedPane, BorderLayout.CENTER);

        add(loginPanel, "LOGIN");
        add(dashboardPanel, "DASHBOARD");
    }

    public void setController(AdminController controller) { this.controller = controller; }

    @Override
    public void showLoginScreen() { cardLayout.show(this, "LOGIN"); }
    @Override
    public void showDashboard() { cardLayout.show(this, "DASHBOARD"); }

    @Override
    public void refreshOrderTable(List<Order> orders) {
        modelOrders.setRowCount(0); 
        for (Order o : orders) {
            modelOrders.addRow(new Object[]{o.getOrderId(), o.getStatus(), o.getPaymentMethod(), o.getTotal()});
        }
    }

    @Override
    public void refreshMenuTable(List<MenuItem> menus) {
        modelMenus.setRowCount(0); 
        for (MenuItem m : menus) {
            modelMenus.addRow(new Object[]{m.getId(), m.getName(), m.getCategory(), m.getPrice()});
        }
    }

    @Override
    public void showMessage(String msg) { JOptionPane.showMessageDialog(this, msg, "Info", JOptionPane.INFORMATION_MESSAGE); }
    @Override
    public void showError(String msg) { JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE); }
}
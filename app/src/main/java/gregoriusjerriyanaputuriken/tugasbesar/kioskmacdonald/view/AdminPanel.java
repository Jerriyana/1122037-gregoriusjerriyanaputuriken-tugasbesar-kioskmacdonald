package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.controller.AdminController;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.MenuItem;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.Order;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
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
    private final JTextArea txtOrderDetails;

    public AdminPanel() {
        cardLayout = new CardLayout();
        setLayout(cardLayout);
        
        loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBackground(new Color(245, 245, 245));

        JPanel loginBox = new JPanel(new GridBagLayout());
        loginBox.setPreferredSize(new Dimension(400, 350));
        loginBox.setBackground(Color.WHITE);
        loginBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1, true),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblLogin = new JLabel("Admin Dashboard", SwingConstants.CENTER);
        lblLogin.setFont(new Font("Segoe UI", Font.BOLD, 24));
        txtUser = new JTextField(20);
        txtPass = new JPasswordField(20);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBackground(new Color(218, 41, 28));
        btnLogin.setForeground(Color.WHITE);
        JButton btnBack = new JButton("Kembali ke Kiosk");

        btnLogin.addActionListener(e -> {
            if (controller != null)
                controller.handleLogin(txtUser.getText(), new String(txtPass.getPassword()));
        });
        btnBack.addActionListener(e -> ((CardLayout) getParent().getLayout()).show(getParent(), "MainMenu"));

        gbc.gridy = 0;
        loginBox.add(lblLogin, gbc);
        gbc.gridy = 1;
        loginBox.add(new JLabel("Username:"), gbc);
        gbc.gridy = 2;
        loginBox.add(txtUser, gbc);
        gbc.gridy = 3;
        loginBox.add(new JLabel("Password:"), gbc);
        gbc.gridy = 4;
        loginBox.add(txtPass, gbc);
        gbc.gridy = 5;
        loginBox.add(btnLogin, gbc);
        gbc.gridy = 6;
        loginBox.add(btnBack, gbc);

        loginPanel.add(loginBox);
        
        dashboardPanel = new JPanel(new BorderLayout());
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addChangeListener(e -> {
            if (controller != null)
                controller.loadAllData();
        });
        
        JPanel orderTab = new JPanel(new BorderLayout(10, 10));
        orderTab.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        modelOrders = new DefaultTableModel(new String[] { "ID", "Status", "Pembayaran", "Total (Rp)" }, 0);
        tableOrders = new JTable(modelOrders);
        tableOrders.setRowHeight(25);

        txtOrderDetails = new JTextArea("Klik baris pesanan di atas untuk melihat rincian item...");
        txtOrderDetails.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txtOrderDetails.setEditable(false);

        tableOrders.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tableOrders.getSelectedRow() != -1) {
                int orderId = (int) tableOrders.getValueAt(tableOrders.getSelectedRow(), 0);
                txtOrderDetails
                        .setText("=== Rincian Order #" + orderId + " ===\n" + controller.getOrderDetailsText(orderId));
            }
        });

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(tableOrders),
                new JScrollPane(txtOrderDetails));
        splitPane.setDividerLocation(300);
        orderTab.add(splitPane, BorderLayout.CENTER);

        JButton btnProcessOrder = new JButton("Proses Status Pesanan");
        btnProcessOrder.addActionListener(e -> {
            int row = tableOrders.getSelectedRow();
            if (row != -1 && controller != null) {
                int orderId = (int) tableOrders.getValueAt(row, 0);
                String currentStatus = tableOrders.getValueAt(row, 1).toString();

                controller.processOrderStatus(orderId, currentStatus);
                txtOrderDetails.setText("");
            } else {
                showMessage("Pilih pesanan di tabel terlebih dahulu.");
            }
        });
        orderTab.add(btnProcessOrder, BorderLayout.SOUTH);
        tabbedPane.addTab("Pesanan", orderTab);
        
        JPanel menuTab = new JPanel(new BorderLayout(10, 10));
        menuTab.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        modelMenus = new DefaultTableModel(new String[] { "ID", "Nama", "Kategori", "Harga (Rp)" }, 0);
        tableMenus = new JTable(modelMenus);
        tableMenus.setRowHeight(25);
        menuTab.add(new JScrollPane(tableMenus), BorderLayout.CENTER);

        JPanel menuActions = new JPanel(new FlowLayout());
        JButton btnAddAlaCarte = new JButton("+ Ala Carte");
        JButton btnAddCombo = new JButton("+ Paket");
        JButton btnEditPrice = new JButton("Ubah Harga");
        JButton btnEdit = new JButton("Ubah Detail");
        JButton btnDelete = new JButton("Hapus");

        btnAddAlaCarte.addActionListener(e -> {
            JTextField txtNama = new JTextField();
            JTextField txtHarga = new JTextField();
            JComboBox<String> cbKategori = new JComboBox<>(controller.getCategoriesForDropdown());
            cbKategori.setEditable(true);
            JButton btnUpload = new JButton("Pilih Gambar...");
            final File[] selectedFile = { null };
            btnUpload.addActionListener(evt -> {
                JFileChooser fc = new JFileChooser();
                fc.setFileFilter(new FileNameExtensionFilter("Images", "jpg", "png", "jpeg"));
                if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                    selectedFile[0] = fc.getSelectedFile();
                    btnUpload.setText(selectedFile[0].getName());
                }
            });

            Object[] msg = { "Nama Menu:", txtNama, "Kategori:", cbKategori, "Harga (Rp):", txtHarga, "Gambar:",
                    btnUpload };
            if (JOptionPane.showConfirmDialog(this, msg, "Tambah Menu",
                    JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION && controller != null) {
                try {
                    controller.addAlaCarteMenu(txtNama.getText(), cbKategori.getSelectedItem().toString(),
                            Integer.parseInt(txtHarga.getText()), selectedFile[0]);
                } catch (NumberFormatException ex) {
                    showError("Input harga harus berupa angka bulat!");
                }
            }
        });

        btnAddCombo.addActionListener(e -> {
            JTextField txtNama = new JTextField();
            JTextField txtHarga = new JTextField();
            JComboBox<String> cbKategori = new JComboBox<>(controller.getCategoriesForDropdown());
            cbKategori.setEditable(true);
            cbKategori.setSelectedItem("Paket Hemat");
            JButton btnUpload = new JButton("Pilih Gambar...");
            final File[] selectedFile = { null };
            btnUpload.addActionListener(evt -> {
                JFileChooser fc = new JFileChooser();
                fc.setFileFilter(new FileNameExtensionFilter("Images", "jpg", "png"));
                if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                    selectedFile[0] = fc.getSelectedFile();
                    btnUpload.setText(selectedFile[0].getName());
                }
            });

            JPanel cbPanel = new JPanel();
            cbPanel.setLayout(new BoxLayout(cbPanel, BoxLayout.Y_AXIS));
            List<JCheckBox> checks = new ArrayList<>();
            for (MenuItem item : controller.getAlaCarteMenus()) {
                JCheckBox cb = new JCheckBox(item.getId() + " - " + item.getName());
                cb.setActionCommand(String.valueOf(item.getId()));
                checks.add(cb);
                cbPanel.add(cb);
            }
            JScrollPane scroll = new JScrollPane(cbPanel);
            scroll.setPreferredSize(new Dimension(300, 150));

            Object[] msg = { "Nama Paket:", txtNama, "Kategori:", cbKategori, "Harga Paket:", txtHarga, "Gambar:",
                    btnUpload, "Isi:", scroll };
            if (JOptionPane.showConfirmDialog(this, msg, "Tambah Paket",
                    JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION && controller != null) {
                try {
                    List<Integer> ids = new ArrayList<>();
                    for (JCheckBox cb : checks)
                        if (cb.isSelected())
                            ids.add(Integer.parseInt(cb.getActionCommand()));
                    controller.addComboMenu(txtNama.getText(), cbKategori.getSelectedItem().toString(),
                            Integer.parseInt(txtHarga.getText()), ids, selectedFile[0]);
                } catch (NumberFormatException ex) {
                    showError("Harga paket harus berupa angka bulat!");
                }
            }
        });

        btnEditPrice.addActionListener(e -> {
            int row = tableMenus.getSelectedRow();
            if (row != -1 && controller != null) {
                String np = JOptionPane.showInputDialog(this, "Harga baru " + tableMenus.getValueAt(row, 1) + ":");
                if (np != null)
                    try {
                        controller.updateMenuPrice((int) tableMenus.getValueAt(row, 0), Integer.parseInt(np));
                    } catch (NumberFormatException ex) {
                        showError("Input harga harus berupa angka bulat!");
                    }
            } else
                showMessage("Pilih menu.");
        });

        btnEdit.addActionListener(e -> {
            int row = tableMenus.getSelectedRow();
            if (row != -1 && controller != null) {
                int id = (int) tableMenus.getValueAt(row, 0);
                MenuItem cur = controller.getMenuById(id);
                if (cur != null) {
                    JTextField txtNama = new JTextField(cur.getName());
                    JTextField txtHarga = new JTextField(String.valueOf(cur.getPrice()));
                    JComboBox<String> cbKategori = new JComboBox<>(controller.getCategoriesForDropdown());
                    cbKategori.setEditable(true);
                    cbKategori.setSelectedItem(cur.getCategory());
                    JButton btnUpload = new JButton("Ganti Gambar...");
                    final File[] selectedFile = { null };
                    btnUpload.addActionListener(evt -> {
                        JFileChooser fc = new JFileChooser();
                        fc.setFileFilter(new FileNameExtensionFilter("Images", "jpg", "png"));
                        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                            selectedFile[0] = fc.getSelectedFile();
                            btnUpload.setText(selectedFile[0].getName());
                        }
                    });

                    Object[] msg = { "Nama Menu:", txtNama, "Kategori:", cbKategori, "Harga:", txtHarga, "Gambar Baru:",
                            btnUpload };
                    if (JOptionPane.showConfirmDialog(this, msg, "Ubah Detail",
                            JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                        try {
                            controller.updateMenuDetails(id, txtNama.getText(), cbKategori.getSelectedItem().toString(),
                                    Integer.parseInt(txtHarga.getText()), cur.getImagePath(), selectedFile[0]);
                        } catch (NumberFormatException ex) {
                            showError("Input harga harus berupa angka bulat!");
                        }
                    }
                }
            } else
                showMessage("Pilih menu.");
        });

        btnDelete.addActionListener(e -> {
            int row = tableMenus.getSelectedRow();
            if (row != -1 && controller != null) {
                if (JOptionPane.showConfirmDialog(this, "Hapus?", "Konfirmasi",
                        JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
                    controller.deleteMenu((int) tableMenus.getValueAt(row, 0));
            } else
                showMessage("Pilih menu.");
        });

        menuActions.add(btnAddAlaCarte);
        menuActions.add(btnAddCombo);
        menuActions.add(btnEditPrice);
        menuActions.add(btnEdit);
        menuActions.add(btnDelete);
        menuTab.add(menuActions, BorderLayout.SOUTH);
        tabbedPane.addTab("Kelola Menu", menuTab);
        
        JPanel dashHeader = new JPanel(new BorderLayout());
        dashHeader.setBackground(Color.WHITE);
        dashHeader.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)));

        JLabel lblTitle = new JLabel("DASHBOARD ADMIN KIOSK");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setForeground(new Color(30, 30, 30));
        dashHeader.add(lblTitle, BorderLayout.WEST);

        JPanel headerRight = new JPanel(new FlowLayout());
        headerRight.setOpaque(false);
        JButton btnSwitch = new JButton("Ke Kiosk");
        btnSwitch.addActionListener(e -> ((CardLayout) getParent().getLayout()).show(getParent(), "CustomerView"));

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBackground(new Color(200, 50, 50));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.addActionListener(e -> {
            txtUser.setText("");
            txtPass.setText("");
            showLoginScreen();
            ((CardLayout) getParent().getLayout()).show(getParent(), "MainMenu");
        });

        headerRight.add(btnSwitch);
        headerRight.add(btnLogout);
        dashHeader.add(headerRight, BorderLayout.EAST);
        dashboardPanel.add(dashHeader, BorderLayout.NORTH);
        dashboardPanel.add(tabbedPane, BorderLayout.CENTER);

        add(loginPanel, "LOGIN");
        add(dashboardPanel, "DASHBOARD");
    }

    public void setController(AdminController controller) {
        this.controller = controller;
    }

    @Override
    public void showLoginScreen() {
        cardLayout.show(this, "LOGIN");
    }

    @Override
    public void showDashboard() {
        cardLayout.show(this, "DASHBOARD");
        if (controller != null) {
            controller.loadAllData();
        }
    }

    @Override
    public void refreshOrderTable(List<Order> orders) {
        modelOrders.setRowCount(0);
        for (Order o : orders)
            modelOrders.addRow(new Object[] { o.getOrderId(), o.getStatus(), o.getPaymentMethod(), o.getTotal() });
    }

    @Override
    public void refreshMenuTable(List<MenuItem> menus) {
        modelMenus.setRowCount(0);
        for (MenuItem m : menus)
            modelMenus.addRow(new Object[] { m.getId(), m.getName(), m.getCategory(), m.getPrice() });
    }

    @Override
    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Info", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
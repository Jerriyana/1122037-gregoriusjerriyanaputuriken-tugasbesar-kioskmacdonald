package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.controller.CustomerController;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.MenuItem;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

public class CustomerPanel extends JPanel implements CustomerView {
    private CustomerController controller;

    private final JPanel categoryContainer;
    private final JPanel menuContainer;
    private final JPanel cartListPanel;
    private final JLabel lblTotal;

    public CustomerPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- 1. KIRI: KATEGORI ---
        categoryContainer = new JPanel();
        categoryContainer.setLayout(new BoxLayout(categoryContainer, BoxLayout.Y_AXIS));
        JScrollPane scrollCategory = new JScrollPane(categoryContainer);
        scrollCategory.setPreferredSize(new Dimension(160, 0));
        scrollCategory.setBorder(BorderFactory.createTitledBorder("Kategori"));
        add(scrollCategory, BorderLayout.WEST);

        // --- 2. TENGAH: MENU ---
        menuContainer = new JPanel(new GridLayout(0, 3, 15, 15)); 
        JScrollPane scrollMenu = new JScrollPane(menuContainer);
        scrollMenu.setBorder(BorderFactory.createTitledBorder("Daftar Menu"));
        add(scrollMenu, BorderLayout.CENTER);

        // --- 3. BAWAH: KERANJANG BELANJA ---
        JPanel bottomCartPanel = new JPanel(new BorderLayout(10, 5));
        bottomCartPanel.setPreferredSize(new Dimension(0, 180)); // Dipertinggi sedikit
        bottomCartPanel.setBorder(BorderFactory.createTitledBorder("Keranjang Belanja Anda"));

        cartListPanel = new JPanel();
        cartListPanel.setLayout(new BoxLayout(cartListPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollCart = new JScrollPane(cartListPanel);
        bottomCartPanel.add(scrollCart, BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        actionPanel.setPreferredSize(new Dimension(250, 0));

        lblTotal = new JLabel("Total: Rp 0", SwingConstants.CENTER);
        lblTotal.setFont(new Font("Arial", Font.BOLD, 18));

        JButton btnCheckout = new JButton("BAYAR (CHECKOUT)");
        btnCheckout.setFont(new Font("Arial", Font.BOLD, 14));
        btnCheckout.setBackground(new Color(218, 41, 28));
        btnCheckout.setForeground(Color.WHITE);

        btnCheckout.addActionListener(e -> {
            if (controller != null) {
                if (controller.getCart().isEmpty()) {
                    showMessage("Keranjang masih kosong!");
                    return;
                }
                Container parent = getParent();
                for (Component comp : parent.getComponents()) {
                    if (comp instanceof PaymentPanel) {
                        ((PaymentPanel) comp).updatePayTotal(controller.getCartTotal());
                        break;
                    }
                }
                CardLayout cl = (CardLayout) parent.getLayout();
                cl.show(parent, "PaymentView"); // Pindah ke Payment Panel
            }
        });

        JButton btnBack = new JButton("⬅ Batal & Keluar");
        btnBack.addActionListener(e -> {
            CardLayout cl = (CardLayout) getParent().getLayout();
            cl.show(getParent(), "MainMenu");
        });

        actionPanel.add(lblTotal);
        actionPanel.add(btnCheckout);
        actionPanel.add(btnBack);

        bottomCartPanel.add(actionPanel, BorderLayout.EAST);
        add(bottomCartPanel, BorderLayout.SOUTH);
    }

    public void setController(CustomerController controller) {
        this.controller = controller;
    }

@Override
    public void displayCategories(List<String> categories) {
        categoryContainer.removeAll();
        
        for (String cat : categories) {
            JPanel catCard = new JPanel(new BorderLayout());
            
            // KUNCI PERBAIKAN: Paksa ukuran agar kotak tidak tergencet/gepeng
            catCard.setPreferredSize(new Dimension(140, 110));
            catCard.setMaximumSize(new Dimension(140, 110)); 
            catCard.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            
            JLabel imgPlaceholder = new JLabel("[Image " + cat + "]", SwingConstants.CENTER);
            imgPlaceholder.setOpaque(true);
            imgPlaceholder.setBackground(new Color(220, 220, 220));

            JButton btnCat = new JButton(cat);
            btnCat.setFocusPainted(false);
            btnCat.addActionListener(e -> {
                if (controller != null) controller.loadMenuByCategory(cat);
            });

            catCard.add(imgPlaceholder, BorderLayout.CENTER);
            catCard.add(btnCat, BorderLayout.SOUTH);

            categoryContainer.add(catCard);
            categoryContainer.add(Box.createRigidArea(new Dimension(0, 10)));
        }
        
        // KUNCI PERBAIKAN: Dorong semua kotak ke atas agar sisa ruang kosong diabaikan
        categoryContainer.add(Box.createVerticalGlue());
        
        categoryContainer.revalidate();
        categoryContainer.repaint();
    }

    @Override
    public void displayMenu(List<MenuItem> menus) {
        menuContainer.removeAll();
        for (MenuItem item : menus) {
            JPanel itemCard = new JPanel(new BorderLayout(0, 5));
            itemCard.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
            itemCard.setBackground(Color.WHITE);

            // PERBAIKAN PROPORSI: Kotak Image menempati ruang paling besar (CENTER)
            JLabel imgPlaceholder = new JLabel("[Kotak Image]", SwingConstants.CENTER);
            imgPlaceholder.setOpaque(true);
            imgPlaceholder.setBackground(new Color(230, 230, 230));
            itemCard.add(imgPlaceholder, BorderLayout.CENTER); 

            // Panel khusus untuk Teks dan Tombol di bagian bawah (SOUTH)
            JPanel bottomInfo = new JPanel(new BorderLayout());
            bottomInfo.setBackground(Color.WHITE);
            
            // PERBAIKAN FONT: Menggunakan DarkGreen (#006400) agar lebih kontras
            JLabel lblName = new JLabel("<html><center><b>" + item.getName() + "</b><br><font color='#006400'>Rp " 
                    + item.getPrice() + "</font></center></html>", SwingConstants.CENTER);
            lblName.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));

            JButton btnAdd = new JButton("+ Tambah");
            btnAdd.setBackground(new Color(255, 199, 44)); // Kuning McD
            btnAdd.addActionListener(e -> {
                if (controller != null) controller.handleAddToCart(item);
            });

            bottomInfo.add(lblName, BorderLayout.CENTER);
            bottomInfo.add(btnAdd, BorderLayout.SOUTH);

            itemCard.add(bottomInfo, BorderLayout.SOUTH);
            menuContainer.add(itemCard);
        }
        menuContainer.revalidate();
        menuContainer.repaint();
    }

    @Override
    public void updateCartDisplay(List<MenuItem> cart, int total) {
        cartListPanel.removeAll(); 

        // PERBAIKAN KERANJANG: Menggabungkan item yang sama menjadi Kuantitas (Qty)
        Map<MenuItem, Integer> itemCounts = new LinkedHashMap<>();
        for (MenuItem item : cart) {
            itemCounts.put(item, itemCounts.getOrDefault(item, 0) + 1);
        }

        for (Map.Entry<MenuItem, Integer> entry : itemCounts.entrySet()) {
            MenuItem item = entry.getKey();
            int qty = entry.getValue();

            JPanel row = new JPanel(new BorderLayout(5, 5));
            row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
            row.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5));

            // Menampilkan format: Nama Item (x2) - Harga Subtotal
            JLabel lblItem = new JLabel("• " + item.getName() + " (x" + qty + ") - Rp " + (item.getPrice() * qty));
            lblItem.setFont(new Font("Arial", Font.PLAIN, 14));
            
            // Panel kecil untuk kumpulan tombol [-] [Qty] [+]
            JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
            
            JButton btnMinus = new JButton("-");
            btnMinus.setMargin(new Insets(2, 6, 2, 6));
            btnMinus.addActionListener(e -> {
                if (controller != null) controller.handleRemoveFromCart(item); 
            });

            JLabel lblQty = new JLabel(String.valueOf(qty), SwingConstants.CENTER);
            lblQty.setPreferredSize(new Dimension(20, 20));

            JButton btnPlus = new JButton("+");
            btnPlus.setMargin(new Insets(2, 6, 2, 6));
            btnPlus.addActionListener(e -> {
                if (controller != null) controller.handleAddToCart(item);
            });

            btnPanel.add(btnMinus);
            btnPanel.add(lblQty);
            btnPanel.add(btnPlus);

            row.add(lblItem, BorderLayout.CENTER);
            row.add(btnPanel, BorderLayout.EAST);
            
            cartListPanel.add(row);
        }

        lblTotal.setText("Total: Rp " + total);
        
        cartListPanel.revalidate();
        cartListPanel.repaint();
    }

    @Override
    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    @Override
    public void showPaymentSuccessMessage(int orderId) {
        JOptionPane.showMessageDialog(this,
                "Pembayaran Berhasil!\nNomor Pesanan Anda: #" + orderId + "\nSilakan ambil struk.",
                "Transaksi Sukses", JOptionPane.INFORMATION_MESSAGE);

        CardLayout cl = (CardLayout) getParent().getLayout();
        cl.show(getParent(), "MainMenu");
    }
}
package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.controller.CustomerController;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.exception.PaymentValidationException;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.PaymentMethod;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class PaymentPanel extends JPanel {
    private CustomerController controller;
    private final JLabel lblTotal;

    public PaymentPanel() {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JPanel topPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        JLabel lblTitle = new JLabel("PILIH METODE PEMBAYARAN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 26));

        lblTotal = new JLabel("Total Tagihan: Rp 0", SwingConstants.CENTER);
        lblTotal.setFont(new Font("Arial", Font.BOLD, 22));
        lblTotal.setForeground(new Color(200, 30, 30));

        topPanel.add(lblTitle);
        topPanel.add(lblTotal);
        add(topPanel, BorderLayout.NORTH);

        JPanel methodsGrid = new JPanel(new GridLayout(2, 2, 20, 20));

        for (PaymentMethod method : PaymentMethod.values()) {
            String cleanName = method.name().replace("_", " ");
            JButton btnMethod = new JButton(cleanName);

            btnMethod.setFont(new Font("Arial", Font.BOLD, 18));
            btnMethod.setBackground(Color.WHITE);
            btnMethod.setFocusPainted(false);
            btnMethod.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));

            btnMethod.setVerticalTextPosition(SwingConstants.BOTTOM);
            btnMethod.setHorizontalTextPosition(SwingConstants.CENTER);
            btnMethod.setIconTextGap(10);

            String imgFileName = "images/" + method.name().toLowerCase() + ".png";
            File f = new File(imgFileName);
            if (f.exists()) {
                ImageIcon icon = new ImageIcon(f.getAbsolutePath());
                Image img = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                btnMethod.setIcon(new ImageIcon(img));
            } else {
                btnMethod.setText("<html><center>[No Image]<br>" + cleanName + "</center></html>");
            }

            btnMethod.addActionListener(e -> {
                if (controller != null) {
                    boolean paymentSuccess = false;

                    if (method == PaymentMethod.CASH) {
                        Object[] options = { "Ya, Cetak Struk", "Tidak, Kembali" };
                        int choice = JOptionPane.showOptionDialog(this,
                                "Anda memilih bayar Tunai.\nPastikan Anda membayar di kasir setelah struk keluar.\nLanjutkan?",
                                "Konfirmasi Tunai", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE,
                                null, options, options[0]);
                        if (choice == JOptionPane.YES_OPTION)
                            paymentSuccess = true;

                    } else if (method == PaymentMethod.QRIS) {
                        JPanel qrPanel = new JPanel(new BorderLayout(10, 10));
                        JLabel qrMock = new JLabel("KOTAK QR CODE", SwingConstants.CENTER);
                        qrMock.setPreferredSize(new Dimension(200, 200));
                        qrMock.setOpaque(true);
                        qrMock.setBackground(Color.BLACK);
                        qrMock.setForeground(Color.WHITE);
                        qrPanel.add(new JLabel("Silakan Scan QRIS ini dengan HP Anda:", SwingConstants.CENTER),
                                BorderLayout.NORTH);
                        qrPanel.add(qrMock, BorderLayout.CENTER);

                        Object[] options = { "Simulate Success", "Batal" };
                        int choice = JOptionPane.showOptionDialog(this, qrPanel, "Proses QRIS",
                                JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
                        if (choice == JOptionPane.YES_OPTION)
                            paymentSuccess = true;

                    } else {
                        Object[] swipeOptions = { "Simulasi Gesek/Tap", "Batal" };
                        int swipeChoice = JOptionPane.showOptionDialog(this,
                                "Silakan gesek/tap kartu " + cleanName + " Anda pada mesin EDC di bawah layar.",
                                "EDC Machine Mock", JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE,
                                null, swipeOptions, swipeOptions[0]);

                        if (swipeChoice == JOptionPane.YES_OPTION) {
                            String pin = JOptionPane.showInputDialog(this, "Kartu terbaca. Masukkan 6 Digit PIN Angka:",
                                    "Input PIN", JOptionPane.QUESTION_MESSAGE);

                            try {
                                controller.validateCardPin(pin);

                                JOptionPane.showMessageDialog(this, "PIN Diterima. Transaksi Disetujui!", "EDC Sukses",
                                        JOptionPane.INFORMATION_MESSAGE);
                                paymentSuccess = true;

                            } catch (PaymentValidationException ex) {
                                JOptionPane.showMessageDialog(this, "Validasi Ditolak: " + ex.getMessage(),
                                        "Input Error",
                                        JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    }

                    if (paymentSuccess) {
                        controller.handleCheckout(method);
                    }
                }
            });

            methodsGrid.add(btnMethod);
        }
        add(methodsGrid, BorderLayout.CENTER);

        JButton btnCancel = new JButton("⬅ Batal & Kembali ke Keranjang");
        btnCancel.setFont(new Font("Arial", Font.BOLD, 16));
        btnCancel.setPreferredSize(new Dimension(0, 50));
        btnCancel.addActionListener(e -> {
            CardLayout cl = (CardLayout) getParent().getLayout();
            cl.show(getParent(), "CustomerView");
        });
        add(btnCancel, BorderLayout.SOUTH);
    }

    public void setController(CustomerController controller) {
        this.controller = controller;
    }

    public void updatePayTotal(int total) {
        lblTotal.setText("Total Tagihan: Rp " + total);
    }
}
package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.controller.CustomerController;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.PaymentMethod;

import javax.swing.*;
import java.awt.*;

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
            JButton btnMethod = new JButton("<html><center>[Icon " + method.name() + "]<br>" + method.name() + "</center></html>");
            btnMethod.setFont(new Font("Arial", Font.BOLD, 18));
            btnMethod.setBackground(Color.WHITE);
            btnMethod.setFocusPainted(false);
            btnMethod.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));

            btnMethod.addActionListener(e -> {
                if (controller != null) {
                    boolean paymentSuccess = false;

                    // 1. SKENARIO CASH
                    if (method == PaymentMethod.CASH) {
                        Object[] options = {"Ya, Cetak Struk", "Tidak, Kembali"};
                        int choice = JOptionPane.showOptionDialog(this,
                                "Anda memilih bayar Tunai.\nPastikan Anda membayar di kasir setelah struk keluar.\nLanjutkan?",
                                "Konfirmasi Tunai", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE,
                                null, options, options[0]);
                        if (choice == JOptionPane.YES_OPTION) paymentSuccess = true;

                    // 2. SKENARIO QRIS
                    } else if (method == PaymentMethod.QRIS) {
                        JPanel qrPanel = new JPanel(new BorderLayout(10, 10));
                        JLabel qrMock = new JLabel("KOTAK QR CODE", SwingConstants.CENTER);
                        qrMock.setPreferredSize(new Dimension(200, 200));
                        qrMock.setOpaque(true);
                        qrMock.setBackground(Color.BLACK);
                        qrMock.setForeground(Color.WHITE);
                        qrPanel.add(new JLabel("Silakan Scan QRIS ini dengan HP Anda:", SwingConstants.CENTER), BorderLayout.NORTH);
                        qrPanel.add(qrMock, BorderLayout.CENTER);

                        Object[] options = {"Simulate Success", "Batal"};
                        int choice = JOptionPane.showOptionDialog(this, qrPanel, "Proses QRIS",
                                JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
                        if (choice == JOptionPane.YES_OPTION) paymentSuccess = true;

                    // 3. SKENARIO KARTU (DEBIT/KREDIT)
                    } else {
                        // Tahap 1: Gesek Kartu
                        Object[] swipeOptions = {"Simulasi Gesek/Tap", "Batal"};
                        int swipeChoice = JOptionPane.showOptionDialog(this,
                                "Silakan gesek/tap kartu " + method.name() + " Anda pada mesin EDC di bawah layar.",
                                "EDC Machine Mock", JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE,
                                null, swipeOptions, swipeOptions[0]);

                        // Tahap 2: Input PIN (Jika berhasil gesek)
                        if (swipeChoice == JOptionPane.YES_OPTION) {
                            String pin = JOptionPane.showInputDialog(this, "Kartu terbaca. Masukkan 6 Digit PIN:", "Input PIN", JOptionPane.QUESTION_MESSAGE);
                            if (pin != null && !pin.trim().isEmpty()) {
                                JOptionPane.showMessageDialog(this, "PIN Diterima. Transaksi Disetujui!", "EDC Sukses", JOptionPane.INFORMATION_MESSAGE);
                                paymentSuccess = true;
                            } else {
                                JOptionPane.showMessageDialog(this, "Transaksi Dibatalkan / PIN Kosong", "Batal", JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    }

                    // Eksekusi jika sukses
                    if (paymentSuccess) controller.handleCheckout(method);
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

    public void setController(CustomerController controller) { this.controller = controller; }
    public void updatePayTotal(int total) { lblTotal.setText("Total Tagihan: Rp " + total); }
}
package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald;

import com.formdev.flatlaf.FlatLightLaf;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.repository.MockDatabase;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.service.AdminService;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.service.CustomerService;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view.MainFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) {
        // 1. Setup Tema Modern FlatLaf (Bungkus dengan Try-Catch)
        try {
            // Menggunakan UIManager standar Java agar exception bisa ditangkap
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Gagal memuat tema FlatLaf. Jatuh ke tema bawaan Java OS.");
            // Program TIDAK dihentikan. Biar pakai tema jelek yang penting jalan.
        }

        // 2. Inisialisasi Database & Layer Service (Bungkus Try-Catch untuk error fatal)
        try {
            MockDatabase database = new MockDatabase();
            CustomerService customerService = new CustomerService(database);
            AdminService adminService = new AdminService(database);

            // 3. Jalankan GUI Swing secara Thread-Safe di Event Dispatch Thread (EDT)
            SwingUtilities.invokeLater(() -> {
                try {
                    // MainFrame adalah pusat perakitan kita nanti
                    MainFrame mainFrame = new MainFrame(customerService, adminService);
                    mainFrame.setVisible(true);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, 
                        "Terjadi kesalahan fatal saat memuat layar utama:\n" + e.getMessage(), 
                        "Fatal Error", JOptionPane.ERROR_MESSAGE);
                    e.printStackTrace();
                }
            });

        } catch (Exception e) {
            System.err.println("Sistem gagal menyala! Gagal memuat database atau service.");
            e.printStackTrace();
        }
    }
}
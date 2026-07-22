package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald;

import com.formdev.flatlaf.FlatLightLaf;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.service.AdminService;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.service.CustomerService;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view.MainFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) {        
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Gagal memuat tema FlatLaf. Jatuh ke tema bawaan Java OS.");
        }        
        try {
            CustomerService customerService = new CustomerService(); 
            AdminService adminService = new AdminService();
            
            SwingUtilities.invokeLater(() -> {
                try {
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
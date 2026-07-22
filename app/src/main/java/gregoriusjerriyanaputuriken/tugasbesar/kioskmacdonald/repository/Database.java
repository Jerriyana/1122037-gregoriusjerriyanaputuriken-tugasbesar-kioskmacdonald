package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    public static final String URL = "jdbc:postgresql://" + AppConfig.HOST + ":" + AppConfig.PORT + "/"
            + AppConfig.DATABASE;
    
    private static Connection instance = null;    
    private Database() {}    
    public static Connection connect() {
        try {                        
            if (instance == null || instance.isClosed()) {
                instance = DriverManager.getConnection(URL, AppConfig.USER, AppConfig.PASSWORD);
                System.out.println("LOG: Membuka Koneksi Database Baru (Singleton Terpanggil)");
            }
        } catch (SQLException e) {
            System.err.println("Koneksi Database Gagal! Pastikan PostgreSQL menyala dan kredensial benar.");
            e.printStackTrace();
        }
        return instance; 
    }
}
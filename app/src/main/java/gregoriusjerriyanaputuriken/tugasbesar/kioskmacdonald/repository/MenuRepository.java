package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.repository;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.exception.MenuValidationException;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.AlaCarteItem;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.ComboMeal;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.MenuItem;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MenuRepository {

    public static boolean isMenuNameExists(String name, int excludeId) {
        String sql = "SELECT COUNT(*) FROM menus WHERE LOWER(name) = LOWER(?) AND id != ?";
        Connection c = Database.connect();
        try (PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, name);
            s.setInt(2, excludeId);
            try (ResultSet rs = s.executeQuery()) {
                if (rs.next())
                    return rs.getInt(1) > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static List<MenuItem> getAllMenus() {
        List<MenuItem> menus = new ArrayList<>();
        Map<Integer, AlaCarteItem> alaCarteMap = new HashMap<>();
        Connection c = Database.connect();

        String sqlAlaCarte = "SELECT * FROM menus WHERE menu_type = 'ALACARTE' ORDER BY id ASC";
        try (PreparedStatement s = c.prepareStatement(sqlAlaCarte);
                ResultSet rs = s.executeQuery()) {
            while (rs.next()) {
                AlaCarteItem item = new AlaCarteItem(rs.getInt("id"), rs.getString("name"),
                        rs.getString("category"), rs.getInt("price"), rs.getString("image_path"));
                menus.add(item);
                alaCarteMap.put(item.getId(), item);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        String sqlCombo = "SELECT * FROM menus WHERE menu_type = 'COMBO' ORDER BY id ASC";
        try (PreparedStatement s = c.prepareStatement(sqlCombo);
                ResultSet rs = s.executeQuery()) {
            while (rs.next()) {
                int comboId = rs.getInt("id");
                List<AlaCarteItem> bundled = new ArrayList<>();
                String sqlDetail = "SELECT alacarte_id FROM combo_details WHERE combo_id = ?";
                try (PreparedStatement sDetail = c.prepareStatement(sqlDetail)) {
                    sDetail.setInt(1, comboId);
                    try (ResultSet rsDetail = sDetail.executeQuery()) {
                        while (rsDetail.next()) {
                            int aId = rsDetail.getInt("alacarte_id");
                            if (alaCarteMap.containsKey(aId)) {
                                bundled.add(alaCarteMap.get(aId));
                            }
                        }
                    }
                }
                menus.add(new ComboMeal(comboId, rs.getString("name"),
                        rs.getString("category"), rs.getInt("price"), bundled, rs.getString("image_path")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return menus;
    }

    public static String[] getUniqueCategories() {
        List<String> cats = new ArrayList<>();
        String sql = "SELECT DISTINCT category FROM menus ORDER BY category";
        Connection c = Database.connect();
        try (PreparedStatement s = c.prepareStatement(sql);
                ResultSet rs = s.executeQuery()) {
            while (rs.next())
                cats.add(rs.getString("category"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return cats.toArray(new String[0]);
    }

    public static void addAlaCarteMenu(String name, String category, int price, String imagePath)
            throws MenuValidationException {
        if (price < 0)
            throw new MenuValidationException("Harga tidak boleh minus!");

        String sql = "INSERT INTO menus (name, category, price, menu_type, image_path) VALUES (?, ?, ?, 'ALACARTE', ?)";
        Connection c = Database.connect();
        try (PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, name);
            s.setString(2, category);
            s.setInt(3, price);
            s.setString(4, imagePath);
            s.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void addComboMenu(String name, String category, int price, List<Integer> bundledIds, String imagePath)
            throws MenuValidationException {
        if (bundledIds == null || bundledIds.isEmpty())
            throw new MenuValidationException("Paket Combo minimal harus berisi 1 menu!");

        Connection conn = Database.connect();
        try {
            conn.setAutoCommit(false);
            String sqlMenu = "INSERT INTO menus (name, category, price, menu_type, image_path) VALUES (?, ?, ?, 'COMBO', ?)";
            int newId = -1;
            try (PreparedStatement sMenu = conn.prepareStatement(sqlMenu, Statement.RETURN_GENERATED_KEYS)) {
                sMenu.setString(1, name);
                sMenu.setString(2, category);
                sMenu.setInt(3, price);
                sMenu.setString(4, imagePath);
                sMenu.executeUpdate();
                try (ResultSet rs = sMenu.getGeneratedKeys()) {
                    if (rs.next())
                        newId = rs.getInt(1);
                }
            }
            if (newId != -1) {
                String sqlDetail = "INSERT INTO combo_details (combo_id, alacarte_id) VALUES (?, ?)";
                try (PreparedStatement sDetail = conn.prepareStatement(sqlDetail)) {
                    for (int alaCarteId : bundledIds) {
                        sDetail.setInt(1, newId);
                        sDetail.setInt(2, alaCarteId);
                        sDetail.executeUpdate();
                    }
                }
            }
            conn.commit();
        } catch (SQLException e) {
            try {
                if (conn != null)
                    conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    // DIBUANG: conn.close(); agar tidak membunuh Singleton
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static boolean updateMenuPrice(int menuId, int newPrice) {
        String sql = "UPDATE menus SET price = ? WHERE id = ?";
        Connection c = Database.connect();
        try (PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, newPrice);
            s.setInt(2, menuId);
            return s.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updateMenuDetails(int id, String name, String category, int price, String imagePath) {
        String sql = "UPDATE menus SET name = ?, category = ?, price = ?, image_path = ? WHERE id = ?";
        Connection c = Database.connect();
        try (PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, name);
            s.setString(2, category);
            s.setInt(3, price);
            s.setString(4, imagePath);
            s.setInt(5, id);
            return s.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean deleteMenu(int menuId) {
        String sql = "DELETE FROM menus WHERE id = ?";
        Connection c = Database.connect();
        try (PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, menuId);
            return s.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
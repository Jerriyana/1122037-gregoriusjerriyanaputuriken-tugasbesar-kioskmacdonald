package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.service;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.repository.MockDatabase;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.*;
import java.util.List;

public class AdminService {
    private final MockDatabase database;

    public AdminService(MockDatabase database) {
        this.database = database;
    }

    public boolean authenticateAdmin(String username, String password) {
        for (Admin admin : database.getAllAdmins()) {
            if (admin.getUsername().equals(username) && admin.getPassword().equals(password))
                return true;
        }
        return false;
    }

    public List<Order> getAllOrders() {
        return database.getAllOrders();
    }

    // FITUR BARU: Mengambil order spesifik untuk dicek
    public Order getOrderById(int orderId) {
        for (Order order : database.getAllOrders()) {
            if (order.getOrderId() == orderId)
                return order;
        }
        return null;
    }

    public boolean updateOrderStatus(int orderId, OrderStatus newStatus) {
        Order order = getOrderById(orderId);
        if (order != null) {
            order.setStatus(newStatus);
            return true;
        }
        return false;
    }

    public List<MenuItem> getAllMenus() {
        return database.getAllMenus();
    }

    public List<MenuItem> getAlaCarteMenusOnly() {
        return database.getAlaCarteMenusOnly();
    }

    // FITUR BARU: Ambil Array kategori untuk dimasukkan ke Dropdown GUI
    public String[] getCategoryArray() {
        return database.getUniqueCategories().toArray(new String[0]);
    }

    public void addMenu(String name, String category, int price) {
        database.addAlaCarteMenu(name, category, price);
    }

    public void addComboMenu(String name, String category, int price, List<Integer> bundledIds) {
        database.addComboMenu(name, category, price, bundledIds);
    }

    public boolean deleteMenu(int menuId) {
        return database.deleteMenu(menuId);
    }

    public boolean updateMenuPrice(int menuId, int newPrice) {
        return database.updateMenuPrice(menuId, newPrice);
    }
}
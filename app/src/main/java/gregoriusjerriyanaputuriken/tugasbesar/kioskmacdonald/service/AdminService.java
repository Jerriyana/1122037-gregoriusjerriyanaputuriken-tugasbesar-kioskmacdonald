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
            if (admin.getUsername().equals(username) && admin.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }

    // --- FITUR KELOLA PESANAN ---
    public List<Order> getAllOrders() {
        return database.getAllOrders();
    }

    public boolean updateOrderStatus(int orderId, OrderStatus newStatus) {
        for (Order order : database.getAllOrders()) {
            if (order.getOrderId() == orderId) {
                order.setStatus(newStatus);
                return true;
            }
        }
        return false;
    }

    // --- FITUR KELOLA MENU ---
    public List<MenuItem> getAllMenus() {
        return database.getAllMenus();
    }

    public void addMenu(String name, String category, int price) {
        database.addAlaCarteMenu(name, category, price);
    }

    public boolean deleteMenu(int menuId) {
        return database.deleteMenu(menuId);
    }

    public boolean updateMenuPrice(int menuId, int newPrice) {
        return database.updateMenuPrice(menuId, newPrice);
    }

    public List<MenuItem> getAlaCarteMenusOnly() {
        return database.getAlaCarteMenusOnly();
    }

    public void addComboMenu(String name, String category, int price, List<Integer> bundledIds) {
        database.addComboMenu(name, category, price, bundledIds);
    }
}
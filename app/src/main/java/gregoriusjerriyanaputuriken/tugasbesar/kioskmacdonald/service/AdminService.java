package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.service;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.exception.MenuValidationException;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.exception.DatabaseOperationException;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.MenuItem;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.AlaCarteItem;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.Order;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.repository.MenuRepository;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.repository.OrderRepository;
import java.util.List;
import java.util.stream.Collectors;

public class AdminService {

    public List<MenuItem> getAllMenus() {
        return MenuRepository.getAllMenus();
    }

    public String[] getUniqueCategories() {
        return MenuRepository.getUniqueCategories();
    }

    public void addMenu(String name, String category, int price, String imagePath) throws MenuValidationException {
        MenuRepository.addAlaCarteMenu(name, category, price, imagePath);
    }

    public void addComboMenu(String name, String category, int price, List<Integer> bundledIds, String imagePath)
            throws MenuValidationException {
        MenuRepository.addComboMenu(name, category, price, bundledIds, imagePath);
    }

    public boolean updateMenuPrice(int menuId, int newPrice) {
        return MenuRepository.updateMenuPrice(menuId, newPrice);
    }

    public boolean deleteMenu(int menuId) {
        return MenuRepository.deleteMenu(menuId);
    }

    public List<Order> getAllOrders() {
        return OrderRepository.getAllOrders();
    }

    public String getOrderDetails(int orderId) {
        return OrderRepository.getOrderDetailsText(orderId);
    }

    public List<MenuItem> getAlaCarteMenusOnly() {
        return MenuRepository.getAllMenus().stream().filter(m -> m instanceof AlaCarteItem)
                .collect(Collectors.toList());
    }

    public MenuItem getMenuById(int id) {
        return MenuRepository.getAllMenus().stream().filter(m -> m.getId() == id).findFirst().orElse(null);
    }

    public boolean updateMenuDetails(int id, String name, String category, int price, String imagePath) {
        return MenuRepository.updateMenuDetails(id, name, category, price, imagePath);
    }

    public boolean isMenuNameExists(String name, int excludeId) {
        return MenuRepository.isMenuNameExists(name, excludeId);
    }
    
    public boolean updateOrderStatus(int orderId, String nextStatus) throws DatabaseOperationException {
        return OrderRepository.updateOrderStatus(orderId, nextStatus);
    }
}
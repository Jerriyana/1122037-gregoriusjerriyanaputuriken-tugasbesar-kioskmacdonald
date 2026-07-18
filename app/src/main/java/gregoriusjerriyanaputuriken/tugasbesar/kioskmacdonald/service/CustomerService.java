package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.service;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.repository.MockDatabase;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.*;
import java.util.List;
import java.util.stream.Collectors;

public class CustomerService {
    private final MockDatabase database;

    public CustomerService(MockDatabase database) {
        this.database = database;
    }

    public List<String> getAllCategories() {
        return database.getUniqueCategories();
    }

    public List<MenuItem> getMenusByCategory(String category) {
        return database.getAllMenus().stream()
                .filter(menu -> menu.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    public Order createOrder(List<MenuItem> cart, int total, PaymentMethod paymentMethod) {
        Order newOrder = new Order(cart, total, OrderStatus.PAID, paymentMethod);
        database.saveOrder(newOrder);
        return newOrder;
    }
}
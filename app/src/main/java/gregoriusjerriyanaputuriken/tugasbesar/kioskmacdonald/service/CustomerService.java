package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.service;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.exception.DatabaseOperationException;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.exception.OrderProcessingException;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.*;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.repository.MenuRepository;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.repository.OrderRepository;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

public class CustomerService {

    public CustomerService() {
    }

    public List<String> getAllCategories() {
        return Arrays.asList(MenuRepository.getUniqueCategories());
    }

    public List<MenuItem> getMenusByCategory(String category) {
        return MenuRepository.getAllMenus().stream()
                .filter(menu -> menu.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }
    
    public Order createOrder(List<MenuItem> cart, int total, PaymentMethod paymentMethod)
            throws OrderProcessingException {
        if (cart == null || cart.isEmpty()) {
            throw new OrderProcessingException("Keranjang kosong! Tidak ada item untuk dipesan.");
        }
        
        OrderStatus initialStatus = (paymentMethod == PaymentMethod.CASH) ? OrderStatus.PENDING : OrderStatus.PAID;
        Order newOrder = new Order(cart, total, initialStatus, paymentMethod);

        try {
            OrderRepository.saveOrder(newOrder);
        } catch (DatabaseOperationException e) {
            throw new OrderProcessingException("Gagal menghubungi database saat menyimpan pesanan.", e);
        }
        return newOrder;
    }
}
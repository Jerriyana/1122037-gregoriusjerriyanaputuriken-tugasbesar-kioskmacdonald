package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.controller;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.exception.OrderProcessingException;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.exception.PaymentValidationException;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.MenuItem;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.Order;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.PaymentMethod;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.service.CustomerService;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view.CustomerView;

import java.util.ArrayList;
import java.util.List;

public class CustomerController {
    private final CustomerService service;
    private final CustomerView view;
    private final List<MenuItem> cart = new ArrayList<>();

    public CustomerController(CustomerService service, CustomerView view) {
        this.service = service;
        this.view = view;
    }

    public void initKiosk() {
        List<String> categories = service.getAllCategories();
        view.displayCategories(categories);

        if (!categories.isEmpty()) {
            loadMenuByCategory(categories.get(0));
        }
    }

    public void loadMenuByCategory(String category) {
        List<MenuItem> menus = service.getMenusByCategory(category);
        view.displayMenu(menus);
    }

    public void handleAddToCart(MenuItem item) {
        cart.add(item);
        view.updateCartDisplay(cart, getCartTotal());
    }

    public void handleRemoveFromCart(MenuItem itemToRemove) {
        for (int i = 0; i < cart.size(); i++) {
            if (cart.get(i).getId() == itemToRemove.getId()) {
                cart.remove(i);
                break;
            }
        }
        view.updateCartDisplay(cart, getCartTotal());
    }

    public List<MenuItem> getCart() {
        return cart;
    }

    public int getCartTotal() {
        return cart.stream().mapToInt(MenuItem::getPrice).sum();
    }
        
    public void validateCartBeforeCheckout() throws OrderProcessingException {
        if (cart.isEmpty()) {
            throw new OrderProcessingException("Keranjang kosong! Tidak ada item untuk dipesan.");
        }
    }
    
public void validateCardPin(String pin) throws PaymentValidationException {
        if (pin == null || pin.trim().isEmpty()) {
            throw new PaymentValidationException("PIN tidak boleh kosong!");
        }
        if (!pin.matches("\\d+")) {
            throw new PaymentValidationException("PIN HANYA boleh berisi angka!");
        }        
        if (pin.length() != 6) {
            throw new PaymentValidationException("PIN harus terdiri dari tepat 6 angka!");
        }
    }

    public void handleCheckout(PaymentMethod method) {        
        int total = getCartTotal();
        method.simulate();

        try {
            Order order = service.createOrder(new ArrayList<>(cart), total, method);

            cart.clear();
            view.updateCartDisplay(cart, 0);
            view.showPaymentSuccessMessage(order.getOrderId());
        } catch (OrderProcessingException e) {            
            view.showMessage("Gagal memproses pesanan: " + e.getMessage());
        }
    }

    public String getCategoryImagePath(String category) {
        List<MenuItem> menus = service.getMenusByCategory(category);
        for (MenuItem item : menus) {
            if (item.getImagePath() != null && !item.getImagePath().trim().isEmpty()) {
                return item.getImagePath();
            }
        }
        return null;
    }
}
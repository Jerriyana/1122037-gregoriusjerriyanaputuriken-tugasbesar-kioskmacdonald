package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.controller;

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

    // --- FITUR BARU: Hapus dari Keranjang ---
    public void handleRemoveFromCart(MenuItem item) {
        cart.remove(item); // Menghapus kemunculan pertama dari item tersebut
        view.updateCartDisplay(cart, getCartTotal());
    }

    public List<MenuItem> getCart() { return cart; }

    public int getCartTotal() {
        return cart.stream().mapToInt(MenuItem::getPrice).sum();
    }

    public void handleCheckout(PaymentMethod method) {
        if (cart.isEmpty()) {
            view.showMessage("Keranjang belanja masih kosong!");
            return;
        }

        int total = getCartTotal();
        method.simulate(); 
        Order order = service.createOrder(new ArrayList<>(cart), total, method);

        cart.clear();
        view.updateCartDisplay(cart, 0);
        view.showPaymentSuccessMessage(order.getOrderId());
    }
}
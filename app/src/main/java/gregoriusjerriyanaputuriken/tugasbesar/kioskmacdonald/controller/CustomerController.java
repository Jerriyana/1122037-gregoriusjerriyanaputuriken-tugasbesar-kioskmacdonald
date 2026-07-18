package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.controller;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.service.CustomerService;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view.CustomerView;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerController {
    private final CustomerService service;
    private final CustomerView view;

    public CustomerController(CustomerService service, CustomerView view) {
        this.service = service;
        this.view = view;
    }

    public void start() {
        List<MenuItem> cart = new ArrayList<>();
        boolean ordering = true;

        while (ordering) {
            List<String> categories = service.getAllCategories();
            view.displayCategories(categories);
            
            int currentTotal = cart.stream().mapToInt(MenuItem::getPrice).sum();
            view.showMessage("Status Keranjang: " + cart.size() + " item | Total: Rp" + currentTotal);
            
            int catChoice = view.getIntInput("Pilih Kategori (0 utk Bayar/Checkout, 99 utk Batal): ");

            if (catChoice == 0) {
                if (cart.isEmpty()) {
                    view.showMessage("Keranjang masih kosong! Silakan pilih menu dulu.");
                } else {
                    view.displayCart(cart, currentTotal);
                    boolean isPaid = processPaymentFlow(cart, currentTotal);
                    if (isPaid) ordering = false; 
                }
            } else if (catChoice == 99) {
                ordering = false;
                view.showMessage("Pesanan dibatalkan. Kembali ke menu utama.");
            } else if (catChoice > 0 && catChoice <= categories.size()) {
                String selectedCategory = categories.get(catChoice - 1);
                handleMenuSelection(selectedCategory, cart);
            } else {
                view.showInvalidChoiceMessage();
            }
        }
    }

    private void handleMenuSelection(String category, List<MenuItem> cart) {
        List<MenuItem> menus = service.getMenusByCategory(category);
        view.displayMenu(menus);
        int menuChoice = view.getIntInput("Pilih menu (0 utk kembali ke Kategori): ");

        if (menuChoice != 0) {
            for (MenuItem m : menus) {
                if (m.getId() == menuChoice) {
                    cart.add(m);
                    view.showItemAddedMessage(m.getName());
                    break;
                }
            }
        }
    }

private boolean processPaymentFlow(List<MenuItem> cart, int total) {
        view.displayPaymentMethods();
        int payChoice = view.getIntInput("Pilih Metode (0 utk kembali): ");

        if (payChoice == 0) return false;

        PaymentMethod method = switch (payChoice) {
            case 1 -> PaymentMethod.QRIS;
            case 2 -> PaymentMethod.DEBIT_CARD;
            case 3 -> PaymentMethod.CREDIT_CARD;
            case 4 -> PaymentMethod.CASH;
            default -> null;
        };

        if (method == null) {
            view.showInvalidChoiceMessage();
            return false;
        }

        // --- PENERAPAN OCP: Panggil simulasi langsung dari Enum ---
        method.simulate();
        // ----------------------------------------------------------

        Order order = service.createOrder(cart, total, method);
        view.showPaymentSuccessMessage(order.getOrderId());
        return true;
    }
}
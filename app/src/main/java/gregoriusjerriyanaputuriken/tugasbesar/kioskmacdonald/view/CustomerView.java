package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.MenuItem;
import java.util.List;

public interface CustomerView {
    void displayCategories(List<String> categories);
    void displayMenu(List<MenuItem> menus);
    void updateCartDisplay(List<MenuItem> cart, int total);
    void showMessage(String msg);
    void showPaymentSuccessMessage(int orderId);
}
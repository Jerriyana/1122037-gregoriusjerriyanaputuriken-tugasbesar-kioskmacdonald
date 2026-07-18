package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.MenuItem;
import java.util.List;

public interface CustomerView {
    void displayCategories(List<String> categories);
    void displayMenu(List<MenuItem> menus);
    void displayCart(List<MenuItem> cart, int total);
    void displayPaymentMethods();
    
    int getIntInput(String prompt);
    void showMessage(String msg);
    void showInvalidChoiceMessage();
    void showItemAddedMessage(String itemName);
    void showPaymentSuccessMessage(int orderId);
}
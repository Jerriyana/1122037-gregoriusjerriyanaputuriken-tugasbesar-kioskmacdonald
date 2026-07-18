package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.MenuItem;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.Order;
import java.util.List;

public interface AdminView {
    void displayAdminDashboard();
    void displayOrders(List<Order> orders);
    void displayAllMenus(List<MenuItem> menus);
    
    int getIntInput(String prompt);
    String getStringInput(String prompt);
    
    void showMessage(String msg);
    void showLoginFailedMessage();
}
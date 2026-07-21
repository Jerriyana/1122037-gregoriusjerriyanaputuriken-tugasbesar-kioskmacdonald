package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.MenuItem;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.Order;
import java.util.List;

public interface AdminView {
    void showLoginScreen();
    void showDashboard();
    
    void refreshOrderTable(List<Order> orders);
    void refreshMenuTable(List<MenuItem> menus);
    
    void showMessage(String msg);
    void showError(String msg);
}
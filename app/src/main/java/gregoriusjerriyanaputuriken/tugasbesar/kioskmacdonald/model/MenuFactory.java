package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model;

import java.util.List;

public class MenuFactory {
    public static AlaCarteItem createAlaCarte(int id, String name, String category, int price, String imagePath) {
        return new AlaCarteItem(id, name, category, price, imagePath);
    }
    
    public static ComboMeal createCombo(int id, String name, String category, int comboPrice, List<AlaCarteItem> bundledItems, String imagePath) {
        return new ComboMeal(id, name, category, comboPrice, bundledItems, imagePath);
    }
}
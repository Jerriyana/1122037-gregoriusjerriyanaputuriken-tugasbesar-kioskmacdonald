package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model;

import java.util.List;

public class ComboMeal extends MenuItem {
    private List<AlaCarteItem> bundledItems;
    private int comboPrice;

    public ComboMeal(int id, String name, String category, int comboPrice, List<AlaCarteItem> bundledItems) {
        super(id, name, category);
        this.comboPrice = comboPrice;
        this.bundledItems = bundledItems;
    }

    @Override
    public int getPrice() {
        return this.comboPrice;
    }

    @Override
    public void updatePrice(int newPrice) {
        this.comboPrice = newPrice;
    }

    public List<AlaCarteItem> getBundledItems() {
        return bundledItems;
    }
}
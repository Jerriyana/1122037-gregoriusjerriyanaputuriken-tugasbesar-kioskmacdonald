package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model;

public class AlaCarteItem extends MenuItem {
    private int price;

    public AlaCarteItem(int id, String name, String category, int price, String imagePath) {
        super(id, name, category, imagePath); 
        this.price = price;
    }

    @Override
    public int getPrice() { return this.price; }

    @Override
    public void updatePrice(int newPrice) { this.price = newPrice; }
}
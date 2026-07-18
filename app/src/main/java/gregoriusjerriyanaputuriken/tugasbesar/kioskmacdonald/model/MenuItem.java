package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model;

public abstract class MenuItem {
    private int id;
    private String name;
    private String category;

    public MenuItem(int id, String name, String category) {
        this.id = id;
        this.name = name;
        this.category = category;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    
    // Method abstrak untuk Polimorfisme
    public abstract int getPrice(); 
    public abstract void updatePrice(int newPrice);
}
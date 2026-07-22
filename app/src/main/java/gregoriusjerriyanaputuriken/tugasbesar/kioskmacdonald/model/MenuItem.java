package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model;

public abstract class MenuItem {
    private int id;
    private String name;
    private String category;
    private String imagePath; 

    public MenuItem(int id, String name, String category, String imagePath) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.imagePath = imagePath;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getImagePath() { return imagePath; } 

    // SETTER UNTUK FITUR EDIT KESELURUHAN
    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public abstract int getPrice(); 
    public abstract void updatePrice(int newPrice);
}
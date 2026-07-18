package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.repository;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MockDatabase {
    private List<MenuItem> menus;
    private List<Order> orders;
    private List<Admin> admins;
    
    private int autoIncrementOrderId = 1; 
    private int autoIncrementMenuId = 100; // Agar ID menu baru tidak bentrok

    public MockDatabase() {
        this.menus = new ArrayList<>();
        this.orders = new ArrayList<>();
        this.admins = new ArrayList<>();        
        seedData();
    }

    private void seedData() {
        // Bikin menu satuan dulu
        AlaCarteItem ayam = new AlaCarteItem(1, "Ayam Krispy", "Ala Carte", 20000);
        AlaCarteItem nasi = new AlaCarteItem(2, "Nasi Putih", "Ala Carte", 8000);
        AlaCarteItem teh = new AlaCarteItem(3, "Tehbotol", "Minuman", 10000);
        AlaCarteItem burger = new AlaCarteItem(4, "Big Mac", "Burger", 41000);
        AlaCarteItem mcflurry = new AlaCarteItem(5, "McFlurry Oreo", "Dessert", 14000);

        menus.add(ayam);
        menus.add(nasi);
        menus.add(teh);
        menus.add(burger);
        menus.add(mcflurry);

        // Bikin menu paket (Composite) yang berisi menu satuan di atas
        ComboMeal panas1 = new ComboMeal(6, "PaNas 1 (Ayam + Nasi + Teh)", "Paket Hemat", 35000, Arrays.asList(ayam, nasi, teh));
        menus.add(panas1);

        admins.add(new Admin("admin", "admin"));
    }

    public List<MenuItem> getAllMenus() { return menus; }
    public List<Order> getAllOrders() { return orders; }
    public List<Admin> getAllAdmins() { return admins; }
    
    public List<String> getUniqueCategories() {
        return menus.stream()
                .map(MenuItem::getCategory)
                .distinct()
                .collect(Collectors.toList());
    }
    
    public void saveOrder(Order order) {
        order.setOrderId(autoIncrementOrderId++);
        orders.add(order);
    }

    // --- FITUR ADMIN CRUD ---
    public void addAlaCarteMenu(String name, String category, int price) {
        menus.add(new AlaCarteItem(autoIncrementMenuId++, name, category, price));
    }

    public boolean deleteMenu(int menuId) {
        return menus.removeIf(menu -> menu.getId() == menuId);
    }

    public boolean updateMenuPrice(int menuId, int newPrice) {
        for (MenuItem menu : menus) {
            if (menu.getId() == menuId) {
                menu.updatePrice(newPrice); // Polimorfisme bekerja!
                return true;
            }
        }
        return false;
    }

    // Method untuk mengambil HANYA menu satuan (Ala Carte)
    public List<MenuItem> getAlaCarteMenusOnly() {
        return menus.stream()
                .filter(m -> m instanceof AlaCarteItem) // Cek menggunakan operator 'instanceof'
                .collect(Collectors.toList());
    }

    // Method untuk merakit menu paket (Combo Meal)
    public void addComboMenu(String name, String category, int comboPrice, List<Integer> bundledIds) {
        List<AlaCarteItem> bundledItems = new ArrayList<>();
        
        // Cari AlaCarteItem berdasarkan ID yang diinputkan Admin
        for (Integer id : bundledIds) {
            for (MenuItem m : menus) {
                if (m instanceof AlaCarteItem && m.getId() == id) {
                    bundledItems.add((AlaCarteItem) m);
                }
            }
        }
        
        // Simpan sebagai ComboMeal ke database utama
        menus.add(new ComboMeal(autoIncrementMenuId++, name, category, comboPrice, bundledItems));
    }
}
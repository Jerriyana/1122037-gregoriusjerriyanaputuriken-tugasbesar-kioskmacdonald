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
    private int autoIncrementMenuId = 100;

    public MockDatabase() {
        this.menus = new ArrayList<>();
        this.orders = new ArrayList<>();
        this.admins = new ArrayList<>();
        seedData();
    }

    private void seedData() {
        // --- 1. KATEGORI AYAM & NASI (Bukan lagi "Ala Carte") ---
        AlaCarteItem ayamKrispy = new AlaCarteItem(101, "Ayam Krispy", "Ayam", 20000);
        AlaCarteItem ayamSpicy = new AlaCarteItem(102, "Ayam Spicy McD", "Ayam", 22000);
        AlaCarteItem nugget = new AlaCarteItem(105, "Chicken McNuggets 6pc", "Ayam", 35000);
        AlaCarteItem nasiPutih = new AlaCarteItem(103, "Nasi Putih", "Nasi", 8000);
        AlaCarteItem nasiUduk = new AlaCarteItem(104, "Nasi Uduk McD", "Nasi", 12000);

        // --- 2. KATEGORI BURGER ---
        AlaCarteItem bigMac = new AlaCarteItem(106, "Big Mac", "Burger", 41000);
        AlaCarteItem mcChicken = new AlaCarteItem(107, "McChicken", "Burger", 32000);
        AlaCarteItem cheeseburger = new AlaCarteItem(108, "Cheeseburger", "Burger", 30000);

        // --- 3. KATEGORI MINUMAN ---
        AlaCarteItem tehbotol = new AlaCarteItem(111, "Tehbotol Kotak", "Minuman", 10000);
        AlaCarteItem cocaCola = new AlaCarteItem(112, "Coca-Cola (M)", "Minuman", 12000);

        // --- 4. KATEGORI DESSERT ---
        AlaCarteItem mcflurryOreo = new AlaCarteItem(116, "McFlurry Oreo", "Dessert", 14000);
        AlaCarteItem sundaeChoco = new AlaCarteItem(118, "Chocolate Sundae", "Dessert", 12000);

        menus.addAll(Arrays.asList(ayamKrispy, ayamSpicy, nugget, nasiPutih, nasiUduk,
                bigMac, mcChicken, cheeseburger, tehbotol, cocaCola, mcflurryOreo, sundaeChoco));

        // --- 5. KATEGORI PAKET HEMAT ---
        ComboMeal panas1 = new ComboMeal(120, "PaNas 1", "Paket Hemat", 35000,
                Arrays.asList(ayamKrispy, nasiPutih, tehbotol));
        ComboMeal pktBigMac = new ComboMeal(122, "Paket Big Mac", "Paket Hemat", 58000,
                Arrays.asList(bigMac, cocaCola));

        menus.addAll(Arrays.asList(panas1, pktBigMac));

        admins.add(new Admin("admin", "admin"));
    }

    public List<MenuItem> getAllMenus() {
        return menus;
    }

    public List<Order> getAllOrders() {
        return orders;
    }

    public List<Admin> getAllAdmins() {
        return admins;
    }

    public List<String> getUniqueCategories() {
        return menus.stream().map(MenuItem::getCategory).distinct().collect(Collectors.toList());
    }

    public void saveOrder(Order order) {
        order.setOrderId(autoIncrementOrderId++);
        orders.add(order);
    }

    public void addAlaCarteMenu(String name, String category, int price) {
        menus.add(new AlaCarteItem(autoIncrementMenuId++, name, category, price));
    }

    public void addComboMenu(String name, String category, int comboPrice, List<Integer> bundledIds) {
        List<AlaCarteItem> bundledItems = new ArrayList<>();
        for (Integer id : bundledIds) {
            for (MenuItem m : menus) {
                if (m instanceof AlaCarteItem && m.getId() == id)
                    bundledItems.add((AlaCarteItem) m);
            }
        }
        menus.add(new ComboMeal(autoIncrementMenuId++, name, category, comboPrice, bundledItems));
    }

    public boolean deleteMenu(int menuId) {
        return menus.removeIf(menu -> menu.getId() == menuId);
    }

    public boolean updateMenuPrice(int menuId, int newPrice) {
        for (MenuItem menu : menus) {
            if (menu.getId() == menuId) {
                menu.updatePrice(newPrice);
                return true;
            }
        }
        return false;
    }

    public List<MenuItem> getAlaCarteMenusOnly() {
        return menus.stream().filter(m -> m instanceof AlaCarteItem).collect(Collectors.toList());
    }
}
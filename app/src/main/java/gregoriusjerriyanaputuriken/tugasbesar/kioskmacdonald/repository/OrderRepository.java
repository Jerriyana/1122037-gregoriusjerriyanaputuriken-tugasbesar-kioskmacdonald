package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.repository;

import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.exception.DatabaseOperationException;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.MenuItem;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.Order;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.PaymentMethod;
import gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model.OrderStatus;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderRepository {

    public static void saveOrder(Order order) throws DatabaseOperationException {
        String sqlOrder = "INSERT INTO orders (status, payment_method, total) VALUES (?, ?, ?)";
        Connection c = Database.connect(); 
        try (PreparedStatement s = c.prepareStatement(sqlOrder, Statement.RETURN_GENERATED_KEYS)) {
            s.setString(1, order.getStatus().name());
            s.setString(2, order.getPaymentMethod().name());
            s.setInt(3, order.getTotal());
            s.executeUpdate();

            int generatedId = -1;
            try (ResultSet rs = s.getGeneratedKeys()) {
                if (rs.next()) {
                    generatedId = rs.getInt(1);
                    order.setOrderId(generatedId);
                }
            }

            if (generatedId != -1 && order.getItems() != null) {
                Map<Integer, Integer> itemCounts = new HashMap<>();
                for (MenuItem item : order.getItems()) {
                    itemCounts.put(item.getId(), itemCounts.getOrDefault(item.getId(), 0) + 1);
                }
                String sqlDetail = "INSERT INTO order_items (order_id, menu_id, quantity) VALUES (?, ?, ?)";
                try (PreparedStatement sDetail = c.prepareStatement(sqlDetail)) {
                    for (Map.Entry<Integer, Integer> entry : itemCounts.entrySet()) {
                        sDetail.setInt(1, generatedId);
                        sDetail.setInt(2, entry.getKey());
                        sDetail.setInt(3, entry.getValue());
                        sDetail.executeUpdate();
                    }
                }
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error saat menyimpan pesanan baru", e);
        }
    }

    public static List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders ORDER BY id DESC";
        Connection c = Database.connect();
        try (PreparedStatement s = c.prepareStatement(sql);
                ResultSet rs = s.executeQuery()) {
            while (rs.next()) {
                Order o = new Order(new ArrayList<>(), rs.getInt("total"),
                        OrderStatus.valueOf(rs.getString("status")),
                        PaymentMethod.valueOf(rs.getString("payment_method")));
                o.setOrderId(rs.getInt("id"));
                orders.add(o);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return orders;
    }

    public static String getOrderDetailsText(int orderId) {
        StringBuilder details = new StringBuilder();
        String sql = "SELECT m.name, m.price, oi.quantity FROM order_items oi JOIN menus m ON oi.menu_id = m.id WHERE oi.order_id = ?";
        Connection c = Database.connect();
        try (PreparedStatement s = c.prepareStatement(sql)) {
            s.setInt(1, orderId);
            try (ResultSet rs = s.executeQuery()) {
                while (rs.next()) {
                    int qty = rs.getInt("quantity");
                    int price = rs.getInt("price");
                    details.append("- ").append(qty).append("x ").append(rs.getString("name"))
                            .append(" (Rp ").append(qty * price).append(")\n");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return details.length() > 0 ? details.toString() : "Detail item tidak tersedia.";
    }

    public static boolean updateOrderStatus(int orderId, String status) throws DatabaseOperationException {
        String sql = "UPDATE orders SET status = ? WHERE id = ?";
        Connection c = Database.connect();
        try (PreparedStatement s = c.prepareStatement(sql)) {
            s.setString(1, status);
            s.setInt(2, orderId);
            return s.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Gagal mengubah status di Database untuk Order #" + orderId, e);
        }
    }
}
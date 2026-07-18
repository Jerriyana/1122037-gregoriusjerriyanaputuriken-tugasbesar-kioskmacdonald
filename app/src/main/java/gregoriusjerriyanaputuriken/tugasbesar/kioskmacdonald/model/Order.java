package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model;
import java.util.List;

public class Order {
    private int orderId;
    private List<MenuItem> items;
    private int total;
    private OrderStatus status;          // Menggunakan Enum
    private PaymentMethod paymentMethod; // Tambahan mock payment

    // Constructor saat pertama kali order dibuat (biasanya belum ada ID)
    public Order(List<MenuItem> items, int total, OrderStatus status, PaymentMethod paymentMethod) {
        this.items = items;
        this.total = total;
        this.status = status;
        this.paymentMethod = paymentMethod;
    }

    // Getters
    public int getOrderId() { return orderId; }
    public List<MenuItem> getItems() { return items; }
    public int getTotal() { return total; }
    public OrderStatus getStatus() { return status; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    
    // Setters
    public void setOrderId(int orderId) { 
        this.orderId = orderId; 
    }
    
    public void setStatus(OrderStatus status) { 
        this.status = status; 
    }
}
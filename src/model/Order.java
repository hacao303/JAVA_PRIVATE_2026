package model;
import java.util.ArrayList;
import java.util.List;
public class Order {
    public static final String PENDING = "Đang chờ xử lý";
    public static final String CONFIRMED = "Đã xác nhận";
    public static final String CANCELLED = "Đã bị hủy";
    private String id;
    private Customer customer;
    private List<CartItem> items;
    private String status;

    public Order(String id, Customer customer) {
        this.id = id;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.status = PENDING;
    }

    public String getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public String getStatus() {
        return status;
    }

    public void addItem(CartItem item) {
        if (!status.equals(PENDING)) {
            System.out.println("Không thể thêm hàng vì đơn hàng không còn ở trạng thái "Đang chờ xử lý"".");
            return;
        }
        if (item == null || item.getProduct() == null || item.getQuantity() <= 0) {
            System.out.println("Thông tin mặt hàng không hợp lệ.");
            return;
        }
        items.add(item);
        System.out.println("Đã thêm mặt hàng vào đơn hàng.");
    }

    public double getTotal() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getTotal();
        }
        return total;
    }

    public void confirm() {
        if (status.equals(PENDING)) {
            status = CONFIRMED;
            System.out.println("Đã xác nhận đơn hàng.");
        } else {
            System.out.println("Chỉ có thể xác nhận đơn hàng đang "Đang chờ xử lý".");
        }
    }

    public void cancel() {
        if (status.equals(PENDING)) {
            status = CANCELLED;
            System.out.println("Đã hủy đơn hàng.");
        } else {
            System.out.println("Chỉ có thể hủy đơn hàng đang "Đang chờ xử lý".");
        }
    }
}

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import model.Product;
import model.Customer;
import model.CartItem;
public class HitShop {
    private static final Customer currentCustomer =
            new Customer("C01", "Linh Nguyễn", "0900000001");
    private static final List<CartItem> cart = new ArrayList<>();
    static void printMenu() {
        System.out.println("\nHIT SHOP");
        System.out.println("1. Thêm mặt hàng");
        System.out.println("2. Xóa mặt hàng");
        System.out.println("3. Xem giỏ hàng");
        System.out.println("4. Xem tổng tiền");
        System.out.println("0. Thoát");
        System.out.print("\nChọn chức năng số: ");
    }
    static void addItem(Product product, int quantity) {
        if (product == null) {
            System.out.println("Không tìm thấy sản phẩm.");
            return;
        }
        if (quantity <= 0) {
            System.out.println("Số lượng phải lớn hơn 0.");
            return;
        }
        CartItem item = new CartItem(product, quantity);
        cart.add(item);
        System.out.println("Thêm thành công.");
    }
    static void removeItem(int index) {
        if (index < 0 || index >= cart.size()) {
            System.out.println("Không tìm thấy mặt hàng.");
            return;
        }
        cart.remove(index);
        System.out.println("Xóa thành công.");
    }
    static void printItems() {
        System.out.println("\nKhách hàng: " + currentCustomer);
        if (cart.isEmpty()) {
            System.out.println("Giỏ hàng đang trống.");
            return;
        }
        System.out.println("GIO HANG");
        for (int i = 0; i < cart.size(); i++) {
            CartItem item = cart.get(i);
            Product product = item.getProduct();
            System.out.printf("%d. %s | %s | %.1f | SL: %d | Thành tiền: %.1f%n",
                    i + 1,
                    product.getId(),
                    product.getName(),
                    product.getPrice(),
                    item.getQuantity(),
                    item.getTotal());
        }
    }
    static double calculateTotal() {
        double total = 0;
        for (int i = 0; i < cart.size(); i++) {
            total += cart.get(i).getTotal();
        }
        return total;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product product1 = new Product("P01", "Áo thun", 150000, 20);
        Product product2 = new Product("P02", "Bình nước", 50000, 10);
        System.out.println("Số lượng đối tượng Product đã tạo: " + Product.getCount());
        int choice = -1;
        do {
            printMenu();
            if (!sc.hasNextInt()) {
                System.out.println("Lựa chọn không hợp lệ.");
                sc.nextLine();
                continue;
            }
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> {
                    System.out.println("Danh sách sản phẩm:");
                    System.out.println(product1.getId() + " | " + product1.getName());
                    System.out.println(product2.getId() + " | " + product2.getName());
                    System.out.print("Nhập mã sản phẩm: ");
                    String productId = sc.nextLine().trim();
                    Product selectedProduct = null;
                    if (productId.equals(product1.getId())) {
                        selectedProduct = product1;
                    } else if (productId.equals(product2.getId())) {
                        selectedProduct = product2;
                    }
                    if (selectedProduct == null) {
                        System.out.println("Không tìm thấy sản phẩm.");
                    } else {
                        System.out.print("Nhập số lượng: ");
                        if (!sc.hasNextInt()) {
                            System.out.println("Dữ liệu không hợp lệ.");
                            sc.nextLine();
                            break;
                        }
                        int quantity = sc.nextInt();
                        sc.nextLine();
                        addItem(selectedProduct, quantity);
                    }
                }
                case 2 -> {
                    printItems();
                    if (cart.isEmpty()) {
                        break;
                    }
                    System.out.print("Nhập STT cần xóa: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Không tìm thấy mặt hàng.");
                        sc.nextLine();
                        break;
                    }
                    int displayNumber = sc.nextInt();
                    sc.nextLine();
                    removeItem(displayNumber - 1);
                }
                case 3 -> printItems();
                case 4 -> System.out.printf("Tổng tiền: %.1f%n", calculateTotal());
                case 0 -> System.out.println("Kết thúc.");
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
        } while (choice != 0);
        sc.close();
    }
}

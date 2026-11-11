package model;
public class Product {
    private String id;
    private String name;
    private double price;
    private int stock;
    private static int count = 0;
    public Product(String id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        count++;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public int getStock() {
        return stock;
    }
    public static int getCount() {
        return count;
    }
    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else {
            System.out.println("Tên sản phẩm không được để trống.");
        }
    }
    public void setPrice(double price) {
        if (price > 0 && Double.isFinite(price)) {
            this.price = price;
        } else {
            System.out.println("Giá sản phẩm phải lớn hơn 0.");
        }
    }
    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Số lượng tồn kho không được âm.");
        }
    }
    @Override
    public String toString() {
        return id + " | " + name + " | " + price + " | tồn: " + stock;
    }
}

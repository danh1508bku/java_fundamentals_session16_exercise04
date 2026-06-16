public class Product {
    private String name;
    private double price;

    // Constructor đầy đủ tham số
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Getter cho các thuộc tính như yêu cầu đề bài
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // Ghi đè toString() để hiển thị thông tin sản phẩm đẹp mắt
    @Override
    public String toString() {
        return "Product{name='" + name + "', price=" + price + "}";
    }
}
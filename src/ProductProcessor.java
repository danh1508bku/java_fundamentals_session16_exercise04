import java.util.List;
import java.util.function.Predicate;

public interface ProductProcessor {

    // 1. Phương thức abstract: Ép lớp con phải tự cài đặt thuật toán tính tổng
    double calculateTotalValue(List<Product> products);

    // 2. Phương thức static: Có thể gọi trực tiếp từ tên Interface để in danh sách
    static void printProductList(List<Product> products) {
        if (products == null || products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống.");
            return;
        }
        // Dùng vòng lặp for-each hoặc stream để in
        products.forEach(System.out::println);
    }

    // 3. Phương thức default: Tự động có sẵn logic kiểm tra sản phẩm đắt tiền (> 100)
    default boolean hasExpensiveProduct(List<Product> products) {
        // Sử dụng Predicate<Product> theo gợi ý cách làm để lọc sản phẩm có giá > 100
        Predicate<Product> isExpensive = p -> p.getPrice() > 100;

        // Dùng Stream API để kiểm tra xem có bất kỳ sản phẩm nào thỏa mãn điều kiện không
        return products.stream().anyMatch(isExpensive);
    }
}
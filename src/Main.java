import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // a. Tạo danh sách sản phẩm mẫu (vừa có sản phẩm > 100 và <= 100)
        List<Product> products = new ArrayList<>();
        products.add(new Product("Mì tôm", 5.5));
        products.add(new Product("Bánh ngọt", 12.0));
        products.add(new Product("Tai nghe không dây", 150.0)); // sản phẩm giá > 100
        products.add(new Product("Sách lập trình Java", 45.0));

        // Khởi tạo đối tượng xử lý từ lớp triển khai
        ProductProcessor processor = new ProductProcessorImpl();

        System.out.println("=== THỰC THI CHƯƠNG TRÌNH QUẢN LÝ SẢN PHẨM ===\n");

        // b. Kiểm tra có sản phẩm nào có giá > 100 hay không (Sử dụng default method)
        boolean hasExpensive = processor.hasExpensiveProduct(products);
        if (hasExpensive) {
            System.out.println("Kết quả kiểm tra: Có sản phẩm đắt tiền trong danh sách (> 100)!\n");
        } else {
            System.out.println("Kết quả kiểm tra: Không có sản phẩm đắt tiền\n");
        }

        // c. Tính tổng giá trị toàn bộ sản phẩm trong danh sách (Sử dụng abstract method đã cài đặt)
        double totalValue = processor.calculateTotalValue(products);
        System.out.println("Tổng giá trị của tất cả sản phẩm: " + totalValue + "\n");

        // d. In toàn bộ danh sách sản phẩm bằng cách gọi phương thức tĩnh (Sử dụng static method)
        System.out.println("Danh sách chi tiết toàn bộ sản phẩm:");
        ProductProcessor.printProductList(products);
    }
}
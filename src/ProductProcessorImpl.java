import java.util.List;

public class ProductProcessorImpl implements ProductProcessor {

    // Cài đặt phương thức tính tổng giá trị sản phẩm bằng vòng lặp hoặc Stream
    @Override
    public double calculateTotalValue(List<Product> products) {
        if (products == null || products.isEmpty()) {
            return 0.0;
        }

        // Sử dụng Stream API để cộng tổng tất cả thuộc tính price
        return products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }
}
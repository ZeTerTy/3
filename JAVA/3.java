import java.util.*;

public class ProductWarehouse extends Warehouse<Product> {
    
    // 1. Товары по категории
    public List<Product> getProductsByCategory(String category) {
        List<Product> result = new ArrayList<>();
        for (Product product : getAllItems()) {
            if (product.getCategory().equals(category)) {
                result.add(product);
            }
        }
        return result;
    }
    
    // 2. Товары по производителю
    public List<Product> getProductsByManufacturer(String manufacturer) {
        List<Product> result = new ArrayList<>();
        for (Product product : getAllItems()) {
            if (product.getManufacturer().equals(manufacturer)) {
                result.add(product);
            }
        }
        return result;
    }
    
    // 3. Товары с низким запасом
    public List<Product> getLowStockProducts(int threshold) {
        List<Product> result = new ArrayList<>();
        for (Product product : getAllItems()) {
            if (product.getQuantity() < threshold) {
                result.add(product);
            }
        }
        return result;
    }
}
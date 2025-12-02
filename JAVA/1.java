import java.util.Objects;

public class Product {
    private String name;
    private String category;
    private double price;
    private int quantity;
    private String sku;
    private String manufacturer;

    // Конструктор
    public Product(String name, String category, double price, 
                  int quantity, String sku, String manufacturer) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.sku = sku;
        this.manufacturer = manufacturer;
    }

    // Геттеры (просто копируй шаблон)
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public String getSku() { return sku; }
    public String getManufacturer() { return manufacturer; }

    // toString() - ПРОСТОЙ
    public String toString() {
        return "Товар: " + name + ", Категория: " + category + 
               ", Цена: " + price + ", Количество: " + quantity;
    }

    // equals() - ЗАПОМНИ ШАБЛОН
    public boolean equals(Object obj) {
        // 1. Это тот же объект?
        if (this == obj) return true;
        // 2. obj пустой или другого класса?
        if (obj == null || this.getClass() != obj.getClass()) return false;
        // 3. Приводим к Product и сравниваем SKU
        Product other = (Product) obj;
        return Objects.equals(this.sku, other.sku);
    }

    // hashCode() - всегда одинаковый с equals
    public int hashCode() {
        return Objects.hash(sku);
    }

    // Общая стоимость
    public double getTotalValue() {
        return price * quantity;
    }

    // Поиск текста
    public boolean containsText(String text) {
        String search = text.toLowerCase();
        return name.toLowerCase().contains(search) ||
               category.toLowerCase().contains(search) ||
               manufacturer.toLowerCase().contains(search);
    }
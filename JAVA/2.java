import java.util.*;

public class Warehouse<T> {
    private Map<String, T> items;
    
    public Warehouse() {
        items = new HashMap<>();
    }
    
    // 1. Добавление элемента
    public void addItem(String sku, T item) {
        items.put(sku, item);
    }
    
    // 2. Удаление элемента
    public boolean removeItem(String sku) {
        return items.remove(sku) != null;
    }
    
    // 3. Получение элемента
    public T getItem(String sku) {
        return items.get(sku);
    }
    
    // 4. Проверка наличия элемента
    public boolean containsItem(String sku) {
        return items.containsKey(sku);
    }
    
    // 5. Получение всех элементов
    public List<T> getAllItems() {
        return new ArrayList<>(items.values());
    }
    
    // 6. Получение количества элементов
    public int getTotalItemsCount() {
        return items.size();
    }
}
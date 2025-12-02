import java.util.function.Function;

public class DataContainer<T> {
    private T data;
    private String containerName;

    public DataContainer(T data, String containerName) {
        this.data = data;
        this.containerName = containerName;
    }
    public T getData() {
        return data;
    }
    public String getcontainerName() {
        return containerName;
    }

    public void setData(T data) {
        if (data != null) {
            this.data = data;
        } else {
            System.out.println("Ошибка: данные не могут быть null");
        }
    }
    public void setContainerName(String containerName) {
        if (containerName != null && !containerName.isEmpty()) {
            this.containerName = containerName;
        } else {
            System.out.println("Ошибка: имя контейнера не может быть пустым");
        }
    }
    public boolean isEmpty() {
        return data == null;
    }

    public String getTypeInfo() {
        if (data != null) {                      // ДОБАВЬ ЭТУ ПРОВЕРКУ
            return data.getClass().getSimpleName();
        }
        return "null";                           // И ЭТУ СТРОЧКУ
    }

    @Override
    public String toString() {
        return containerName + ": " + data;
    }

    public <U> DataContainer<U> convert(Function<T, U> converter, String newName) {
        return new DataContainer<>(converter.apply(data), newName);
    }

    public static <E> DataContainer<E> createDefault(E defaultValue, String name) {
        return new DataContainer<>(defaultValue, name);
    }
    








    public static void main(String[] args) {
        System.out.println("=== Test convert method ===");
        
        // Создаем контейнер с Integer
        DataContainer<Integer> intContainer = new DataContainer<>(123, "Number");
        System.out.println("Original: " + intContainer);
        
        // Преобразуем Integer → String
        DataContainer<String> stringContainer = intContainer.convert(
            num -> "Number is: " + num,  // Function<Integer, String>
            "String from number"
        );
        System.out.println("Converted: " + stringContainer);
        
        System.out.println("\n=== Test factory method ===");
        
        // Создаем через фабричный метод
        DataContainer<Double> doubleContainer = 
            DataContainer.createDefault(99.9, "Factory made");
        System.out.println("Factory created: " + doubleContainer);
        
        // Еще пример преобразования String → Integer (длина строки)
        DataContainer<String> textContainer = new DataContainer<>("Hello", "Text");
        DataContainer<Integer> lengthContainer = textContainer.convert(
            str -> str.length(),  // Function<String, Integer>
            "Text length"
        );
        System.out.println("\nText: " + textContainer.getData());
        System.out.println("Length: " + lengthContainer.getData());
    }
}

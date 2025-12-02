import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ЭТАП 1: Базовый DataContainer ===");
        
        // Тест с разными типами
        DataContainer<String> stringContainer = new DataContainer<>("Hello Java!", "String Container");
        System.out.println("1. " + stringContainer);
        System.out.println("   Тип: " + stringContainer.getTypeInfo());
        System.out.println("   Пустой? " + stringContainer.isEmpty());
        
        DataContainer<Integer> intContainer = new DataContainer<>(42, "Integer Container");
        System.out.println("\n2. " + intContainer);
        System.out.println("   Тип: " + intContainer.getTypeInfo());
        
        DataContainer<Double> doubleContainer = new DataContainer<>(3.1415, "Double Container");
        System.out.println("\n3. " + doubleContainer);
        System.out.println("   Тип: " + doubleContainer.getTypeInfo());
        
        // Тест пустого контейнера
        DataContainer<String> emptyContainer = new DataContainer<>(null, "Empty");
        System.out.println("\n4. Пустой контейнер:");
        System.out.println("   Пустой? " + emptyContainer.isEmpty());
        System.out.println("   Тип: " + emptyContainer.getTypeInfo());
        
        System.out.println("\n=== ЭТАП 2: Обобщенные методы ===");
        
        // Тест метода convert (Integer → String)
        System.out.println("\n1. Преобразование Integer → String:");
        DataContainer<Integer> numberBox = new DataContainer<>(100, "Number");
        System.out.println("   Исходный: " + numberBox);
        
        // Лямбда-функция: число → строка
        DataContainer<String> textBox = numberBox.convert(
            num -> "Число: " + num,  // Function<Integer, String>
            "Converted String"
        );
        System.out.println("   После convert: " + textBox);
        
        // Тест метода convert (String → Integer) - длина строки
        System.out.println("\n2. Преобразование String → Integer (длина):");
        DataContainer<String> wordBox = new DataContainer<>("Программирование", "Word");
        System.out.println("   Исходный: " + wordBox);
        
        DataContainer<Integer> lengthBox = wordBox.convert(
            str -> str.length(),  // Function<String, Integer>
            "Length"
        );
        System.out.println("   Длина строки: " + lengthBox.getData());
        
        // Тест фабричного метода createDefault
        System.out.println("\n3. Фабричный метод createDefault:");
        DataContainer<Boolean> boolContainer = DataContainer.createDefault(true, "Boolean from factory");
        System.out.println("   Создан фабрикой: " + boolContainer);
        
        System.out.println("\n=== ЭТАП 3: Ограниченные типы ===");
        
        // Тест IntegerEntity
        System.out.println("\n1. IntegerEntity:");
        IntegerEntity intEntity = new IntegerEntity(7);
        NumberContainer<IntegerEntity> intNumContainer = new NumberContainer<>(intEntity);
        System.out.println("   Значение: " + intNumContainer.getNumberEntity().getValue());
        System.out.println("   Квадрат: " + intNumContainer.getSquare());
        
        // Тест DoubleEntity
        System.out.println("\n2. DoubleEntity:");
        DoubleEntity doubleEntity = new DoubleEntity(4.5);
        NumberContainer<DoubleEntity> doubleNumContainer = new NumberContainer<>(doubleEntity);
        System.out.println("   Значение: " + doubleNumContainer.getNumberEntity().getValue());
        System.out.println("   Квадрат: " + doubleNumContainer.getSquare());
        
        // Тест фабричного метода createWithValue
        System.out.println("\n3. Фабричный метод createWithValue:");
        NumberContainer<IntegerEntity> factoryContainer = 
            NumberContainer.createWithValue(new IntegerEntity(10));
        System.out.println("   Создан фабрикой, квадрат: " + factoryContainer.getSquare());
        
        // Демонстрация ограничения типов
        System.out.println("\n4. Проверка ограничения типов:");
        System.out.println("   NumberContainer<String> stringContainer; // ОШИБКА компиляции!");
        System.out.println("   // String не наследует NumberEntity");
        
        System.out.println("\n=== ВСЕ ТЕСТЫ ЗАВЕРШЕНЫ ===");
    }
}
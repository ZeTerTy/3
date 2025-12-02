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
    









}

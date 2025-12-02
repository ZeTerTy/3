public class NumberContainer<T extends NumberEntity> {
    private T numberEntity;
    
    public NumberContainer(T numberEntity) {
        this.numberEntity = numberEntity;
    }
    
    public T getNumberEntity() {
        return numberEntity;
    }
    
    public double getSquare() {
        double value = numberEntity.getValue();
        return value * value;
    }
    
    public static <E extends NumberEntity> NumberContainer<E> createWithValue(E entity) {
        return new NumberContainer<>(entity);
    }
}
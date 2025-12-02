public class IntegerEntity extends NumberEntity {
    private int value;
    
    public IntegerEntity(int value) {
        this.value = value;
    }
    
    @Override
    public double getValue() {
        return value;
    }
}
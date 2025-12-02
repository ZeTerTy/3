public class DoubleEntity extends NumberEntity {
    private double value;
    
    public DoubleEntity(double value) {
        this.value = value;
    }
    
    @Override
    public double getValue() {
        return value;
    }
}
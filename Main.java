kkimport java.util.ArrayList;
import java.util.Calendar;

public class Main {
    
    public static Car[] getCarByBrend(Car[] cars, String brend) {
        ArrayList<Car> resultList = new ArrayList<>();
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                resultList.add(car);
            }
        }
        return resultList.toArray(new Car[0]);
    }
    
    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
        ArrayList<Car> resultList = new ArrayList<>();
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                int carAge = currentYear - car.getYear();
                if (carAge > years) {
                    resultList.add(car);
                }
            }
        }
        return resultList.toArray(new Car[0]);
    }
    
    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2020, "Black", 25000.0, "A123BC"),
            new Car(2, "Honda", "Civic", 2019, "White", 22000.0, "B456DE"),
            new Car(3, "Toyota", "Corolla", 2015, "Red", 20000.0, "C789FG"),
            new Car(4, "BMW", "X5", 2018, "Blue", 45000.0, "D012HI"),
            new Car(5, "Toyota", "RAV4", 2010, "Silver", 15000.0, "E345JK")
        };
        
        Car[] toyotaCars = getCarByBrend(cars, "Toyota");
        System.out.println("Toyota cars found: " + toyotaCars.length);
        
        Car[] oldToyotaCars = getCarByBrendAndYearOperational(cars, "Toyota", 5);
        System.out.println("Toyota cars older than 5 years: " + oldToyotaCars.length);
        
        for (Car car : oldToyotaCars) {
            System.out.println(car.getBrand() + " " + car.getModel() + " " + car.getYear());
        }
    }
}

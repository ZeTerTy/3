import com.sibsutis.devices.Device;
import com.sibsutis.devices.PersonalComputer;
import com.sibsutis.devices.Phone;

public class Main {
    public static void main(String[] args) {
        Device pc1 = new PersonalComputer(1, 50000);
        Device pc2 = new PersonalComputer(2, 75000, "192.168.1.100");
        Device phone1 = new Phone(3, 30000);
        Device phone2 = new Phone(4, 45000, "192.168.1.200");
        
        System.out.println(pc1.print());
        System.out.println(pc2.print());
        System.out.println(phone1.print());
        System.out.println(phone2.print());
        
        System.out.println("Тип устройства: " + pc1.getDeviceType());
        System.out.println("Тип устройства: " + phone1.getDeviceType());
        
        Device pc3 = new PersonalComputer(1, 50000);
        System.out.println("pc1.equals(pc3): " + pc1.equals(pc3)); 
        System.out.println("pc1.hashCode(): " + pc1.hashCode());
        System.out.println("pc3.hashCode(): " + pc3.hashCode());
    }
}

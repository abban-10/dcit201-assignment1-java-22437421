import java.util.Locale;

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 3.00, "Madina - Circle"),
                new Taxi("GW-5678-23", 10.00, true),
                new IntercityBus("AS-2468-22", 45, 50.00, "STC"),
                new VipBus("GT-1357-24", 35, 50.00, "VIP Jeoun", true)
        };

        double km = 20;
        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf(Locale.US, "Fare for %.0f km: GHS %.2f%n%n",
                    km, v.calculateFare(km));
        }
    }
}

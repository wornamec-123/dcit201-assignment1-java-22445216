///NAME: Celestine Ami Worname
///ID:22445216
/// Question 2
public class VehicleTest {
    public static void main(String[] args) {
        double distanceKm = 15.0;

        Vehicle[] fleet = {
                new Trotro("GR-1234-24", 15, 10.0, "Madina - Circle"),
                new Taxi("GW-5678-24", 20.0, true),
                new IntercityBus("AS-9012-24", 45, 50.0, "Kumasi"),
                new VipBus("GT-3456-24", 35, 70.0, "Tamale", true)
        };

        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.1f km: GHS %.2f%n%n", distanceKm, v.calculateFare(distanceKm));
        }
    }
}
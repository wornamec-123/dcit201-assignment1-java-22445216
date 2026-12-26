///NAME: Celestine Ami Worname
///ID:22445216
/// Question 2
public class IntercityBus extends Vehicle {
    private String destination;

    public IntercityBus(String reg, int capacity, double baseFare, String destination) {
        super(reg, capacity, baseFare);
        this.destination = destination;
    }

    @Override
    public double calculateFare(double km) {
        // Slightly discounted long-distance rate
        return super.calculateFare(km) * 0.90;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Destination: " + destination;
    }
}
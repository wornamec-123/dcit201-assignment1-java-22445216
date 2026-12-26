///NAME: Celestine Ami Worname
///ID:22445216
/// Question 2
public class Trotro extends Vehicle {
    private String route;

    public Trotro(String reg, int capacity, double baseFare, String route) {
        super(reg, capacity, baseFare);
        this.route = route;
    }

    @Override
    public double calculateFare(double km) {
        // Trotro charges a flat base fare plus a modest per-km rate
        return super.calculateFare(km) * 0.80;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}
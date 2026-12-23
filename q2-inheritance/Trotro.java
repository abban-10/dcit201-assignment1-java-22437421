public class Trotro extends Vehicle {
    private static final double TROTRO_RATE_PER_KM = 0.80;

    private final String route;

    public Trotro(String reg, int capacity, double baseFare, String route) {
        super(reg, capacity, baseFare);
        this.route = route;
    }

    @Override
    public double calculateFare(double km) {
        return baseFare + TROTRO_RATE_PER_KM * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}

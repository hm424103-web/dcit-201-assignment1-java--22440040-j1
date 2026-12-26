public class Trotro extends Vehicle {
    /*
     * STUDENT NAME : HARUNA MOHAMMED
     * STUDENT ID :   22440040
     * Q2 : INHERITANCE
     */
    private final String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    @Override
    public double calculateFare(double km) {
        return baseFare + 0.80 * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | route: " + route;
    }
}

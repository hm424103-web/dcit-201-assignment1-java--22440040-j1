STUDENT NAME : HARUNA MOHMMED
STUDENT ID : 22440040
Q2  : INHERITANCE
public class Taxi extends Vehicle {
    /*
     * STUDENT NAME : HARUNA MOHAMMED
     * STUDENT ID :   22440040
     * Q2 : INHERITANCE
     */

    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        return airConditioned ? fare * 1.20 : fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "yes" : "no");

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

public class Vehicle {
    /*
     * STUDENT NAME : HARUNA MOHAMMED
     * STUDENT ID :   22440040
     * Q2 : INHERITANCE
     */
    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;
    protected static final double RATE_PER_KM = 1.50;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public final int getCapacity() {
        return capacity;
    }

    public double calculateFare(double km) {
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails() {
        return "Reg: " + registrationNumber + " | capacity: " + capacity;
    }
}

public class IntercityBus extends Vehicle {
    /*
     * STUDENT NAME : HARUNA MOHAMMED
     * STUDENT ID :   22440040
     * Q2 : INHERITANCE
     */

    private final String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | company: " + company;
    }
}

public class VIPBus extends IntercityBus {
    /*
    * STUDENT NAME : HARUNA MOHAMMED
    * STUDENT ID :   22440040
    * Q2 : INHERITANCE
    */
    private final boolean hasWifi;

    public VIPBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "yes" : "no");
    }
}


public class VehicleTest {
    /*
     * STUDENT NAME : HARUNA MOHAMMED
     * STUDENT ID :   22440040
     * Q2 : INHERITANCE
     */
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 10, 5.00, "Accra - Madina"),
                new Taxi("GR-5678-24", 8.00, true),
                new IntercityBus("GT-2468-24", 45, 20.00, "Coastal Express"),
                new VIPBus("VIP-1357-24", 30, 30.00, "Royal Travels", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.printf("%s | fare for 20 km: %.2f%n",
                    vehicle.getDetails(), vehicle.calculateFare(20));
        }
    }
}

    }
}

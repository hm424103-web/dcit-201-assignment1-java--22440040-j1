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

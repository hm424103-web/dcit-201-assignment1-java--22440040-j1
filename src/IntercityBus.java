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

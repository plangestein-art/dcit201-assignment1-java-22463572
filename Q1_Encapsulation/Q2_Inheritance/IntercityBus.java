package Q1_Encapsulation.Q2_Inheritance;


/*
 * Name: Antwi Baffour Stein Plange
 * Student ID: 22463572
 * Question: 2 - Inheritance
 */

class InterCityBus extends Vehicle {

    private String company;

    public InterCityBus(String registrationNumber, int capacity,
                        double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}

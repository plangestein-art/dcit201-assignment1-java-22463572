package Q1_Encapsulation.Q2_Inheritance;


/*
 * Name: Antwi Baffour Stein Plange
 * Student ID: 22463572
 * Question: 2 - Inheritance
 */

public class Taxi extends Vehicle {

    private boolean airConditioned;

    public Taxi(String registrationNumber, double baseFare,
                boolean airConditioned) {
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);

        if (airConditioned) {
            fare = fare * 1.2;
        }

        return fare;
    }

    @Override
    public String getDetails() {
        String status = airConditioned ? "Yes" : "No";

        return super.getDetails() + " | Air Conditioned: " + status;
    }
}



package Q1_Encapsulation.Q2_Inheritance;

/*
 * Name: Antwi Baffour Stein Plange
 * Student ID: 22463572
 * Question: 2 - Inheritance
 */

public class VehicleTest {

    private static class IntercityBus extends Vehicle {
        private final String company;

        IntercityBus(String registrationNumber, int passengerCapacity,
                     double baseFare, String company) {
            super(registrationNumber, passengerCapacity, baseFare);
            this.company = company;
        }

        @Override
        public String getDetails() {
            return super.getDetails() + " | Company: " + company;
        }

        @Override
        public double calculateFare(double distance) {
            return super.calculateFare(distance);
        }
    }

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Vehicle("GT-1234-25", 40, 5.00),
            new Trotro("GT-2345-25", 18, 3.00, "Madina to Accra"),
            new Taxi("GT-3456-25", 10.00, true),
            new IntercityBus("GT-4567-25", 50, 15.00, "STC")
        };

        double distance = 20.0;

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for %.1f km: GHS %.2f%n",
                    distance, vehicle.calculateFare(distance));
            System.out.println("--------------------------------");
        }

        VipBus vipBus = new VipBus("GT-5678-25", 40, 20.00, "VIP Jeoun", true);
        System.out.println(vipBus.getDetails());
        System.out.printf("Fare for %.1f km: GHS %.2f%n",
            distance, vipBus.calculateFare(distance));
        System.out.println("--------------------------------");
    }
}

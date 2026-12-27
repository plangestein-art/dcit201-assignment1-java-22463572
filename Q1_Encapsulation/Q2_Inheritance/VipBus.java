
package Q1_Encapsulation.Q2_Inheritance;

/*
 * Name: Antwi Baffour Stein Plange
 * Student ID: 22463572
 * Question: 2 - Inheritance
 */

public class VipBus extends InterCityBus {

    private boolean hasWifi;
    private String company;
    private double baseFare;

    public VipBus(String registrationNumber, int capacity,
                  double baseFare, String company, boolean hasWifi) {
        super();
        this.company = company;
        this.hasWifi = hasWifi;
        this.baseFare = baseFare;
    }

    public double calculateFare(double km) {
        return baseFare * km * 1.5;
    }

    public String getDetails() {
        String wifiStatus = hasWifi ? "Yes" : "No";

        return "Company: " + company + " | Wi-Fi: " + wifiStatus;
    }
}

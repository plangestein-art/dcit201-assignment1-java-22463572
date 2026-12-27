package Q1_Encapsulation.Q2_Inheritance.Q3_Polymorphism.Q4_Abstraction;

 
/*
 * Name: Antwi Baffour Stein Plange
 * Student ID: 22463572
 * Question: 4 - Abstraction
 */

public class SmsNotification extends Notification
        implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int characters = getMessage().length();
        int parts = (characters + 159) / 160;

        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS scheduled for " + dateTime
                + " to " + getRecipient();
    }
}


package Q1_Encapsulation.Q2_Inheritance.Q3_Polymorphism.Q4_Abstraction;


 
/*
 * Name: Antwi Baffour Stein Plange
 * Student ID: 22463572
 * Question: 4 - Abstraction
 */

public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "App Push";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().startsWith("tok_")
                && getRecipient().length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}

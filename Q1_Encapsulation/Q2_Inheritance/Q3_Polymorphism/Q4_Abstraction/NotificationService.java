package Q1_Encapsulation.Q2_Inheritance.Q3_Polymorphism.Q4_Abstraction;

 
/*
 * Name: Antwi Baffour Stein Plange
 * Student ID: 22463572
 * Question: 4 - Abstraction
 */

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    public NotificationService() {
        notifications = new ArrayList<>();
    }

    // Add a notification
    public void add(Notification notification) {
        notifications.add(notification);
    }

    // Send all notifications and calculate total valid cost
    public double sendAll() {
        double totalCost = 0;

        for (Notification notification : notifications) {
            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    // Schedule only valid notifications that support scheduling
    public void scheduleAll(String dateTime) {

        for (Notification notification : notifications) {

            if (notification.isValidRecipient()
                    && notification instanceof Schedulable schedulable) {

                System.out.println(
                        schedulable.schedule(dateTime));
            }
        }
    }
}


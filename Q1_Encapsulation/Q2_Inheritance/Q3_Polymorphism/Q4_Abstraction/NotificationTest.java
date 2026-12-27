package Q1_Encapsulation.Q2_Inheritance.Q3_Polymorphism.Q4_Abstraction;

 
/*
 * Name: Antwi Baffour Stein Plange
 * Student ID: 22463572
 * Question: 4 - Abstraction
 */

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS
        service.add(new SmsNotification(
                "0241234567",
                "Your registration has been successfully completed."));

        // Invalid SMS
        service.add(new SmsNotification(
                "12345",
                "This notification has an invalid phone number."));

        // Long SMS (more than 160 characters)
        service.add(new SmsNotification(
                "0559876543",
                "Dear student, this is a very important announcement "
                + "from the faculty. Please ensure that you attend "
                + "your scheduled lectures and complete all your "
                + "assignments before the deadline. Thank you."));

        // Valid email
        service.add(new EmailNotification(
                "student@gmail.com",
                "Your examination timetable is now available."));

        // Valid push notification
        service.add(new PushNotification(
                "tok_1234567890",
                "You have a new notification from your faculty."));

        System.out.println("STUDENT NOTIFICATION SERVICE");
        System.out.println("================================");

        // Send all notifications
        double totalCost = service.sendAll();

        System.out.println("================================");

        System.out.printf("Total Notification Cost: GHS %.2f%n",
                totalCost);

        System.out.println("================================");

        // Schedule notifications
        System.out.println("SCHEDULED NOTIFICATIONS");

        service.scheduleAll("28-12-2026 09:00 AM");
    }
}


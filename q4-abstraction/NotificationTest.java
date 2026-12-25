
/*
 * Name: Dzikunu Edward
 * Student ID: 22493418
 * Question: 4 - Abstraction
 */

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS notification
        SmsNotification sms = new SmsNotification(
                "0241234567",
                "Your mobile money transaction was successful."
        );

       SmsNotification longSms = new SmsNotification(
        "0551234567",
        "Your account has been credited successfully. "
        + "Your account has been credited successfully. "
        + "Your account has been credited successfully. "
        + "Your account has been credited successfully. "
        + "Your account has been credited successfully."
);

        // Invalid SMS recipient
        SmsNotification invalidSms = new SmsNotification(
                "241234567",
                "This SMS has an invalid phone number."
        );

        // Valid email notification
        EmailNotification email = new EmailNotification(
                "student@example.com",
                "Your university registration was successful."
        );

        // Invalid email recipient
        EmailNotification invalidEmail = new EmailNotification(
                "studentexample.com",
                "This email address is invalid."
        );

        // Valid push notification
        PushNotification push = new PushNotification(
                "tok_123456789",
                "You have received a new notification."
        );

        // Invalid push notification
        PushNotification invalidPush = new PushNotification(
                "invalid_token",
                "This push notification has an invalid token."
        );

        // Add notifications to the service
        service.add(sms);
        service.add(longSms);
        service.add(invalidSms);
        service.add(email);
        service.add(invalidEmail);
        service.add(push);
        service.add(invalidPush);

        // Send all notifications and calculate total cost
        double totalCost = service.sendAll();

        System.out.printf(
                "\nTotal Cost of Valid Notifications: GHS %.2f%n",
                totalCost
        );

        // Schedule valid SMS and email notifications
        service.scheduleAll("2026-12-26 10:00 AM");
    }
}

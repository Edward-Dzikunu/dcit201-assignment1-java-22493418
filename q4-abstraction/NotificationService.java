
/*
 * Name: Dzikunu Edward
 * Student ID: 22493418
 * Question: 4 - Abstraction
 */

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    public NotificationService() {
        notifications = new ArrayList<>();
    }

    public void add(Notification notification) {
        if (notification != null) {
            notifications.add(notification);
        }
    }

    public double sendAll() {

        double totalCost = 0.00;

        System.out.println("\n===== NOTIFICATION REPORT =====");

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    public void scheduleAll(String dateTime) {

        System.out.println("\n===== SCHEDULED NOTIFICATIONS =====");

        for (Notification notification : notifications) {

            if (notification instanceof Schedulable schedulable
                    && notification.isValidRecipient()) {

                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}

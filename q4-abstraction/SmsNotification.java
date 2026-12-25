
/*
 * Name: Dzikunu Edward
 * Student ID: 22493418
 * Question: 4 - Abstraction
 */

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return recipientIsValid();
    }

    private boolean recipientIsValid() {
        return getRecipient() != null
                && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int messageLength = getMessage().length();
        int messageParts = (int) Math.ceil(messageLength / 160.0);

        return messageParts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "Cannot schedule SMS: invalid recipient.";
        }

        return "SMS scheduled for " + dateTime
                + " to " + getRecipient();
    }
}

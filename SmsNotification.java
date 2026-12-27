/*
 * Name: Pamela Bonsu Saamah Osei
 * Student ID: 22439571
 * Question: 4 (Abstraction - Student Notification Service)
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
        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage().length();
        int segments = Math.max(1, (length + 159) / 160);
        return segments * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled SMS to " + getRecipient() + " for " + dateTime;
    }
}
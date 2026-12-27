/*
 * Name: Pamela Bonsu Saamah Osei
 * Student ID: 22439571
 * Question: 4 (Abstraction - Student Notification Service)
 */

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSmsBody = "A".repeat(200) + " - Lecture venue updated to JQB 01.";

        service.add(new SmsNotification("0244123456", "Exam timetable is out."));
        service.add(new SmsNotification("0209876543", longSmsBody));
        service.add(new EmailNotification("student@ug.edu.gh", "Registration deadline reminder."));
        service.add(new PushNotification("tok_device_98765", "New quiz uploaded to Sakai."));
        service.add(new SmsNotification("12345", "Invalid phone test."));
        service.add(new EmailNotification("invalid-email", "Invalid email test."));
        service.add(new PushNotification("tok_short", "Invalid token test."));

        double totalCost = service.sendAll();
        System.out.printf("Total cost of valid notifications: GHS %.2f%n%n", totalCost);

        System.out.println("--- Scheduling valid schedulable notifications ---");
        service.scheduleAll("2026-12-28 08:30");
    }
}

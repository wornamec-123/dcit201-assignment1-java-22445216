// Name: WORNAME CELESTINE AMI | ID: 22445216 | Q4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "Reminder: Your DCIT 201 Assignment 1 submission is due soon on Sakai. "
                + "Please verify that your GitHub repository is public, contains all four folders, "
                + "and includes your README.md file with outputs.";

        service.add(new SmsNotification("0241234567", "Lectures start at 8:00 AM tomorrow."));
        service.add(new SmsNotification("0509876543", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Your lab results have been posted."));
        service.add(new PushNotification("tok_abc12345678", "New announcement in DCIT 201."));
        service.add(new SmsNotification("12345", "This should fail validation."));
        service.add(new EmailNotification("bad-email.com", "Missing @ symbol."));
        service.add(new PushNotification("tok_short", "Token too short."));

        System.out.println("=== Sending All Notifications ===");
        double total = service.sendAll();
        System.out.printf("%nTotal Cost (valid notifications): GHS %.2f%n", total);

        System.out.println("\n=== Scheduling All Valid Schedulable Notifications ===");
        service.scheduleAll("2026-12-27 09:00");
    }
}
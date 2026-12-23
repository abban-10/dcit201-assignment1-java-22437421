import java.util.Locale;

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));
        service.add(new EmailNotification("ama@example.com",
                "Your examination timetable has been published."));
        service.add(new PushNotification("tok_a1b2c3d4e5", "New grades are available."));
        service.add(new SmsNotification("12345", "This one has a bad number."));

        String longMessage = "Reminder: all students must complete course "
                + "registration before the deadline. Students who fail to register "
                + "will not be allowed to sit the end of semester examinations. "
                + "Visit the faculty office for help.";
        service.add(new SmsNotification("0509876543", longMessage));

        double total = service.sendAll();
        System.out.printf(Locale.US, "%nTotal cost: GHS %.2f%n%n", total);

        service.scheduleAll("2027-01-11 08:00");
    }
}

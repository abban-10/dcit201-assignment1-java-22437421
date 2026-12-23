public class SmsNotification extends Notification implements Schedulable {
    private static final int PART_LENGTH = 160;
    private static final double COST_PER_PART = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {
        // integer division that rounds up: 161 characters count as 2 parts
        int parts = (getMessage().length() + PART_LENGTH - 1) / PART_LENGTH;
        return parts * COST_PER_PART;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}

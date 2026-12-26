// Name: WORNAME CELESTINE AMI | ID: 22445216 | Q4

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
        int len = getMessage().length();
        int segments = (int) Math.ceil(len / 160.0);
        if (segments == 0) segments = 1;
        return segments * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("[SMS] Scheduled for %s to %s", dateTime, getRecipient());
    }
}
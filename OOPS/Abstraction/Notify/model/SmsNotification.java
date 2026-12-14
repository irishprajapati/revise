package OOPS.Abstraction.Notify.model;

public class SmsNotification extends Notification {

    private final String text;

    public SmsNotification(String recipient, String text) {
        super(recipient);
        if (text.length() > 160) {
            throw new IllegalArgumentException("SMS too long");
        }
        this.text = text;
    }

    @Override
    protected String buildMessage() {
        return text;
    }

    @Override
    protected String deliver(String content) {
        return "SMS to " + getRecipient() + " -> " + content;
    }
}

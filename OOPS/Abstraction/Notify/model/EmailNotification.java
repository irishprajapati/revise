package OOPS.Abstraction.Notify.model;

public class EmailNotification extends Notification {

    private final String subject;

    public EmailNotification(String recipient, String subject) {
        super(recipient);
        if (!recipient.contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }
        this.subject = subject;
    }

    @Override
    protected String buildMessage() {
        return "Subject: " + subject;
    }

    @Override
    protected String deliver(String content) {
        return "EMAIL to " + getRecipient() + " -> " + content;

    }

}

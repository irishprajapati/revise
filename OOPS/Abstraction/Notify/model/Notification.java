package OOPS.Abstraction.Notify.model;

public abstract class Notification {

    //instance variable 
    private final String recipient;

    //static
    private static int sentCount = 0;

//constructor
    public Notification(String recipient) {
        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("Recipient must not be empty");
        }
        this.recipient = recipient;
    }

    protected abstract String buildMessage();

    protected abstract String deliver(String content);

    public final String send() {
        String content = buildMessage();
        String result = deliver(content);
        sentCount++;
        return result;
    }

    public String getRecipient() {
        return recipient;
    }

    public static int getSentCount() {
        return sentCount;
    }

}

package OOPS.Interfaces.checkout.model;

public interface NotificationSender {

    void send(String to, String message);

    default void sendMessage() {
        System.out.println("Received a notification");
    }

}

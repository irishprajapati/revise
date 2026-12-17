package OOPS.Interfaces.checkout.impl;

import OOPS.Interfaces.checkout.model.NotificationSender;

public class ConsoleNotificationSender implements NotificationSender {

    public void send(String to, String message) {
        System.out.println("Notify " + to + message);
    }
}

package OOPS.Abstraction.Notify.app;

import OOPS.Abstraction.Notify.model.EmailNotification;
import OOPS.Abstraction.Notify.model.SmsNotification;
import OOPS.Abstraction.Notify.model.Notification;

public class Main {

    public static void main(String[] args) {
        Notification n1 = new EmailNotification("e@gmail.com", "connection refused");
        Notification n2 = new SmsNotification("9800000000", "Your OTP is 4821");
        System.out.println(n1.send());
        System.out.println(n2.send());
        System.out.println("Sent: " + Notification.getSentCount());
    }

}

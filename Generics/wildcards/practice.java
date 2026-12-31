// package Generics.wildcards;

// import java.util.ArrayList;
// import java.util.List;

// public class practice {

//     void main() {

//         List<EmailNotification> emails = new ArrayList<>();

//     }
//     static void sendAll(List<? extends Notification>){
//         for(Notification notification: notifications){

//         }
//     }

// }

// abstract class Notification {

//     private final String recipient;

//     public Notification(String recipient) {
//         this.recipient = recipient;
//     }

//     public Notification() {
//         this.recipient = null;
//     }

//     public String getRecipient() {
//         return recipient;
//     }

//     void send() {
//         System.out.println("Generic Notification to " + recipient);
//     }

// }

// class EmailNotification extends Notification {

//     @Override
//     public void send() {
//         System.out.println("EMAIL to " + getRecipient());
//     }
// }

// class SmsNotification extends Notification {

//     @Override
//     public void send() {
//         System.out.println("SMS to" + getRecipient());
//     }
// }

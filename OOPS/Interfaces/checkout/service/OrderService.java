package OOPS.Interfaces.checkout.service;

import OOPS.Interfaces.checkout.model.NotificationSender;
import OOPS.Interfaces.checkout.model.PaymentGateway;

public class OrderService {

    private final PaymentGateway gateway;
    private final NotificationSender sender;

    public OrderService(PaymentGateway gateway, NotificationSender sender) {
        this.gateway = gateway;
        this.sender = sender;
    }

    public boolean placeOrder(String customer, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        boolean paid = gateway.charge(customer, amount);
        if (paid) {
            sender.send("st22", "order confirmed");
            return true;
        } else {
            sender.send("safa3123", "Payment failed");
            return false;
        }
    }
}

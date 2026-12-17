package OOPS.Interfaces.checkout.app;

import OOPS.Interfaces.checkout.impl.ConsoleNotificationSender;
import OOPS.Interfaces.checkout.impl.EsewaGateway;
import OOPS.Interfaces.checkout.service.OrderService;

public class Main {

    public static void main(String[] args) {
        OrderService real = new OrderService(new EsewaGateway(), new ConsoleNotificationSender());
        real.placeOrder("hero", 212999);
        real.placeOrder("ramm", 2999999);
        try {
            real.placeOrder("nott", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected:  " + e.getMessage());
        }
    }

}

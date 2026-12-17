package OOPS.Interfaces.checkout.model;

public interface PaymentGateway {

    boolean charge(String customer, double amount);

    default void integration() {
        System.out.println("Payment Integrating");
    }

}

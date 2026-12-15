package Checkout.Model;

public interface PaymentGateway {

    boolean charge(String Customer, double amount); //here the code runs fine

}

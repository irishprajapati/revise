package Checkout.impl;

import Checkout.Model.PaymentGateway;

public class EsewaGateway implements PaymentGateway {

    public boolean charge(String Customer, double amount) {
        return amount <= 50000;
    }

}

package OOPS.Interfaces.checkout.impl;

import OOPS.Interfaces.checkout.model.PaymentGateway;

public class EsewaGateway implements PaymentGateway {

    @Override
    public boolean charge(String customer, double amount) {
        return amount <= 50000;

    }

}

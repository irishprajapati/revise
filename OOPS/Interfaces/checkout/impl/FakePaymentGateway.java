package OOPS.Interfaces.checkout.impl;

import OOPS.Interfaces.checkout.model.PaymentGateway;

public class FakePaymentGateway implements PaymentGateway {

    private final boolean shouldSucceed;

    public FakePaymentGateway(boolean shouldSucceed) {
        this.shouldSucceed = shouldSucceed;
    }

    @Override
    public boolean charge(String customer, double amount) {
        return shouldSucceed;

    }

}

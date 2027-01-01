package Generics.wildcards;

import java.util.ArrayList;
import java.util.List;

public class swe {

    void main() {
        List<EsewaGateway> esewaGateways = new ArrayList<>();
        // esewaGateways.add(new EsewaGateway());
        // esewaGateways.add(new EsewaGateway());
        // makePayment(esewaGateways);
        // List<KhaltiGateway> khaltiGateways = new ArrayList<>();
        // khaltiGateways.add(new KhaltiGateway());
        // khaltiGateways.add(new KhaltiGateway());
        // makePayment(khaltiGateways);

    }

    static void makePayment(List<? extends Payment> values) {
        for (Payment p : values) {
            p.payment();
            p.notification();
        }
    }

    static void makePay(List<? super Payment> values) {
        values.add(new EsewaGateway());
        values.add(new KhaltiGateway());
        for (Object obj : values) {
            Payment pay = (Payment) obj;
            pay.notification();
            pay.payment();

        }

    }
}

interface Payment {

    abstract void payment();

    abstract void notification();
}

class EsewaGateway implements Payment {

    @Override
    public void payment() {
        System.out.println("Payment made");
    }

    @Override
    public void notification() {
        System.out.println("Made the payment through esewa");

    }
}

class KhaltiGateway implements Payment {

    @Override
    public void payment() {
        System.out.println("Payment done");
    }

    @Override
    public void notification() {
        System.out.println("Made the payment through khalti");
    }

}

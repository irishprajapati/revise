package Casting;

public class Casting {

    static class Payment {

        void pay() {
            System.out.println("Generic payment");
        }

    }

    static class EsewaPayment extends Payment {

        @Override
        void pay() {
            System.out.println("Paid with esewa");
        }

        void sentOtp() {
            System.out.println("OTP sent");
        }
    }

    void main() {
        Payment p = new EsewaPayment();
        p.pay();
        EsewaPayment e = (EsewaPayment) p;
        e.sentOtp();
    }

}

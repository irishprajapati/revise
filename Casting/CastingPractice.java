package Casting;

public class CastingPractice {

    static class Payment {

        void pay() {
            System.out.println("Generic payment");
        }
    }

    static class Esewa extends Payment {

        @Override
        void pay() {
            System.out.println("Paid with eSewa");
        }

        void sendOtp() {
            System.out.println("OTP sent");
        }
    }

    static class Card extends Payment {

        void swipe() {
            System.out.println("Card swiped");
        }
    }

    static void process(Payment p) {
        if (p instanceof Esewa) {
            p.pay(); //handles any payment
            Payment a = (Esewa) p;
            a.pay();

        }
    }

    void main() {
        Payment a = new Esewa();
        a.pay();

        Esewa b = (Esewa) a;
        b.sendOtp();

        Payment c = new Card();
        System.out.println(c instanceof Esewa);
        Esewa d = (Esewa) c;
        c.pay();
    }

}

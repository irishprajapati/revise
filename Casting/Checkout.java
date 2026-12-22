package Casting;

public class Checkout {

    static class Payment {
    }

    static class Esewa extends Payment {

        void sendOtp() {
            System.out.println("OTP sent");
        }
    }

    static class Card extends Payment {
    }

    static class Cod extends Payment {
    }

    static int total(Payment p, int amount) {
        // TODO: use instanceof
        return 0;
    }

    void main() {
        System.out.println(total(new Esewa(), 1000)); // OTP sent, then 1000
        System.out.println(total(new Card(), 1000));  // 1020
        System.out.println(total(new Cod(), 1000));   // 1050
        System.out.println(total(new Payment(), 1000)); // error
    }

}

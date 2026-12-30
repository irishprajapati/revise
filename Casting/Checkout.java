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
        if (p instanceof Esewa e) {
            e.sendOtp();
            return amount;                     // no fee
        }
        if (p instanceof Card) {
            return amount + amount * 2 / 100;  // fixes 1 and 2: returns, and charges 2%
        }
        if (p instanceof Cod) {
            return amount + 50;                // flat fee
        }
        throw new IllegalArgumentException("Unknown payment"); // fix 3
    }

    void main() {
        System.out.println(total(new Esewa(), 1000)); // OTP sent, then 1000
        System.out.println(total(new Card(), 1000));  // 1020
        System.out.println(total(new Cod(), 1000));   // 1050
        System.out.println(total(new Payment(), 1000)); // error
    }
}

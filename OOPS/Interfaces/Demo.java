package OOPS.Interfaces;

public class Demo {

    public static void main(String[] args) {
        CreditCard c1 = new CreditCard();
        c1.Pay();
        DebitCard d1 = new DatabaseRoll();
        d1.Pay();
        d1.TransactionCancel();
    }

}

// interface Car {
//     void drive();
//     void brake();
// }
// class Thar implements Car {
//     @Override
//     public void drive() {
//         System.out.println("Driving...");
//     }
//     @Override
//     public void brake() {
//         System.out.println("Brake");
//     }
// }
// abstract class BMW implements Car {
//     abstract public void drive();
// }
// class XT extends BMW {
//     @Override
//     public void drive() {
//         System.out.println("Driving the XT...");
//     }
//     @Override
//     public void brake() {
//         System.out.println("Braking the XT");
//     }
// }
//polymorphism -dynamic polymorphism
interface Payment {

    void Pay();
}

class CreditCard implements Payment {

    @Override
    public void Pay() {
        System.out.println("Paying via Credit card");
    }
}

abstract class DebitCard implements Payment {

    @Override

    abstract public void Pay();

    abstract public void TransactionCancel();
}

class DatabaseRoll extends DebitCard {

    @Override
    public void Pay() {
        System.out.println("Paid through the debit card");
    }

    @Override
    public void TransactionCancel() {
        System.out.println("Transaction canceled due to limit");
    }

}

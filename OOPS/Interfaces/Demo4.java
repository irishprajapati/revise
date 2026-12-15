package OOPS.Interfaces;

public class Demo4 {

    public static void main(String[] args) {
        // DataConnection connection1 = new DataConnection();
        // connection1.Connect();
        // connection1.TransactionRollBack();
        Vechile v1 = new Bike();
        Vechile.brake();

    }
}

// interface Database {
//     void Connect();
// }
// interface PostgreSQL extends Database {
//     void TransactionRollBack();
// }
// class DataConnection implements PostgreSQL {
//     @Override
//     public void Connect() {
//         System.out.println("Database Connected...");
//     }
//     @Override
//     public void TransactionRollBack() {
//         System.out.println("Connection Established to PostgreSQL");
//     }
interface Vechile {

    default void drive() {
        System.out.println("Vechile is driving");
        Accelerate();
    }

    static void brake() {
        System.out.println("vechile is applying brake");
    }

    private void Accelerate() {
        System.out.println("Accelerating...");
    }
}

class Bike implements Vechile {

    @Override
    public void drive() {
        System.out.println("Bike is driving");
    }

}

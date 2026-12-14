package OOPS.Encapsulation;

public class Main {

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount("Ram", 1000);
        BankAccount a2 = new BankAccount("Sita", -500);   // negative on purpose
        a1.deposit(500);
        a1.withdraw(5000);        // insufficient
        a1.withdraw(-10);         // invalid
        a1.setAccountHolder(""); // invalid name
        a1.setAccountHolder("Ram Sharma");

        a1.display();
        a2.display();

    }

}

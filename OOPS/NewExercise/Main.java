package OOPS.NewExercise;

public class Main {

    public static void main(String[] args) {
        BankAccount user1 = new BankAccount("nikhil", 100000);
        user1.displayAccount();
        BankAccount user2 = new BankAccount("Sweta", 1000);
        user2.displayAccount();
        user1.setBalance(5000);
        user2.setBalance(-90000);
    }

}

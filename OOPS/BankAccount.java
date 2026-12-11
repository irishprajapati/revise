package OOPS;

public class BankAccount {

    private String accountHolder;
    private double balance;

    private static String bankName = "Himalayan Bank";
    private static int totalAccounts = 0;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
        totalAccounts++; //increased as the requirement stated
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else {

            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
        }
    }

    public static int getTotalAccounts() {
        return totalAccounts;
    }

    public void display() {
        System.out.println("Account Holder: " + accountHolder + " have Balance of Rs." + balance + " in the: " + bankName);

    }

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount("Ram", 1000);
        BankAccount a2 = new BankAccount("Sita", 5000);
        BankAccount a3 = new BankAccount("Hari", 200);

        a1.deposit(500);       // a1 should become 1500
        a3.withdraw(5000);     // should print "Insufficient balance"

        a1.display();
        a2.display();
        a3.display();

        System.out.println("Total accounts: " + BankAccount.getTotalAccounts());

    }

}

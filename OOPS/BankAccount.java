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

    public void deposit(double balance, double amount) {
        if (amount == 0) {
            System.out.println("Invalid amount");
        }
    }

    public static int getTotalAccounts() {
        return totalAccounts;
    }

}

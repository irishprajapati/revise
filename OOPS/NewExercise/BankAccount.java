package OOPS.NewExercise;

public class BankAccount {

    private String accountHolder;
    private double balance;

    //arg constructor
    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        if (balance <= 0) {
            this.balance = 0;
        } else {
            this.balance = balance;
        }
    }

    //getter method
    public String getAccountHolder() {
        return accountHolder;
    }

    //getter for balance
    public double getBalance() {
        return balance;
    }

    //setter fro balance
    public void setBalance(double balance) { //not passed because already declared up double balance
        if (balance >= 0) {
            this.balance = balance;
        }

    }

    public void displayAccount() {
        System.out.println("Account Holder Name: " + accountHolder + " having the balance of Rs." + balance);
    }
}

package OOPS.Encapsulation;

public class BankAccount {
//instance

    private final String accountNumber;
    private String accountHolder;
    private double balance;

    //static variables
    private static String bankName = "Nabil Bank";
    private static int nextAccountNumber = 1000;
    private static int totalAccounts = 0;

    public BankAccount(String accountHolder, double initialBalance) { //constructor have the name misplaced by accountNumber

        this.accountNumber = "ACC: " + nextAccountNumber;
        nextAccountNumber++; //fixed the bug here
        this.accountHolder = accountHolder;
        if (initialBalance <= 0) {
            this.balance = 0;
        } else {
            this.balance = initialBalance;
        }
        totalAccounts++; //increasing the total accounts

    }

    //getter 
    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountHolder(String newName) {
        if (newName == null || newName.isBlank()) {
            System.out.println("Invalid name");
        } else {
            this.accountHolder = newName;
        }

    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount to deposit.");
        } else {
            balance += amount;
            System.out.println("Deposited: " + amount);
            System.out.println("Total Balance: " + balance);
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawn Amount should be more than 0.");
        } else if (amount > balance) {
            System.out.println("Insufficient Amount");
        } else {
            balance -= amount;
            System.out.println("Withdrawn Amount: " + amount);
            System.out.println("Total Balance: " + balance);
        }
    }

    public void display() {
        System.out.println("Account Number: " + accountNumber + " Account Holder Name: " + accountHolder + " Balance: " + balance + " Bank Name: " + bankName);

    }

}

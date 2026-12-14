package OOPS.Encapsulation;

public class first {

    private double balance;

    public first(double balance) {
        this.balance = balance;
    }

    public static void main(String[] args) {
        //object making
        first f1 = new first(10000);
        f1.balance = 111999;

    }

}

package OOPS;

public class Product {
    //instance variables

    private int id;
    private String name;
    private double price;

    //static variables
    private static int nextId = 1;
    private static double taxRate = 0.13;

    //arguement constructor
    public Product(String name, double price) {
        this.id = nextId;
        nextId++; //assign matters here
        this.name = name;
        this.price = price;
    }

    //no-args constructor
    public Product() {
        this("Unknown", 0);

    }

    public double getPriceWithTax() {
        return price + (price * taxRate / 100);
    }

    public void display() {
        System.out.println("Id: " + id + " | Name: " + name
                + " | Price: " + price + " | With tax: " + getPriceWithTax());
    }

    public static void changeTaxRate(double newRate) {
        taxRate = newRate;
    }
}

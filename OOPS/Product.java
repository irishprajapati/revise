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
    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
        nextId++;
    }

    //no-args constructor
    public Product() {
        this.name = "Unknown";
        this.price = 0;
    }

    public double getPriceWithTax() {
        double finalPrice = price + price * taxRate;
        return finalPrice;
    }

    public String display() {
        return "Id: " + id + "Product Name: " + name + "Price without tax: " + price + "Price including tax: " + getPriceWithTax();
    }

    public static void changeTaxRate(double newRate) {
        taxRate = newRate;
    }
}

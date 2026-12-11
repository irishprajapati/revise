package OOPS;

public class ProductMain {

    public static void main(String[] args) {
        Product p1 = new Product("Pulse", 1000);
        Product p2 = new Product("Laptop", 50000);
        Product p3 = new Product();   // no-arg constructor

        p1.display();
        p2.display();
        p3.display();

        System.out.println("--- after changing tax to 10% ---");
        Product.changeTaxRate(10);

        p1.display();
        p2.display();
        p3.display();
    }
}

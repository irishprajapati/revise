package OOPS;

public class ProductMain {

    public static void main(String[] args) {
        Product product1 = new Product(1, "pulse", 1000);
        product1.display();
        product1.getPriceWithTax();
    }

}

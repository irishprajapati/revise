package OOPS;

public class Cart {

    //instance -- productname, productprice
    private String productName;
    private int productPrice;

    //static
    private static int totalStaff = 0;
    private static String centerName = "KK mart";

    //constructor - no-arg and arg constructor
    public Cart(String productName, int productPrice) {
        this.productName = productName;
        this.productPrice = productPrice;
        totalStaff++;
    }

    //instance method
    public void displayData() {
        System.out.println("Product Name: " + productName + " charged as Rs." + productPrice);
    }

    public static int getTotalStaff() {
        return totalStaff;
    }

    public static String getCenterName() {
        return centerName;
    }

    public static void main(String[] args) {
        Cart cart1 = new Cart("Honey bar", 192);
        Cart cart2 = new Cart("Rasbary chocolate", 211);
        cart1.displayData();
        cart2.displayData();
        System.out.println(cart1.getCenterName());
        System.out.println(cart1.getTotalStaff());

    }
}

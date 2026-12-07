package claude.Day1.Exercise1;

import java.util.Scanner;

public class ex1 {

    //Exercise 1: Calculator basics. Read two ints from the user.
    //Print their sum, product, integer division, remainder, 
    //and the real division as a double (e.g. input 7 and 2 gives 3.5).
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numberOne = scanner.nextInt();
        int numberTwo = scanner.nextInt();
        System.out.println(numberOne + numberTwo);
        System.out.println(numberOne * numberTwo);
        System.out.println(numberOne % numberTwo);
        System.out.println((double) numberOne % numberTwo);
    }
}

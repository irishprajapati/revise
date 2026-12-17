package StandardInputOutput.ConsoleInputOutput;

import java.io.IOException;
import java.util.Scanner;

public class Demo {

    public static void main(String[] args) throws IOException {

        // System.out.println("Enter the number: ");
        // Scanner scanner = new Scanner(System.in);
        // int num = scanner.nextInt();
        // System.out.println(num);
        // int data = 0;
        // int data2 = 0;
        // try {
        //     data2 = 18 / data;
        //     System.out.println("Bye");
        //     // execution of the block
        // } catch (Exception e) {
        //     System.out.println("Something went wrong");
        // } finally {
        //     System.out.println("Bye from the finally block");
        // }
        //  InputStreamReader isr = new InputStreamReader(System.in);
        // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // System.out.println("Enter your name: ");
        // String name = br.readLine();
        // System.out.println("Name: " + name);
        // wrote - data in the screen 
        // -> os converted into the asci value then converted into the binary again
        //input stream reader -> converts the stream of byte into stream of characters
        //     try {
        //         Scanner scanner = new Scanner(System.in);
        //         System.out.println("Enter your name: ");
        //         String name = scanner.nextLine();
        //         System.out.println("Hello from " + name);
        //     } catch (Exception e) {
        //     } finally {
        //     }
        // }
        //scanner class
        Scanner data = new Scanner(System.in);
        String name = data.nextLine();
        System.out.println("Name: " + name);
    }

}

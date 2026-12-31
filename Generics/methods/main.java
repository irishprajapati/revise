package Generics.methods;

public class main {

    void main() {
        String y = getResult("hello");
        Integer a = getResult(12);
        // System.out.println(a);
        // System.out.println(y);
        printPair(11, "data");
    }

    public static <T> T getResult(T x) {
        return x;
    }

    public static <T, U> void printPair(T first, U second) {
        System.out.println(first + "," + second);
    }

}

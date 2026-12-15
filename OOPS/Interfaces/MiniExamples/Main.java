package OOPS.Interfaces.MiniExamples;

public class Main {

    public static void main(String[] args) {
        Speaker s1 = new Mobile();
        s1.speak();
        Speaker s2 = new Laptop();
        s2.speak();
        s2.maintenance();

    }

}

interface Speaker {

    void speak();

    default void maintenance() {
        System.out.println("Speaker under maintenance");
    }

}

class Mobile implements Speaker {

    @Override
    public void speak() {
        System.out.println("Mobile speaker test...");
    }
}

class Laptop implements Speaker {

    @Override
    public void speak() {
        System.out.println("Laptop speaker test...");
        maintenance();
    }
}

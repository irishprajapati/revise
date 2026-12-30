package Generics;

public class Main {

    abstract class Animal {

        abstract void barks();

        void eats() {
            System.out.println("It is eating");
        }

    }

    class Dog extends Animal {

        void data() {
            System.out.println("Checking the print statement");
        }

        @Override
        public void barks() {
            System.out.println("Dog barks");
        }
    }

    void main() {
        // Animal a = new Dog();
        // a.eats();
        // a.barks();
        // Dog a1 = new Dog();
        // a1.data();
        // a1.eats();
        String data = "Hello";
        Object obj = data;
        System.out.println(obj);

        //down casting
        Object obj2 = "Database connected";
        String s2 = (String) obj2;
        System.out.println(s2);
        //down casting can be dangerous
        Object obj3 = 10;
        String s3 = (String) obj3;
        System.out.println(s3);
    }
}

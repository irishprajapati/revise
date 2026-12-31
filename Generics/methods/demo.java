package Generics.methods;

public class demo {

    void main() {
        Box<Fish> b1 = new Box<>();
        // Box<Dog> b2 = new Box<>();
    }

}

class Box<T extends Animal & Swimmable> {

    T value;
}

class Data<T extends Number> {

    T value;

    void printDouble() {
        System.out.println(value.doubleValue());
    }

}

class Animal {

    void display() {
        System.out.println("Displaying animal");
    }
}

interface Swimmable {

    void swim();
}

class Dog extends Animal {

}

class Fish extends Animal implements Swimmable {

    @Override
    public void swim() {
        System.out.println("fish is swimming");
    }

}

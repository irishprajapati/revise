package Casting;

class A {

    void show1() {
        System.out.println("In first show");
    }
}

class B extends A {

    void show2() {
        System.out.println("in second show");
    }
}

public class first {

    void main() {
        A obj = (A) new B();
        obj.show1();
        obj.show2();
    }

}

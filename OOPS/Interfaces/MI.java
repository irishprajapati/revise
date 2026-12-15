package OOPS.Interfaces;
//multiple inheritance

public class MI {

    public static void main(String[] args) {
        C c1 = new C();
        c1.data();
        c1.data2();
    }

}

interface A {

    void data();

}

interface B {

    void data2();

}

class C implements A, B {

    @Override
    public void data() {
        System.out.println("data1 called here");

    }

    @Override
    public void data2() {
        System.out.println("Data2 called here");

    }

}

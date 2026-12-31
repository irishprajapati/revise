package Generics;

public class Data {

    void main() {
        Pair<Integer, String> p1 = new Pair<>(2, "data");
        System.out.println(p1.x + "," + p1.y);

    }

}

class Pair<T, U> {

    T x;
    U y;

    public Pair(T x, U y) {
        this.x = x;
        this.y = y;
    }

}

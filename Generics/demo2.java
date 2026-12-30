package Generics;

public class demo2 {

    void main() {
        Box<Integer> b1 = new Box<>(11);
        //System.out.println(b1.getValue() + 5);

        Box<String> b2 = new Box<>("database connection failed");
        //  System.out.println(b2.getValue());
        String s = (String) b1.getValue();
        System.out.println(s);
    }

}

class Box<T> { //type parameter

    private T value;

    public Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}

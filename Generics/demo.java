package Generics;

class Box {

    private Object value;

    public Box(Object value) {
        this.value = value;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }

}

public class demo {

    void main() {
        Box b1 = new Box(10);
        Box b2 = new Box("hello");
        //downcasting is needed here
        Integer x = (Integer) b1.getValue();
        String s = (String) b2.getValue();
        System.out.println(x + 5);
        System.out.println(s + 2);

    }

}

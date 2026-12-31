package Generics.wildcards;

import java.util.ArrayList;
import java.util.List;

public class third {

    void main() {
        // secondData s1 = new secondData();
        // s1.open();
        // s1.close();
        // s1.anotherOne();
        // data1 d1 = new secondData();
        // d1.open();
        // d1.close();
        //d1.anotherOne(); //cant be written because parent class cannot use child class property
        List<secondData> seconddatas = new ArrayList<>();
        seconddatas.add(new secondData());
        seconddatas.add(new secondData());
    }

    static void write(List<? extends data1> values) {
        for (data1 data : values) {
            data.open();
            data.close();
        }
    }

    static void read(List<? extends secondData> values) {
        for (secondData second : values) {
            second.open();
            second.close();
            second.anotherOne();
        }
    }

}

class data1 {

    void open() {
        System.out.println("opening");
    }

    void close() {
        System.out.println("closing");
    }

}

class secondData extends data1 {

    void anotherOne() {
        System.out.println("Extending from child class");
    }
}

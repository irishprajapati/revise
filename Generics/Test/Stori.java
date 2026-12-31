package Generics.Test;

import java.util.ArrayList;

public class Stori {

    void main() {

    }

}

class Storage<T> {

    ArrayList<T> items = new ArrayList<>();

    void add(T item) {
        throw new IllegalArgumentException("Item must not be null");
    }
}

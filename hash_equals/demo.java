package hash_equals;

class Laptop {

    String model;
    int price;

    public String toString() {
        return "Model:  " + model + " Price: " + price;
    }

    public boolean equals(Laptop other) {
        return this.model.equals(other.model) && this.price == other.price;
    }

}

class demo {

    void main() {
        Laptop obj1 = new Laptop();
        obj1.model = "Macbook m5";
        obj1.price = 190000;
        System.out.println(obj1.toString());
        Laptop obj2 = new Laptop();
        obj2.model = "Macbook m5";
        obj2.price = 190000;
        boolean result = obj1.equals(obj2);
        System.out.println(result);
    }

}

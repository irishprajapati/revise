package Generics.wildcards;
import java.util.ArrayList;
import java.util.List;

public class system {

    void main() {
        List<Vehicle> vehicles = new ArrayList<>();
        List<Car> cars = new ArrayList<>();
        List<Bike> bikes = new ArrayList<>();
        inspectVechiles();
        inspectVechiles(new cars());

        

    }
    static void inspectVechiles(List<? extends Vehicle> values){
        for(Vehicle vehicle: values){
            vehicle.start();

        }
    }

}

class Vehicle {

    void start() {
        System.out.println("Vehicle started");
    }
}

class Car extends Vehicle {

    void drive() {
        System.out.println("Car is driving");
    }
}

class Bike extends Vehicle {

    void ride() {
        System.out.println("Bike is riding");
    }
}

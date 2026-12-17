package Immutable;

public class demo2 {

}
//mutable class
//defensive copy of college

final class College {

    private final String name;
    private final int age;
    private final String location;

    public College(String name, int age, String location) {
        this.name = name;
        this.age = age;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getLocation() {
        return location;
    }

    // public void setName(String name) {
    //     this.name = name;
    // }
    // public void setAge(int age) {
    //     this.age = age;
    // }
    // public void setLocation(String location) {
    //     this.location = location;
    // }
}

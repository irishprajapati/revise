package Immutable;

public class demo {

    // int age;
    // String name;
    // public demo(int age, String name) {
    //     this.age = age;
    //     this.name = name;
    // }
    // //no argument constructor
    // public demo() {
    // }
    // public int getAge() {
    //     return age;
    // }
    // public void setAge(int age) {
    //     this.age = age;
    // }
    // public String getName() {
    //     return name;
    // }
    // public void setName(String name) {
    //     this.name = name;
    // }
    // public void display() {
    //     System.out.println("Name: " + name + "Age: " + age);
    // }
    // void main() {
    //     demo d1 = new demo(21, "test");
    //     d1.display();
    // }
    void main() {
        Student s1 = new Student(21, "Nikhil", "Xaviers");
        System.out.println(s1.getName() + s1.getAge());
    }
}
//rules of immutable objects

final class Student { //marked class as final 

    private final int age;
    private final String name;
    private final String collegeName;

    Student(int age, String name, String collegeName) {
        this.age = age;
        this.name = name;
        this.collegeName = collegeName;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public String getCollegeName() {
        return collegeName;
    }

}

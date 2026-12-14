package OOPS.StudentManagement;

public class Person {

    //parent class
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void displayPersonalDetails() {
        System.out.println("Name: " + name + "Age: " + age);
    }
}

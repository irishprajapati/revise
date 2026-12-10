package OOPS;

public class student {

    private String name;
    private int age;

    public student(String name, int age) {
        this.name = name;
        this.age = age;

    }

    public String getName() {
        return name;
    }

    public void birthday() {
        age++;
    }

    public void display() {
        System.out.println("Student name is Mr." + name + " with the age of " + age);
    }
}

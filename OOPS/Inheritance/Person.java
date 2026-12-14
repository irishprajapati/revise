package OOPS.Inheritance;

public class Person {

    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        if (age <= 0) {
            this.age = 0;
        } else {
            this.age = age;
        }
    }

    //getters for name and age
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void introduce() {
        System.out.println("Hi I am " + name + " Age: " + age);
    }
}

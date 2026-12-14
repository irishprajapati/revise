package OOPS.Inheritance;

public class first {

    private String name;
    private int age;

    public first(String name, int age) {
        this.name = name;
        if (age <= 0 || age > 120) {
            System.out.println("Invalid age");
            this.age = 0;
        } else {
            this.age = age;
        }
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        if (age <= 0 || age > 120) {
            System.out.println("invalid age");
        } else {
            this.age = age;
        }
    }

    public int getAge() {
        return age;
    }

    public void introduce() {
        System.out.println("Hi, I am " + name + ", age " + age);
    }
}

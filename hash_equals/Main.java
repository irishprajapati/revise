package hash_equals;

public class Main {

    void main() {
        Student s1 = new Student("data1", 11);
        Student s2 = new Student("subhaa", 22);
        s1.displayData();
        System.out.println("Student: " + s1);
    }

}

class Student {

    private String name;
    private int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayData() {
        System.out.println("Name: " + name + "Age: " + age);
    }

    @Override
    public String toString() {
        return "Student[name: " + name + ", age:  " + age + "]";
    }

}

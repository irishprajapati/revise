package OOPS.Polymorphism;

public class Main {

    public static void main(String[] args) {
        Student s1 = new Student("test1", "BBA");
        s1.introduce();
        Teacher t1 = new Teacher("hulaki", "BBA");
        t1.introduce();
    }
}

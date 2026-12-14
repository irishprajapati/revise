package OOPS.Polymorphism;

public class Student extends Person {

    private String course;

    public Student(String name, String course) {
        super(name); //from the parent class of person
        this.course = course;
    }

    @Override
    public void introduce() {
        System.out.println("Hi, I am " + getName() + ", studying " + course);
    }

}

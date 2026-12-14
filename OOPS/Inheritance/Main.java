package OOPS.Inheritance;

public class Main extends first {

    private String course;

    public Main(String name, int age, String course) {
        super(name, age);
        this.course = course;
    }

    public void study() {
        System.out.println(getName() + " is studying " + course);
    }

    public static void main(String[] args) {
        first f1 = new first("Ram", 20);
        System.out.println(f1);
        f1.introduce();
    }
}

package OOPS.Inheritance;

public class Database {

    public static void main(String[] args) {
        Student s1 = new Student("ram", 11, "BBA");
        Student s2 = new Student("haribahadur", 11, "BBA");
        Teacher t1 = new Teacher("raman", 23, "BBS", 1000000);
        s1.introduce();
        s2.introduce();
        s1.showRoll();
        s2.showRoll();
        t1.teach();
        t1.giveRaise(10);
        System.out.println(s1.getName());
    }
}

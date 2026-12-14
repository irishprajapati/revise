package OOPS.Inheritance;

public class Developer extends Employee {

    String programmingLanguage;

    public Developer(String name, double salary, String programmingLanguage) {
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    public void displayLanguage() {
        System.out.println("Language: " + programmingLanguage);
    }

    public static void main(String[] args) {
        Developer user1 = new Developer("text1", 90000, "Java");
        user1.displayDetails();
        user1.displayLanguage();
    }
}

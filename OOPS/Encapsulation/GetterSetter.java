package OOPS.Encapsulation;

public class GetterSetter {

    private String name;
    private int age;

    //getter 
    public String getName() {
        return name;
    }

    //validation in the age
    public void setAge(int age) {
        if (age < 0 || age > 150) {
            System.out.println("Invalid age");
        } else {
            this.age = age;
        }
    }

    public int getAge() {
        return age;
    }

}

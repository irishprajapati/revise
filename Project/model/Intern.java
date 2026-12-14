package Project.model;

public class Intern extends Employee {

    private static final double stipend = 15000;

    public Intern(String name) {
        super(name);
    }

    @Override
    public double calculateMonthlyPay() {
        return stipend;
    }

    @Override
    public String getRole() {
        return "Intern";
    }

}

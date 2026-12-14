package Project.service;

import Project.model.Employee;
import java.util.List;

public class PayRollService {

    private static final double TAX_THRESHOLD = 25000;
    private static final double TAX_RATE = 0.10;

    public double calculateTax(double gross) {
        if (gross > TAX_THRESHOLD) {
            return gross * TAX_RATE;
        }
        return 0;
    }

    public void processPayroll(List<Employee> employees) {
        double totalGross = 0;
        double totalTax = 0;
        double totalNet = 0;
        for (Employee e : employees) {
            double gross = e.calculateMonthlyPay();
            double tax = calculateTax(gross);
            double net = gross - tax;
            System.out.printf("%s | Gross: %.2f | Tax: %.2f | Net: %.2f%n",
                    e, gross, tax, net);
            totalGross += gross;
            totalTax += tax;
            totalNet += net;
        }
        System.out.printf("Total gross: %.2f%n", totalGross);
        System.out.printf("Total tax: %.2f%n", totalTax);
        System.out.printf("Total net: %.2f%n", totalNet);
    }

}

package Project.app;

import Project.model.ContractEmployee;
import Project.model.Employee;
import Project.model.FullTimeEmployee;
import Project.model.Intern;
import Project.service.PayRollService;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new FullTimeEmployee("sathi", 200000));
        employees.add(new ContractEmployee("Dipesh", 25.5, 128));
        employees.add(new Intern("Kiran"));
        new PayRollService().processPayroll(employees);
    }

}

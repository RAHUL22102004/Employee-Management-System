import java.util.*;

public class EmployeeReportGenerator {

    public static void salaryReport(List<Employee> employees) {

        if(employees.isEmpty()) {
            System.out.println("No Employees");
            return;
        }

        double total = 0;

        Employee highest = employees.get(0);
        Employee lowest = employees.get(0);

        for(Employee emp : employees) {

            total += emp.getSalary();

            if(emp.getSalary() > highest.getSalary()) {
                highest = emp;
            }

            if(emp.getSalary() < lowest.getSalary()) {
                lowest = emp;
            }
        }

        System.out.println("\nSALARY REPORT");
        System.out.println("Total Salary : ₹" + total);
        System.out.println("Average Salary : ₹" +
                total / employees.size());

        System.out.println("Highest Salary : "
                + highest.getName());

        System.out.println("Lowest Salary : "
                + lowest.getName());
    }
}
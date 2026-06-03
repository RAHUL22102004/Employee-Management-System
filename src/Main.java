import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeService service = new EmployeeService();

        while(true) {

            System.out.println("\n1.Add");
            System.out.println("2.View");
            System.out.println("3.Search");
            System.out.println("4.Delete");
            System.out.println("5.Report");
            System.out.println("6.Save");
            System.out.println("7.Exit");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("ID: ");
                    String id = sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Position: ");
                    String pos = sc.nextLine();

                    System.out.print("Salary: ");
                    double sal = sc.nextDouble();

                    Employee emp =
                            new Employee(id,name,dept,pos,sal);

                    service.addEmployee(emp);

                    break;

                case 2:
                    service.displayEmployees();
                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Enter ID: ");
                    String searchId = sc.nextLine();

                    System.out.println(
                            service.searchById(searchId)
                    );

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print("Enter ID: ");

                    String deleteId =
                            sc.nextLine();

                    if(service.deleteEmployee(deleteId)) {
                        System.out.println("Deleted");
                    }
                    else {
                        System.out.println("Not Found");
                    }

                    break;

                case 5:
                    EmployeeReportGenerator.salaryReport(
                            service.getEmployees());
                    break;

                case 6:
                    EmployeeFileHandler.save(
                            service.getEmployees());
                    break;

                case 7:
                    System.exit(0);
            }
        }
    }
}
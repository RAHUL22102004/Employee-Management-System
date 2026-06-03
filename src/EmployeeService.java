import java.util.*;

public class EmployeeService {

    private ArrayList<Employee> employees = new ArrayList<>();
    private HashMap<String, Employee> employeeMap = new HashMap<>();

    public void addEmployee(Employee employee) {

        if(employeeMap.containsKey(employee.getId())) {
            throw new RuntimeException("Employee ID already exists");
        }

        employees.add(employee);
        employeeMap.put(employee.getId(), employee);
    }

    public void displayEmployees() {

        if(employees.isEmpty()) {
            System.out.println("No Employees Found");
            return;
        }

        employees.forEach(System.out::println);
    }

    public Employee searchById(String id) {
        return employeeMap.get(id);
    }

    public List<Employee> searchByDepartment(String department) {

        List<Employee> result = new ArrayList<>();

        for(Employee emp : employees) {

            if(emp.getDepartment().equalsIgnoreCase(department)) {
                result.add(emp);
            }
        }

        return result;
    }

    public List<Employee> searchByName(String name) {

        List<Employee> result = new ArrayList<>();

        for(Employee emp : employees) {

            if(emp.getName().toLowerCase()
                    .contains(name.toLowerCase())) {

                result.add(emp);
            }
        }

        return result;
    }

    public boolean deleteEmployee(String id) {

        Employee emp = employeeMap.get(id);

        if(emp == null) {
            return false;
        }

        employees.remove(emp);
        employeeMap.remove(id);

        return true;
    }

    public boolean updateSalary(String id, double salary) {

        Employee emp = employeeMap.get(id);

        if(emp == null) {
            return false;
        }

        emp.setSalary(salary);

        return true;
    }

    public ArrayList<Employee> getEmployees() {
        return employees;
    }

    public HashMap<String, Employee> getEmployeeMap() {
        return employeeMap;
    }
}
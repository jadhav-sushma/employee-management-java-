import java.util.ArrayList;
import java.util.HashMap;

public class EmployeeManager {
    private ArrayList<Employee> employees = new ArrayList<>();
    private HashMap<Integer, Employee> employeeMap = new HashMap<>();

    // CREATE
    public void addEmployee(Employee emp) {
        if (employeeMap.containsKey(emp.getId())) {
            System.out.println("Error: Employee ID already exists!");
            return;
        }
        employees.add(emp);
        employeeMap.put(emp.getId(), emp);
        System.out.println("Employee added successfully!");
    }

    // READ
    public void viewAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    // UPDATE
    public void updateEmployee(int id, String name, double salary) {
        Employee e = employeeMap.get(id);
        if (e == null) {
            System.out.println("Employee not found!");
            return;
        }
        e.setName(name);
        e.setSalary(salary);
        System.out.println("Employee updated!");
    }

    // DELETE
    public void deleteEmployee(int id) {
        Employee e = employeeMap.remove(id);
        if (e == null) {
            System.out.println("Employee not found!");
            return;
        }
        employees.remove(e);
        System.out.println("Employee deleted!");
    }

    // SEARCH
    public void searchEmployee(int id) {
        Employee e = employeeMap.get(id);
        if (e == null) System.out.println("Employee not found!");
        else System.out.println(e);
    }
}
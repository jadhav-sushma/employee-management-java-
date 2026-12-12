import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (!Login.checkLogin())
       {
            return;
       }
        Scanner sc = new Scanner(System.in);
        EmployeeManager manager = new EmployeeManager();
        int choice = 0;

        while (choice != 6) {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Search Employee");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();
                        System.out.print("Enter Salary: ");
                        double sal = Double.parseDouble(sc.nextLine());
                        manager.addEmployee(new Employee(id, name, dept, sal));
                        break;
                    case 2:
                        manager.viewAllEmployees();
                        break;
                    case 3:
                        System.out.print("Enter ID to update: ");
                        int uid = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter New Name: ");
                        String nname = sc.nextLine();
                        System.out.print("Enter New Salary: ");
                        double nsal = Double.parseDouble(sc.nextLine());
                        manager.updateEmployee(uid, nname, nsal);
                        break;
                    case 4:
                        System.out.print("Enter ID to delete: ");
                        int did = Integer.parseInt(sc.nextLine());
                        manager.deleteEmployee(did);
                        break;
                    case 5:
                        System.out.print("Enter ID to search: ");
                        int sid = Integer.parseInt(sc.nextLine());
                        manager.searchEmployee(sid);
                        break;
                    case 6:
                        System.out.println("Thank you!");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter numbers only! " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Something went wrong: " + e.getMessage());
            }
        }
        sc.close();
    }
}
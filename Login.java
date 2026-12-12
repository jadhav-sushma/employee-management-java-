import java.util.Scanner;

public class Login {
    public static boolean checkLogin() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Username: ");
        String user = sc.nextLine();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine();
        if (user.equals("admin") && pass.equals("admin123")) {
            System.out.println("Login Successful!");
            return true;
        } else {
            System.out.println("Invalid Login!");
            return false;
        }
    }
}
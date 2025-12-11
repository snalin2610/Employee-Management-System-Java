package ems;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();
        System.out.println("=== Employee Management System ===");
        while (true) {
            System.out.println("\n1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. View All Employees");
            System.out.println("5. Get Employee By ID");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int opt = Integer.parseInt(sc.nextLine());
            try {
                switch (opt) {
                    case 1 -> service.addEmployeeInteractive(sc);
                    case 2 -> service.updateEmployeeInteractive(sc);
                    case 3 -> service.deleteEmployeeInteractive(sc);
                    case 4 -> service.viewAllEmployees();
                    case 5 -> service.viewEmployeeByIdInteractive(sc);
                    case 6 -> { System.out.println("Exiting..."); service.close(); sc.close(); return; }
                    default -> System.out.println("Invalid option. Try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

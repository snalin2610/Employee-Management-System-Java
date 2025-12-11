package ems;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class EmployeeService {
    private final EmployeeDAO dao = new EmployeeDAO();

    public EmployeeService() {
        try {
            dao.createTableIfNotExists();
        } catch (SQLException e) {
            throw new RuntimeException("DB Init failed: " + e.getMessage(), e);
        }
    }

    public void addEmployeeInteractive(Scanner sc) {
        try {
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter department: ");
            String dept = sc.nextLine();
            System.out.print("Enter email: ");
            String email = sc.nextLine();
            System.out.print("Enter salary: ");
            double sal = Double.parseDouble(sc.nextLine());
            Employee emp = new Employee(name, dept, email, sal);
            int id = dao.addEmployee(emp);
            System.out.println("Employee added with ID: " + id);
        } catch (SQLException e) {
            System.out.println("Error adding employee: " + e.getMessage());
        }
    }

    public void updateEmployeeInteractive(Scanner sc) {
        try {
            System.out.print("Enter employee ID to update: ");
            int id = Integer.parseInt(sc.nextLine());
            Employee existing = dao.getEmployeeById(id);
            if (existing == null) {
                System.out.println("Employee not found");
                return;
            }
            System.out.print("Enter name (current: " + existing.getName() + "): ");
            String name = sc.nextLine();
            if (name.isBlank()) name = existing.getName();
            System.out.print("Enter department (current: " + existing.getDepartment() + "): ");
            String dept = sc.nextLine();
            if (dept.isBlank()) dept = existing.getDepartment();
            System.out.print("Enter email (current: " + existing.getEmail() + "): ");
            String email = sc.nextLine();
            if (email.isBlank()) email = existing.getEmail();
            System.out.print("Enter salary (current: " + existing.getSalary() + "): ");
            String salStr = sc.nextLine();
            double sal = salStr.isBlank() ? existing.getSalary() : Double.parseDouble(salStr);
            Employee emp = new Employee(id, name, dept, email, sal);
            boolean ok = dao.updateEmployee(emp);
            System.out.println(ok ? "Employee updated." : "Update failed.");
        } catch (SQLException e) {
            System.out.println("Error updating employee: " + e.getMessage());
        }
    }

    public void deleteEmployeeInteractive(Scanner sc) {
        try {
            System.out.print("Enter employee ID to delete: ");
            int id = Integer.parseInt(sc.nextLine());
            boolean ok = dao.deleteEmployee(id);
            System.out.println(ok ? "Employee deleted." : "Delete failed / not found.");
        } catch (SQLException e) {
            System.out.println("Error deleting employee: " + e.getMessage());
        }
    }

    public void viewAllEmployees() {
        try {
            List<Employee> list = dao.getAllEmployees();
            if (list.isEmpty()) {
                System.out.println("No employees found.");
            } else {
                list.forEach(System.out::println);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching employees: " + e.getMessage());
        }
    }

    public void viewEmployeeByIdInteractive(Scanner sc) {
        try {
            System.out.print("Enter employee ID: ");
            int id = Integer.parseInt(sc.nextLine());
            Employee emp = dao.getEmployeeById(id);
            if (emp == null) System.out.println("Employee not found.");
            else System.out.println(emp);
        } catch (SQLException e) {
            System.out.println("Error fetching employee: " + e.getMessage());
        }
    }

    public void close() {
        // nothing to close currently
    }
}

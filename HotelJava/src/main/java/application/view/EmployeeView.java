package application.view;

import application.domain.Employee;
import application.domain.EmployeeRole;
import application.ports.IEmployeeService;
import application.util.Validator;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * View layer for Employee management
 */
public class EmployeeView {
    
    private final IEmployeeService employeeService;
    private final Scanner scanner;
    
    public EmployeeView(IEmployeeService employeeService, Scanner scanner) {
        this.employeeService = employeeService;
        this.scanner = scanner;
    }
    
    public void showMenu() {
        while (true) {
            System.out.println("\n=== EMPLOYEE MANAGEMENT ===");
            System.out.println("1. Create Employee");
            System.out.println("2. List All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. View Employees by Role");
            System.out.println("7. Deactivate Employee");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose an option: ");
            
            try {
                int option = Integer.parseInt(scanner.nextLine().trim());
                
                switch (option) {
                    case 1: createEmployee(); break;
                    case 2: listAllEmployees(); break;
                    case 3: searchEmployee(); break;
                    case 4: updateEmployee(); break;
                    case 5: deleteEmployee(); break;
                    case 6: viewByRole(); break;
                    case 7: deactivateEmployee(); break;
                    case 0: return;
                    default: System.out.println("Invalid option!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
    
    private void createEmployee() {
        System.out.println("\n--- Create New Employee ---");
        
        try {
            System.out.print("First Name: ");
            String firstName = scanner.nextLine().trim();
            
            System.out.print("Last Name: ");
            String lastName = scanner.nextLine().trim();
            
            System.out.print("Document ID: ");
            String documentId = scanner.nextLine().trim();
            
            System.out.print("Email: ");
            String email = scanner.nextLine().trim();
            
            System.out.print("Phone: ");
            String phone = scanner.nextLine().trim();
            
            // Display role options
            System.out.println("\nAvailable Roles:");
            EmployeeRole[] roles = EmployeeRole.values();
            for (int i = 0; i < roles.length; i++) {
                System.out.printf("%d. %s%n", i + 1, roles[i].getDisplayName());
            }
            System.out.print("Choose role (1-" + roles.length + "): ");
            int roleChoice = Integer.parseInt(scanner.nextLine().trim()) - 1;
            EmployeeRole role = roles[roleChoice];
            
            System.out.print("Salary: ");
            Double salary = Double.parseDouble(scanner.nextLine().trim());
            
            System.out.print("Hire Date (yyyy-MM-dd): ");
            LocalDate hireDate = Validator.parseDate(scanner.nextLine().trim());
            
            Employee employee = new Employee(null, firstName, lastName, documentId,
                                            email, phone, role, salary, hireDate);
            
            Employee created = employeeService.createEmployee(employee);
            System.out.println("✓ Employee created successfully! ID: " + created.getId());
            
        } catch (Exception e) {
            System.out.println("✗ Failed to create employee: " + e.getMessage());
        }
    }
    
    private void listAllEmployees() {
        System.out.println("\n--- All Employees ---");
        List<Employee> employees = employeeService.findAllEmployees();
        
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        
        System.out.printf("%-5s %-25s %-20s %-25s %-12s %-10s%n",
                         "ID", "Name", "Role", "Email", "Salary", "Status");
        System.out.println("-".repeat(110));
        
        for (Employee emp : employees) {
            System.out.printf("%-5d %-25s %-20s %-25s $%-11.2f %-10s%n",
                             emp.getId(),
                             emp.getFullName(),
                             emp.getRole().getDisplayName(),
                             emp.getEmail(),
                             emp.getSalary(),
                             emp.isActive() ? "Active" : "Inactive");
        }
    }
    
    private void searchEmployee() {
        System.out.print("\nEnter Employee ID: ");
        Long id = Long.parseLong(scanner.nextLine().trim());
        
        try {
            Employee employee = employeeService.findEmployeeById(id);
            System.out.println("\n" + employee);
        } catch (Exception e) {
            System.out.println("✗ Employee not found: " + e.getMessage());
        }
    }
    
    private void updateEmployee() {
        System.out.print("\nEnter Employee ID to update: ");
        Long id = Long.parseLong(scanner.nextLine().trim());
        
        try {
            Employee employee = employeeService.findEmployeeById(id);
            System.out.println("Current data: " + employee);
            
            System.out.print("New Salary (press Enter to skip): ");
            String salaryStr = scanner.nextLine().trim();
            if (!salaryStr.isEmpty()) {
                employee.setSalary(Double.parseDouble(salaryStr));
            }
            
            employeeService.updateEmployee(employee);
            System.out.println("✓ Employee updated successfully!");
            
        } catch (Exception e) {
            System.out.println("✗ Failed to update employee: " + e.getMessage());
        }
    }
    
    private void deleteEmployee() {
        System.out.print("\nEnter Employee ID to delete: ");
        Long id = Long.parseLong(scanner.nextLine().trim());
        
        try {
            Employee employee = employeeService.findEmployeeById(id);
            System.out.println("Employee to delete: " + employee.getFullName());
            System.out.print("Confirm deletion? (yes/no): ");
            
            if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
                employeeService.deleteEmployee(id);
                System.out.println("✓ Employee deleted successfully!");
            } else {
                System.out.println("Deletion cancelled.");
            }
            
        } catch (Exception e) {
            System.out.println("✗ Failed to delete employee: " + e.getMessage());
        }
    }
    
    private void viewByRole() {
        System.out.println("\nAvailable Roles:");
        EmployeeRole[] roles = EmployeeRole.values();
        for (int i = 0; i < roles.length; i++) {
            System.out.printf("%d. %s%n", i + 1, roles[i].getDisplayName());
        }
        System.out.print("Choose role: ");
        int choice = Integer.parseInt(scanner.nextLine().trim()) - 1;
        
        List<Employee> employees = employeeService.findEmployeesByRole(roles[choice]);
        
        if (employees.isEmpty()) {
            System.out.println("No employees found for this role.");
            return;
        }
        
        System.out.println("\n--- " + roles[choice].getDisplayName() + " Employees ---");
        for (Employee emp : employees) {
            System.out.println(emp.getFullName() + " - " + emp.getEmail());
        }
    }
    
    private void deactivateEmployee() {
        System.out.print("\nEnter Employee ID to deactivate: ");
        Long id = Long.parseLong(scanner.nextLine().trim());
        
        try {
            employeeService.deactivateEmployee(id);
            System.out.println("✓ Employee deactivated successfully!");
        } catch (Exception e) {
            System.out.println("✗ Failed to deactivate employee: " + e.getMessage());
        }
    }
}

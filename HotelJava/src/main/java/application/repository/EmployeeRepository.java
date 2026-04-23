package application.repository;

import application.domain.Employee;
import application.domain.EmployeeRole;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * Repository for Employee entities using in-memory storage
 * Implements Singleton pattern
 */
public class EmployeeRepository {
    private static EmployeeRepository instance;
    private final List<Employee> employees;
    private final AtomicLong idGenerator;

    // Private constructor for Singleton
    private EmployeeRepository() {
        this.employees = new ArrayList<>();
        this.idGenerator = new AtomicLong(1);
    }

    /**
     * Gets the singleton instance
     */
    public static synchronized EmployeeRepository getInstance() {
        if (instance == null) {
            instance = new EmployeeRepository();
        }
        return instance;
    }

    /**
     * Saves an employee (create or update)
     */
    public Employee save(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }

        if (employee.getId() == null) {
            // New employee - generate ID
            employee.setId(idGenerator.getAndIncrement());
            employees.add(employee);
        } else {
            // Update existing employee
            Optional<Employee> existing = findById(employee.getId());
            if (existing.isPresent()) {
                employees.remove(existing.get());
                employees.add(employee);
            } else {
                throw new IllegalArgumentException(
                    "Cannot update non-existent employee with ID: " + employee.getId());
            }
        }
        return employee;
    }

    /**
     * Finds all employees
     */
    public List<Employee> findAll() {
        return new ArrayList<>(employees);
    }

    /**
     * Finds an employee by ID
     */
    public Optional<Employee> findById(Long id) {
        return employees.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }

    /**
     * Finds an employee by document ID
     */
    public Optional<Employee> findByDocumentId(String documentId) {
        return employees.stream()
                .filter(e -> e.getDocumentId().equalsIgnoreCase(documentId))
                .findFirst();
    }

    /**
     * Finds employees by role
     */
    public List<Employee> findByRole(EmployeeRole role) {
        return employees.stream()
                .filter(e -> e.getRole() == role)
                .collect(Collectors.toList());
    }

    /**
     * Finds active employees
     */
    public List<Employee> findActiveEmployees() {
        return employees.stream()
                .filter(Employee::isActive)
                .collect(Collectors.toList());
    }

    /**
     * Deletes an employee by ID
     */
    public boolean deleteById(Long id) {
        return employees.removeIf(e -> e.getId().equals(id));
    }

    /**
     * Gets count of employees
     */
    public long count() {
        return employees.size();
    }

    /**
     * Checks if an employee exists by ID
     */
    public boolean existsById(Long id) {
        return employees.stream().anyMatch(e -> e.getId().equals(id));
    }

    /**
     * Clears all employees (useful for testing)
     */
    public void clear() {
        employees.clear();
        idGenerator.set(1);
    }
}

package application.service;

import application.domain.Employee;
import application.domain.EmployeeRole;
import application.ports.IEmployeeService;
import application.repository.EmployeeRepository;
import java.util.List;

/**
 * Implementation of Employee Service
 */
public class EmployeeServiceImpl implements IEmployeeService {
    
    private final EmployeeRepository employeeRepository;
    
    public EmployeeServiceImpl() {
        this.employeeRepository = EmployeeRepository.getInstance();
    }
    
    @Override
    public Employee createEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }
        
        // Check for duplicate document ID
        if (employeeRepository.findByDocumentId(employee.getDocumentId()).isPresent()) {
            throw new IllegalArgumentException(
                "Employee with document ID " + employee.getDocumentId() + " already exists");
        }
        
        return employeeRepository.save(employee);
    }
    
    @Override
    public Employee updateEmployee(Employee employee) {
        if (employee == null || employee.getId() == null) {
            throw new IllegalArgumentException("Employee and ID cannot be null");
        }
        
        if (!employeeRepository.existsById(employee.getId())) {
            throw new IllegalArgumentException("Employee with ID " + employee.getId() + " not found");
        }
        
        return employeeRepository.save(employee);
    }
    
    @Override
    public Employee findEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee with ID " + id + " not found"));
    }
    
    @Override
    public List<Employee> findAllEmployees() {
        return employeeRepository.findAll();
    }
    
    @Override
    public void deleteEmployee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new IllegalArgumentException("Employee with ID " + id + " not found");
        }
        
        if (!employeeRepository.deleteById(id)) {
            throw new IllegalArgumentException("Failed to delete employee with ID " + id);
        }
    }
    
    @Override
    public List<Employee> findEmployeesByRole(EmployeeRole role) {
        if (role == null) {
            throw new IllegalArgumentException("Role cannot be null");
        }
        return employeeRepository.findByRole(role);
    }
    
    @Override
    public List<Employee> findActiveEmployees() {
        return employeeRepository.findActiveEmployees();
    }
    
    @Override
    public void deactivateEmployee(Long id) {
        Employee employee = findEmployeeById(id);
        employee.setActive(false);
        employeeRepository.save(employee);
    }
    
    @Override
    public void activateEmployee(Long id) {
        Employee employee = findEmployeeById(id);
        employee.setActive(true);
        employeeRepository.save(employee);
    }
}

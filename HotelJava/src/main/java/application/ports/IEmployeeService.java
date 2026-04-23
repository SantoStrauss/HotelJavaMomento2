package application.ports;

import application.domain.Employee;
import application.domain.EmployeeRole;
import java.util.List;

/**
 * Port (Interface) for Employee Service
 */
public interface IEmployeeService {
    
    Employee createEmployee(Employee employee);
    
    Employee updateEmployee(Employee employee);
    
    Employee findEmployeeById(Long id);
    
    List<Employee> findAllEmployees();
    
    void deleteEmployee(Long id);
    
    List<Employee> findEmployeesByRole(EmployeeRole role);
    
    List<Employee> findActiveEmployees();
    
    void deactivateEmployee(Long id);
    
    void activateEmployee(Long id);
}

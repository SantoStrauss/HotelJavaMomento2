package application.domain;

import java.time.LocalDate;

/**
 * Employee entity representing a hotel employee
 */
public class Employee {
    private Long id;
    private String firstName;
    private String lastName;
    private String documentId;
    private String email;
    private String phoneNumber;
    private EmployeeRole role;
    private Double salary;
    private LocalDate hireDate;
    private boolean active;

    // Constructors
    public Employee() {
        this.active = true; // Default to active
    }

    public Employee(Long id, String firstName, String lastName, 
                   String documentId, String email, String phoneNumber,
                   EmployeeRole role, Double salary, LocalDate hireDate) {
        this.id = id;
        setFirstName(firstName);
        setLastName(lastName);
        setDocumentId(documentId);
        setEmail(email);
        setPhoneNumber(phoneNumber);
        setRole(role);
        setSalary(salary);
        setHireDate(hireDate);
        this.active = true;
    }

    // Getters and Setters with validation
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("First name cannot be null or empty");
        }
        this.firstName = firstName.trim();
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Last name cannot be null or empty");
        }
        this.lastName = lastName.trim();
    }

    public String getDocumentId() {
        return documentId;
    }

    public void setDocumentId(String documentId) {
        if (documentId == null || documentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Document ID cannot be null or empty");
        }
        this.documentId = documentId.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        this.email = email.trim().toLowerCase();
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be null or empty");
        }
        this.phoneNumber = phoneNumber.trim();
    }

    public EmployeeRole getRole() {
        return role;
    }

    public void setRole(EmployeeRole role) {
        if (role == null) {
            throw new IllegalArgumentException("Role cannot be null");
        }
        this.role = role;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        if (salary == null || salary < 0) {
            throw new IllegalArgumentException("Salary must be a positive number");
        }
        this.salary = salary;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        if (hireDate == null) {
            throw new IllegalArgumentException("Hire date cannot be null");
        }
        if (hireDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Hire date cannot be in the future");
        }
        this.hireDate = hireDate;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Returns full name of the employee
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", fullName='" + getFullName() + '\'' +
                ", documentId='" + documentId + '\'' +
                ", email='" + email + '\'' +
                ", role=" + role +
                ", salary=" + salary +
                ", hireDate=" + hireDate +
                ", active=" + active +
                '}';
    }
}

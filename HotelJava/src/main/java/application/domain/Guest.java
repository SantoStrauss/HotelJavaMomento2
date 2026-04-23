package application.domain;

import java.time.LocalDate;

/**
 * Guest entity representing a hotel guest
 * Follows OOP principles with encapsulation and validation
 */
public class Guest {
    private Long id;
    private String firstName;
    private String lastName;
    private String documentId; // ID card or passport number
    private String email;
    private String phoneNumber;
    private LocalDate birthDate;
    private String nationality;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Long assignedRoomId;

    // Constructors
    public Guest() {
    }

    public Guest(Long id, String firstName, String lastName, String documentId, 
                 String email, String phoneNumber, LocalDate birthDate, String nationality) {
        this.id = id;
        setFirstName(firstName);
        setLastName(lastName);
        setDocumentId(documentId);
        setEmail(email);
        setPhoneNumber(phoneNumber);
        setBirthDate(birthDate);
        setNationality(nationality);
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

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        if (birthDate == null) {
            throw new IllegalArgumentException("Birth date cannot be null");
        }
        if (birthDate.isAfter(LocalDate.now().minusYears(18))) {
            throw new IllegalArgumentException("Guest must be at least 18 years old");
        }
        this.birthDate = birthDate;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        if (nationality == null || nationality.trim().isEmpty()) {
            throw new IllegalArgumentException("Nationality cannot be null or empty");
        }
        this.nationality = nationality.trim();
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        if (checkOutDate != null && checkInDate != null && checkOutDate.isBefore(checkInDate)) {
            throw new IllegalArgumentException("Check-out date cannot be before check-in date");
        }
        this.checkOutDate = checkOutDate;
    }

    public Long getAssignedRoomId() {
        return assignedRoomId;
    }

    public void setAssignedRoomId(Long assignedRoomId) {
        this.assignedRoomId = assignedRoomId;
    }

    /**
     * Returns full name of the guest
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    /**
     * Checks if guest is currently checked in
     */
    public boolean isCheckedIn() {
        return checkInDate != null && checkOutDate == null;
    }

    @Override
    public String toString() {
        return "Guest{" +
                "id=" + id +
                ", fullName='" + getFullName() + '\'' +
                ", documentId='" + documentId + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", nationality='" + nationality + '\'' +
                ", assignedRoomId=" + assignedRoomId +
                ", checkedIn=" + isCheckedIn() +
                '}';
    }
}

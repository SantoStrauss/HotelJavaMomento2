package application.domain;

import application.domain.*;
import java.time.LocalDate;

/**
 * Factory class for creating entity instances
 * Simplifies object creation with validation
 */
public class EntityFactory {
    
    /**
     * Creates a Guest instance
     */
    public static Guest createGuest(String firstName, String lastName, String documentId,
                                   String email, String phoneNumber, 
                                   LocalDate birthDate, String nationality) {
        return new Guest(null, firstName, lastName, documentId, 
                        email, phoneNumber, birthDate, nationality);
    }
    
    /**
     * Creates an Employee instance
     */
    public static Employee createEmployee(String firstName, String lastName, String documentId,
                                         String email, String phoneNumber,
                                         EmployeeRole role, Double salary, LocalDate hireDate) {
        return new Employee(null, firstName, lastName, documentId,
                          email, phoneNumber, role, salary, hireDate);
    }
    
    /**
     * Creates a BedRoom instance
     */
    public static BedRoom createBedRoom(String roomNumber, BedRoomType type,
                                       Double pricePerNight, Integer floor, Integer capacity) {
        return new BedRoom(null, roomNumber, type, pricePerNight, floor, capacity);
    }
}

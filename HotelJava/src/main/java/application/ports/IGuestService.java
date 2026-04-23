package application.ports;

import application.domain.Guest;
import java.time.LocalDate;
import java.util.List;

/**
 * Port (Interface) for Guest Service
 * Defines the contract for guest management operations
 */
public interface IGuestService {
    
    /**
     * Creates a new guest
     */
    Guest createGuest(Guest guest);
    
    /**
     * Updates an existing guest
     */
    Guest updateGuest(Guest guest);
    
    /**
     * Finds a guest by ID
     */
    Guest findGuestById(Long id);
    
    /**
     * Finds all guests
     */
    List<Guest> findAllGuests();
    
    /**
     * Deletes a guest by ID
     */
    void deleteGuest(Long id);
    
    /**
     * Checks in a guest to a room
     */
    void checkInGuest(Long guestId, Long roomId, LocalDate checkInDate);
    
    /**
     * Checks out a guest from their room
     */
    void checkOutGuest(Long guestId, LocalDate checkOutDate);
    
    /**
     * Finds currently checked-in guests
     */
    List<Guest> findCheckedInGuests();
    
    /**
     * Searches guests by name (first or last)
     */
    List<Guest> searchGuestsByName(String name);
}

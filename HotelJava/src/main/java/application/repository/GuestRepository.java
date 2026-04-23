package application.repository;

import application.domain.Guest;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Repository for Guest entities using in-memory storage
 * Implements Singleton pattern
 */
public class GuestRepository {
    private static GuestRepository instance;
    private final List<Guest> guests;
    private final AtomicLong idGenerator;

    // Private constructor for Singleton
    private GuestRepository() {
        this.guests = new ArrayList<>();
        this.idGenerator = new AtomicLong(1);
    }

    /**
     * Gets the singleton instance
     */
    public static synchronized GuestRepository getInstance() {
        if (instance == null) {
            instance = new GuestRepository();
        }
        return instance;
    }

    /**
     * Saves a guest (create or update)
     */
    public Guest save(Guest guest) {
        if (guest == null) {
            throw new IllegalArgumentException("Guest cannot be null");
        }

        if (guest.getId() == null) {
            // New guest - generate ID
            guest.setId(idGenerator.getAndIncrement());
            guests.add(guest);
        } else {
            // Update existing guest
            Optional<Guest> existing = findById(guest.getId());
            if (existing.isPresent()) {
                guests.remove(existing.get());
                guests.add(guest);
            } else {
                throw new IllegalArgumentException(
                    "Cannot update non-existent guest with ID: " + guest.getId());
            }
        }
        return guest;
    }

    /**
     * Finds all guests
     */
    public List<Guest> findAll() {
        return new ArrayList<>(guests); // Return copy to prevent external modification
    }

    /**
     * Finds a guest by ID
     */
    public Optional<Guest> findById(Long id) {
        return guests.stream()
                .filter(g -> g.getId().equals(id))
                .findFirst();
    }

    /**
     * Finds a guest by document ID
     */
    public Optional<Guest> findByDocumentId(String documentId) {
        return guests.stream()
                .filter(g -> g.getDocumentId().equalsIgnoreCase(documentId))
                .findFirst();
    }

    /**
     * Finds guests by email
     */
    public Optional<Guest> findByEmail(String email) {
        return guests.stream()
                .filter(g -> g.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    /**
     * Deletes a guest by ID
     */
    public boolean deleteById(Long id) {
        return guests.removeIf(g -> g.getId().equals(id));
    }

    /**
     * Gets count of guests
     */
    public long count() {
        return guests.size();
    }

    /**
     * Checks if a guest exists by ID
     */
    public boolean existsById(Long id) {
        return guests.stream().anyMatch(g -> g.getId().equals(id));
    }

    /**
     * Clears all guests (useful for testing)
     */
    public void clear() {
        guests.clear();
        idGenerator.set(1);
    }
}

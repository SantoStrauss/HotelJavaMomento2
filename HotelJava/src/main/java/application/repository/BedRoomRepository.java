package application.repository;

import application.domain.BedRoom;
import application.domain.BedRoomType;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * Repository for BedRoom entities using in-memory storage
 * Implements Singleton pattern
 */
public class BedRoomRepository {
    private static BedRoomRepository instance;
    private final List<BedRoom> bedRooms;
    private final AtomicLong idGenerator;

    // Private constructor for Singleton
    private BedRoomRepository() {
        this.bedRooms = new ArrayList<>();
        this.idGenerator = new AtomicLong(1);
    }

    /**
     * Gets the singleton instance
     */
    public static synchronized BedRoomRepository getInstance() {
        if (instance == null) {
            instance = new BedRoomRepository();
        }
        return instance;
    }

    /**
     * Saves a bedroom (create or update)
     */
    public BedRoom save(BedRoom bedRoom) {
        if (bedRoom == null) {
            throw new IllegalArgumentException("BedRoom cannot be null");
        }

        if (bedRoom.getId() == null) {
            // New bedroom - generate ID
            bedRoom.setId(idGenerator.getAndIncrement());
            bedRooms.add(bedRoom);
        } else {
            // Update existing bedroom
            Optional<BedRoom> existing = findById(bedRoom.getId());
            if (existing.isPresent()) {
                bedRooms.remove(existing.get());
                bedRooms.add(bedRoom);
            } else {
                throw new IllegalArgumentException(
                    "Cannot update non-existent bedroom with ID: " + bedRoom.getId());
            }
        }
        return bedRoom;
    }

    /**
     * Finds all bedrooms
     */
    public List<BedRoom> findAll() {
        return new ArrayList<>(bedRooms);
    }

    /**
     * Finds a bedroom by ID
     */
    public Optional<BedRoom> findById(Long id) {
        return bedRooms.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst();
    }

    /**
     * Finds a bedroom by room number
     */
    public Optional<BedRoom> findByRoomNumber(String roomNumber) {
        return bedRooms.stream()
                .filter(b -> b.getRoomNumber().equalsIgnoreCase(roomNumber))
                .findFirst();
    }

    /**
     * Finds available bedrooms
     */
    public List<BedRoom> findAvailableRooms() {
        return bedRooms.stream()
                .filter(BedRoom::isAvailable)
                .collect(Collectors.toList());
    }

    /**
     * Finds bedrooms by type
     */
    public List<BedRoom> findByType(BedRoomType type) {
        return bedRooms.stream()
                .filter(b -> b.getType() == type)
                .collect(Collectors.toList());
    }

    /**
     * Finds occupied bedrooms
     */
    public List<BedRoom> findOccupiedRooms() {
        return bedRooms.stream()
                .filter(BedRoom::isOccupied)
                .collect(Collectors.toList());
    }

    /**
     * Deletes a bedroom by ID
     */
    public boolean deleteById(Long id) {
        return bedRooms.removeIf(b -> b.getId().equals(id));
    }

    /**
     * Gets count of bedrooms
     */
    public long count() {
        return bedRooms.size();
    }

    /**
     * Checks if a bedroom exists by ID
     */
    public boolean existsById(Long id) {
        return bedRooms.stream().anyMatch(b -> b.getId().equals(id));
    }

    /**
     * Clears all bedrooms (useful for testing)
     */
    public void clear() {
        bedRooms.clear();
        idGenerator.set(1);
    }
}

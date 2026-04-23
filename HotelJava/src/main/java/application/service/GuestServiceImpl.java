package application.service;

import application.domain.Guest;
import application.domain.BedRoom;
import application.ports.IGuestService;
import application.repository.GuestRepository;
import application.repository.BedRoomRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of Guest Service
 * Handles business logic for guest management
 */
public class GuestServiceImpl implements IGuestService {
    
    private final GuestRepository guestRepository;
    private final BedRoomRepository bedRoomRepository;
    
    public GuestServiceImpl() {
        this.guestRepository = GuestRepository.getInstance();
        this.bedRoomRepository = BedRoomRepository.getInstance();
    }
    
    @Override
    public Guest createGuest(Guest guest) {
        // Validate guest data
        if (guest == null) {
            throw new IllegalArgumentException("Guest cannot be null");
        }
        
        // Check for duplicate document ID
        if (guestRepository.findByDocumentId(guest.getDocumentId()).isPresent()) {
            throw new IllegalArgumentException(
                "Guest with document ID " + guest.getDocumentId() + " already exists");
        }
        
        // Check for duplicate email
        if (guestRepository.findByEmail(guest.getEmail()).isPresent()) {
            throw new IllegalArgumentException(
                "Guest with email " + guest.getEmail() + " already exists");
        }
        
        return guestRepository.save(guest);
    }
    
    @Override
    public Guest updateGuest(Guest guest) {
        if (guest == null || guest.getId() == null) {
            throw new IllegalArgumentException("Guest and ID cannot be null");
        }
        
        // Check if guest exists
        if (!guestRepository.existsById(guest.getId())) {
            throw new IllegalArgumentException("Guest with ID " + guest.getId() + " not found");
        }
        
        return guestRepository.save(guest);
    }
    
    @Override
    public Guest findGuestById(Long id) {
        return guestRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Guest with ID " + id + " not found"));
    }
    
    @Override
    public List<Guest> findAllGuests() {
        return guestRepository.findAll();
    }
    
    @Override
    public void deleteGuest(Long id) {
        Guest guest = findGuestById(id);
        
        // Business rule: cannot delete a checked-in guest
        if (guest.isCheckedIn()) {
            throw new IllegalStateException(
                "Cannot delete a checked-in guest. Check them out first.");
        }
        
        if (!guestRepository.deleteById(id)) {
            throw new IllegalArgumentException("Failed to delete guest with ID " + id);
        }
    }
    
    @Override
    public void checkInGuest(Long guestId, Long roomId, LocalDate checkInDate) {
        // Find guest and room
        Guest guest = findGuestById(guestId);
        BedRoom room = bedRoomRepository.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Room with ID " + roomId + " not found"));
        
        // Business rules validation
        if (guest.isCheckedIn()) {
            throw new IllegalStateException("Guest is already checked in");
        }
        
        if (!room.isAvailable()) {
            throw new IllegalStateException("Room " + room.getRoomNumber() + " is not available");
        }
        
        if (checkInDate == null) {
            checkInDate = LocalDate.now();
        }
        
        // Perform check-in
        guest.setCheckInDate(checkInDate);
        guest.setAssignedRoomId(roomId);
        room.setOccupied(true);
        
        // Save changes
        guestRepository.save(guest);
        bedRoomRepository.save(room);
    }
    
    @Override
    public void checkOutGuest(Long guestId, LocalDate checkOutDate) {
        Guest guest = findGuestById(guestId);
        
        // Business rules validation
        if (!guest.isCheckedIn()) {
            throw new IllegalStateException("Guest is not checked in");
        }
        
        if (checkOutDate == null) {
            checkOutDate = LocalDate.now();
        }
        
        // Find and free the room
        Long roomId = guest.getAssignedRoomId();
        if (roomId != null) {
            bedRoomRepository.findById(roomId).ifPresent(room -> {
                room.setOccupied(false);
                room.setClean(false); // Room needs cleaning after checkout
                bedRoomRepository.save(room);
            });
        }
        
        // Perform checkout
        guest.setCheckOutDate(checkOutDate);
        guest.setAssignedRoomId(null);
        guestRepository.save(guest);
    }
    
    @Override
    public List<Guest> findCheckedInGuests() {
        return guestRepository.findAll().stream()
                .filter(Guest::isCheckedIn)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Guest> searchGuestsByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return findAllGuests();
        }
        
        String searchTerm = name.trim().toLowerCase();
        return guestRepository.findAll().stream()
                .filter(g -> g.getFirstName().toLowerCase().contains(searchTerm) ||
                            g.getLastName().toLowerCase().contains(searchTerm))
                .collect(Collectors.toList());
    }
}

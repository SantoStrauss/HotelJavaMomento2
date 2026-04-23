package application.service;

import application.domain.BedRoom;
import application.domain.BedRoomType;
import application.ports.IBedRoomService;
import application.repository.BedRoomRepository;
import java.util.List;

/**
 * Implementation of BedRoom Service
 */
public class BedRoomServiceImpl implements IBedRoomService {
    
    private final BedRoomRepository bedRoomRepository;
    
    public BedRoomServiceImpl() {
        this.bedRoomRepository = BedRoomRepository.getInstance();
    }
    
    @Override
    public BedRoom createRoom(BedRoom bedRoom) {
        if (bedRoom == null) {
            throw new IllegalArgumentException("BedRoom cannot be null");
        }
        
        // Check for duplicate room number
        if (bedRoomRepository.findByRoomNumber(bedRoom.getRoomNumber()).isPresent()) {
            throw new IllegalArgumentException(
                "Room with number " + bedRoom.getRoomNumber() + " already exists");
        }
        
        return bedRoomRepository.save(bedRoom);
    }
    
    @Override
    public BedRoom updateRoom(BedRoom bedRoom) {
        if (bedRoom == null || bedRoom.getId() == null) {
            throw new IllegalArgumentException("BedRoom and ID cannot be null");
        }
        
        if (!bedRoomRepository.existsById(bedRoom.getId())) {
            throw new IllegalArgumentException("Room with ID " + bedRoom.getId() + " not found");
        }
        
        return bedRoomRepository.save(bedRoom);
    }
    
    @Override
    public BedRoom findRoomById(Long id) {
        return bedRoomRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Room with ID " + id + " not found"));
    }
    
    @Override
    public List<BedRoom> findAllRooms() {
        return bedRoomRepository.findAll();
    }
    
    @Override
    public void deleteRoom(Long id) {
        BedRoom room = findRoomById(id);
        
        // Business rule: cannot delete occupied room
        if (room.isOccupied()) {
            throw new IllegalStateException("Cannot delete an occupied room");
        }
        
        if (!bedRoomRepository.deleteById(id)) {
            throw new IllegalArgumentException("Failed to delete room with ID " + id);
        }
    }
    
    @Override
    public List<BedRoom> findAvailableRooms() {
        return bedRoomRepository.findAvailableRooms();
    }
    
    @Override
    public List<BedRoom> findRoomsByType(BedRoomType type) {
        if (type == null) {
            throw new IllegalArgumentException("Room type cannot be null");
        }
        return bedRoomRepository.findByType(type);
    }
    
    @Override
    public void markRoomAsOccupied(Long roomId) {
        BedRoom room = findRoomById(roomId);
        room.setOccupied(true);
        bedRoomRepository.save(room);
    }
    
    @Override
    public void markRoomAsAvailable(Long roomId) {
        BedRoom room = findRoomById(roomId);
        room.setOccupied(false);
        bedRoomRepository.save(room);
    }
    
    @Override
    public void markRoomAsClean(Long roomId) {
        BedRoom room = findRoomById(roomId);
        room.setClean(true);
        bedRoomRepository.save(room);
    }
    
    @Override
    public void markRoomAsDirty(Long roomId) {
        BedRoom room = findRoomById(roomId);
        room.setClean(false);
        bedRoomRepository.save(room);
    }
}

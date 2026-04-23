package application.ports;

import application.domain.BedRoom;
import application.domain.BedRoomType;
import java.util.List;

/**
 * Port (Interface) for BedRoom Service
 */
public interface IBedRoomService {
    
    BedRoom createRoom(BedRoom bedRoom);
    
    BedRoom updateRoom(BedRoom bedRoom);
    
    BedRoom findRoomById(Long id);
    
    List<BedRoom> findAllRooms();
    
    void deleteRoom(Long id);
    
    List<BedRoom> findAvailableRooms();
    
    List<BedRoom> findRoomsByType(BedRoomType type);
    
    void markRoomAsOccupied(Long roomId);
    
    void markRoomAsAvailable(Long roomId);
    
    void markRoomAsClean(Long roomId);
    
    void markRoomAsDirty(Long roomId);
}

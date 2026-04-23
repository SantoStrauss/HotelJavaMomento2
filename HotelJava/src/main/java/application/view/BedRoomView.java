package application.view;

import application.domain.BedRoom;
import application.domain.BedRoomType;
import application.ports.IBedRoomService;
import java.util.List;
import java.util.Scanner;

/**
 * View layer for BedRoom management
 */
public class BedRoomView {
    
    private final IBedRoomService bedRoomService;
    private final Scanner scanner;
    
    public BedRoomView(IBedRoomService bedRoomService, Scanner scanner) {
        this.bedRoomService = bedRoomService;
        this.scanner = scanner;
    }
    
    public void showMenu() {
        while (true) {
            System.out.println("\n=== ROOM MANAGEMENT ===");
            System.out.println("1. Create Room");
            System.out.println("2. List All Rooms");
            System.out.println("3. View Available Rooms");
            System.out.println("4. Search Room by ID");
            System.out.println("5. Update Room");
            System.out.println("6. Delete Room");
            System.out.println("7. Mark Room as Clean/Dirty");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose an option: ");
            
            try {
                int option = Integer.parseInt(scanner.nextLine().trim());
                
                switch (option) {
                    case 1: createRoom(); break;
                    case 2: listAllRooms(); break;
                    case 3: viewAvailableRooms(); break;
                    case 4: searchRoom(); break;
                    case 5: updateRoom(); break;
                    case 6: deleteRoom(); break;
                    case 7: updateCleaningStatus(); break;
                    case 0: return;
                    default: System.out.println("Invalid option!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
    
    private void createRoom() {
        System.out.println("\n--- Create New Room ---");
        
        try {
            System.out.print("Room Number: ");
            String roomNumber = scanner.nextLine().trim();
            
            // Display room types
            System.out.println("\nRoom Types:");
            BedRoomType[] types = BedRoomType.values();
            for (int i = 0; i < types.length; i++) {
                System.out.printf("%d. %s (Capacity: %d)%n", 
                                 i + 1, types[i].getDisplayName(), 
                                 types[i].getStandardCapacity());
            }
            System.out.print("Choose type (1-" + types.length + "): ");
            int typeChoice = Integer.parseInt(scanner.nextLine().trim()) - 1;
            BedRoomType type = types[typeChoice];
            
            System.out.print("Price Per Night: ");
            Double price = Double.parseDouble(scanner.nextLine().trim());
            
            System.out.print("Floor: ");
            Integer floor = Integer.parseInt(scanner.nextLine().trim());
            
            System.out.print("Capacity: ");
            Integer capacity = Integer.parseInt(scanner.nextLine().trim());
            
            BedRoom room = new BedRoom(null, roomNumber, type, price, floor, capacity);
            BedRoom created = bedRoomService.createRoom(room);
            System.out.println("✓ Room created successfully! ID: " + created.getId());
            
        } catch (Exception e) {
            System.out.println("✗ Failed to create room: " + e.getMessage());
        }
    }
    
    private void listAllRooms() {
        System.out.println("\n--- All Rooms ---");
        List<BedRoom> rooms = bedRoomService.findAllRooms();
        
        if (rooms.isEmpty()) {
            System.out.println("No rooms found.");
            return;
        }
        
        System.out.printf("%-5s %-10s %-20s %-10s %-8s %-10s %-10s%n",
                         "ID", "Room #", "Type", "Price", "Floor", "Occupied", "Clean");
        System.out.println("-".repeat(85));
        
        for (BedRoom room : rooms) {
            System.out.printf("%-5d %-10s %-20s $%-9.2f %-8d %-10s %-10s%n",
                             room.getId(),
                             room.getRoomNumber(),
                             room.getType().getDisplayName(),
                             room.getPricePerNight(),
                             room.getFloor(),
                             room.isOccupied() ? "Yes" : "No",
                             room.isClean() ? "Yes" : "No");
        }
    }
    
    private void viewAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");
        List<BedRoom> rooms = bedRoomService.findAvailableRooms();
        
        if (rooms.isEmpty()) {
            System.out.println("No available rooms.");
            return;
        }
        
        for (BedRoom room : rooms) {
            System.out.printf("Room %s | Type: %s | Price: $%.2f | Floor: %d%n",
                             room.getRoomNumber(),
                             room.getType().getDisplayName(),
                             room.getPricePerNight(),
                             room.getFloor());
        }
    }
    
    private void searchRoom() {
        System.out.print("\nEnter Room ID: ");
        Long id = Long.parseLong(scanner.nextLine().trim());
        
        try {
            BedRoom room = bedRoomService.findRoomById(id);
            System.out.println("\n" + room);
        } catch (Exception e) {
            System.out.println("✗ Room not found: " + e.getMessage());
        }
    }
    
    private void updateRoom() {
        System.out.print("\nEnter Room ID to update: ");
        Long id = Long.parseLong(scanner.nextLine().trim());
        
        try {
            BedRoom room = bedRoomService.findRoomById(id);
            System.out.println("Current data: " + room);
            
            System.out.print("New Price (press Enter to skip): ");
            String priceStr = scanner.nextLine().trim();
            if (!priceStr.isEmpty()) {
                room.setPricePerNight(Double.parseDouble(priceStr));
            }
            
            bedRoomService.updateRoom(room);
            System.out.println("✓ Room updated successfully!");
            
        } catch (Exception e) {
            System.out.println("✗ Failed to update room: " + e.getMessage());
        }
    }
    
    private void deleteRoom() {
        System.out.print("\nEnter Room ID to delete: ");
        Long id = Long.parseLong(scanner.nextLine().trim());
        
        try {
            BedRoom room = bedRoomService.findRoomById(id);
            System.out.println("Room to delete: " + room.getRoomNumber());
            System.out.print("Confirm deletion? (yes/no): ");
            
            if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
                bedRoomService.deleteRoom(id);
                System.out.println("✓ Room deleted successfully!");
            } else {
                System.out.println("Deletion cancelled.");
            }
            
        } catch (Exception e) {
            System.out.println("✗ Failed to delete room: " + e.getMessage());
        }
    }
    
    private void updateCleaningStatus() {
        System.out.print("\nEnter Room ID: ");
        Long id = Long.parseLong(scanner.nextLine().trim());
        
        System.out.print("Mark as (1) Clean or (2) Dirty: ");
        int choice = Integer.parseInt(scanner.nextLine().trim());
        
        try {
            if (choice == 1) {
                bedRoomService.markRoomAsClean(id);
                System.out.println("✓ Room marked as clean!");
            } else if (choice == 2) {
                bedRoomService.markRoomAsDirty(id);
                System.out.println("✓ Room marked as dirty!");
            }
        } catch (Exception e) {
            System.out.println("✗ Failed to update status: " + e.getMessage());
        }
    }
}

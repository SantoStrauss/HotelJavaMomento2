package application.view;

import application.domain.Guest;
import application.domain.BedRoom;
import application.ports.IGuestService;
import application.ports.IBedRoomService;
import application.util.Validator;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * View layer for Guest management
 * Handles console interaction for guest operations
 */
public class GuestView {
    
    private final IGuestService guestService;
    private final IBedRoomService bedRoomService;
    private final Scanner scanner;
    
    public GuestView(IGuestService guestService, IBedRoomService bedRoomService, Scanner scanner) {
        this.guestService = guestService;
        this.bedRoomService = bedRoomService;
        this.scanner = scanner;
    }
    
    /**
     * Displays guest menu
     */
    public void showMenu() {
        while (true) {
            System.out.println("\n=== GUEST MANAGEMENT ===");
            System.out.println("1. Create Guest");
            System.out.println("2. List All Guests");
            System.out.println("3. Search Guest");
            System.out.println("4. Update Guest");
            System.out.println("5. Delete Guest");
            System.out.println("6. Check-In Guest");
            System.out.println("7. Check-Out Guest");
            System.out.println("8. View Checked-In Guests");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose an option: ");
            
            try {
                int option = Integer.parseInt(scanner.nextLine().trim());
                
                switch (option) {
                    case 1: createGuest(); break;
                    case 2: listAllGuests(); break;
                    case 3: searchGuest(); break;
                    case 4: updateGuest(); break;
                    case 5: deleteGuest(); break;
                    case 6: checkInGuest(); break;
                    case 7: checkOutGuest(); break;
                    case 8: viewCheckedInGuests(); break;
                    case 0: return;
                    default: System.out.println("Invalid option!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
    
    private void createGuest() {
        System.out.println("\n--- Create New Guest ---");
        
        try {
            System.out.print("First Name: ");
            String firstName = scanner.nextLine().trim();
            
            System.out.print("Last Name: ");
            String lastName = scanner.nextLine().trim();
            
            System.out.print("Document ID (Passport/ID): ");
            String documentId = scanner.nextLine().trim();
            
            System.out.print("Email: ");
            String email = scanner.nextLine().trim();
            
            System.out.print("Phone Number: ");
            String phone = scanner.nextLine().trim();
            
            System.out.print("Birth Date (yyyy-MM-dd): ");
            LocalDate birthDate = Validator.parseDate(scanner.nextLine().trim());
            
            System.out.print("Nationality: ");
            String nationality = scanner.nextLine().trim();
            
            Guest guest = new Guest(null, firstName, lastName, documentId, 
                                   email, phone, birthDate, nationality);
            
            Guest created = guestService.createGuest(guest);
            System.out.println("✓ Guest created successfully! ID: " + created.getId());
            
        } catch (Exception e) {
            System.out.println("✗ Failed to create guest: " + e.getMessage());
        }
    }
    
    private void listAllGuests() {
        System.out.println("\n--- All Guests ---");
        List<Guest> guests = guestService.findAllGuests();
        
        if (guests.isEmpty()) {
            System.out.println("No guests found.");
            return;
        }
        
        System.out.printf("%-5s %-20s %-15s %-25s %-15s %-12s%n",
                         "ID", "Name", "Document", "Email", "Phone", "Status");
        System.out.println("-".repeat(100));
        
        for (Guest guest : guests) {
            System.out.printf("%-5d %-20s %-15s %-25s %-15s %-12s%n",
                             guest.getId(),
                             guest.getFullName(),
                             guest.getDocumentId(),
                             guest.getEmail(),
                             guest.getPhoneNumber(),
                             guest.isCheckedIn() ? "Checked-In" : "Not Checked-In");
        }
    }
    
    private void searchGuest() {
        System.out.print("\nEnter guest name to search: ");
        String name = scanner.nextLine().trim();
        
        List<Guest> guests = guestService.searchGuestsByName(name);
        
        if (guests.isEmpty()) {
            System.out.println("No guests found matching: " + name);
            return;
        }
        
        System.out.println("\n--- Search Results ---");
        for (Guest guest : guests) {
            System.out.println(guest);
        }
    }
    
    private void updateGuest() {
        System.out.print("\nEnter Guest ID to update: ");
        Long id = Long.parseLong(scanner.nextLine().trim());
        
        try {
            Guest guest = guestService.findGuestById(id);
            System.out.println("Current data: " + guest);
            
            System.out.print("New Email (press Enter to skip): ");
            String email = scanner.nextLine().trim();
            if (!email.isEmpty()) {
                guest.setEmail(email);
            }
            
            System.out.print("New Phone (press Enter to skip): ");
            String phone = scanner.nextLine().trim();
            if (!phone.isEmpty()) {
                guest.setPhoneNumber(phone);
            }
            
            guestService.updateGuest(guest);
            System.out.println("✓ Guest updated successfully!");
            
        } catch (Exception e) {
            System.out.println("✗ Failed to update guest: " + e.getMessage());
        }
    }
    
    private void deleteGuest() {
        System.out.print("\nEnter Guest ID to delete: ");
        Long id = Long.parseLong(scanner.nextLine().trim());
        
        try {
            Guest guest = guestService.findGuestById(id);
            System.out.println("Guest to delete: " + guest.getFullName());
            System.out.print("Confirm deletion? (yes/no): ");
            
            if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
                guestService.deleteGuest(id);
                System.out.println("✓ Guest deleted successfully!");
            } else {
                System.out.println("Deletion cancelled.");
            }
            
        } catch (Exception e) {
            System.out.println("✗ Failed to delete guest: " + e.getMessage());
        }
    }
    
    private void checkInGuest() {
        System.out.println("\n--- Check-In Guest ---");
        
        try {
            System.out.print("Enter Guest ID: ");
            Long guestId = Long.parseLong(scanner.nextLine().trim());
            
            // Show available rooms
            List<BedRoom> availableRooms = bedRoomService.findAvailableRooms();
            if (availableRooms.isEmpty()) {
                System.out.println("No rooms available!");
                return;
            }
            
            System.out.println("\nAvailable Rooms:");
            for (BedRoom room : availableRooms) {
                System.out.printf("ID: %d | Room: %s | Type: %s | Price: $%.2f%n",
                                 room.getId(), room.getRoomNumber(), 
                                 room.getType(), room.getPricePerNight());
            }
            
            System.out.print("\nEnter Room ID: ");
            Long roomId = Long.parseLong(scanner.nextLine().trim());
            
            System.out.print("Check-in Date (yyyy-MM-dd, or Enter for today): ");
            String dateStr = scanner.nextLine().trim();
            LocalDate checkInDate = dateStr.isEmpty() ? LocalDate.now() : Validator.parseDate(dateStr);
            
            guestService.checkInGuest(guestId, roomId, checkInDate);
            System.out.println("✓ Guest checked in successfully!");
            
        } catch (Exception e) {
            System.out.println("✗ Check-in failed: " + e.getMessage());
        }
    }
    
    private void checkOutGuest() {
        System.out.println("\n--- Check-Out Guest ---");
        
        try {
            System.out.print("Enter Guest ID: ");
            Long guestId = Long.parseLong(scanner.nextLine().trim());
            
            System.out.print("Check-out Date (yyyy-MM-dd, or Enter for today): ");
            String dateStr = scanner.nextLine().trim();
            LocalDate checkOutDate = dateStr.isEmpty() ? LocalDate.now() : Validator.parseDate(dateStr);
            
            guestService.checkOutGuest(guestId, checkOutDate);
            System.out.println("✓ Guest checked out successfully!");
            
        } catch (Exception e) {
            System.out.println("✗ Check-out failed: " + e.getMessage());
        }
    }
    
    private void viewCheckedInGuests() {
        System.out.println("\n--- Currently Checked-In Guests ---");
        List<Guest> checkedInGuests = guestService.findCheckedInGuests();
        
        if (checkedInGuests.isEmpty()) {
            System.out.println("No guests currently checked in.");
            return;
        }
        
        for (Guest guest : checkedInGuests) {
            System.out.printf("Guest: %s | Room ID: %d | Check-in: %s%n",
                             guest.getFullName(),
                             guest.getAssignedRoomId(),
                             guest.getCheckInDate());
        }
    }
}

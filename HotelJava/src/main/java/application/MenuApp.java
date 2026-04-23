package application;

import application.ports.*;
import application.service.*;
import application.view.*;
import java.util.Scanner;

/**
 * Main application entry point
 * Provides the main menu and coordinates all modules
 */
public class MenuApp {
    
    private final IGuestService guestService;
    private final IEmployeeService employeeService;
    private final IBedRoomService bedRoomService;
    
    private final GuestView guestView;
    private final EmployeeView employeeView;
    private final BedRoomView bedRoomView;
    
    private final Scanner scanner;
    
    public MenuApp() {
        // Initialize services
        this.guestService = new GuestServiceImpl();
        this.employeeService = new EmployeeServiceImpl();
        this.bedRoomService = new BedRoomServiceImpl();
        
        // Initialize scanner
        this.scanner = new Scanner(System.in);
        
        // Initialize views
        this.guestView = new GuestView(guestService, bedRoomService, scanner);
        this.employeeView = new EmployeeView(employeeService, scanner);
        this.bedRoomView = new BedRoomView(bedRoomService, scanner);
    }
    
    /**
     * Starts the application
     */
    public void start() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   HOTEL MANAGEMENT SYSTEM v1.0        ║");
        System.out.println("║   Welcome!                             ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        showMainMenu();
    }
    
    /**
     * Displays the main menu
     */
    private void showMainMenu() {
        while (true) {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║         MAIN MENU                      ║");
            System.out.println("╠════════════════════════════════════════╣");
            System.out.println("║ 1. Guest Management                    ║");
            System.out.println("║ 2. Employee Management                 ║");
            System.out.println("║ 3. Room Management                     ║");
            System.out.println("║ 4. Reports & Statistics                ║");
            System.out.println("║ 0. Exit                                ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.print("Choose an option: ");
            
            try {
                int option = Integer.parseInt(scanner.nextLine().trim());
                
                switch (option) {
                    case 1:
                        guestView.showMenu();
                        break;
                    case 2:
                        employeeView.showMenu();
                        break;
                    case 3:
                        bedRoomView.showMenu();
                        break;
                    case 4:
                        showReports();
                        break;
                    case 0:
                        System.out.println("\n╔════════════════════════════════════════╗");
                        System.out.println("║  Thank you for using our system!       ║");
                        System.out.println("║  Goodbye!                              ║");
                        System.out.println("╚════════════════════════════════════════╝");
                        scanner.close();
                        System.exit(0);
                        return;
                    default:
                        System.out.println("⚠ Invalid option! Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("⚠ Please enter a valid number!");
            } catch (Exception e) {
                System.out.println("⚠ Error: " + e.getMessage());
            }
        }
    }
    
    /**
     * Displays system reports and statistics
     */
    private void showReports() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║      REPORTS & STATISTICS              ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        // Guest statistics
        long totalGuests = guestService.findAllGuests().size();
        long checkedInGuests = guestService.findCheckedInGuests().size();
        
        System.out.println("\n--- Guest Statistics ---");
        System.out.println("Total Guests: " + totalGuests);
        System.out.println("Currently Checked-In: " + checkedInGuests);
        System.out.println("Not Checked-In: " + (totalGuests - checkedInGuests));
        
        // Employee statistics
        long totalEmployees = employeeService.findAllEmployees().size();
        long activeEmployees = employeeService.findActiveEmployees().size();
        
        System.out.println("\n--- Employee Statistics ---");
        System.out.println("Total Employees: " + totalEmployees);
        System.out.println("Active Employees: " + activeEmployees);
        System.out.println("Inactive Employees: " + (totalEmployees - activeEmployees));
        
        // Room statistics
        long totalRooms = bedRoomService.findAllRooms().size();
        long availableRooms = bedRoomService.findAvailableRooms().size();
        
        System.out.println("\n--- Room Statistics ---");
        System.out.println("Total Rooms: " + totalRooms);
        System.out.println("Available Rooms: " + availableRooms);
        System.out.println("Occupied Rooms: " + (totalRooms - availableRooms));
        
        if (totalRooms > 0) {
            double occupancyRate = ((totalRooms - availableRooms) * 100.0) / totalRooms;
            System.out.printf("Occupancy Rate: %.1f%%%n", occupancyRate);
        }
        
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    /**
     * Main method - application entry point
     */
    public static void main(String[] args) {
        MenuApp app = new MenuApp();
        app.start();
    }
}

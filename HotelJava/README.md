# Hotel Management System

## Complete Java Implementation - Academic Project

### Overview
This is a fully functional Hotel Management System built with Java, following clean architecture principles and best practices for academic projects.

### Features
- **Guest Management**: Create, update, delete guests, check-in/check-out functionality
- **Employee Management**: Manage hotel staff with different roles
- **Room Management**: Control room availability, pricing, and status
- **Reports**: View system statistics and occupancy rates

### Architecture
The project follows a **layered architecture** with clear separation of concerns:

```
Domain Layer      → Entities (Guest, Employee, BedRoom)
Repository Layer  → Data persistence (Singleton pattern with ArrayList)
Service Layer     → Business logic and validation
Ports Layer       → Interfaces (Dependency Inversion)
View Layer        → Console-based UI
Utility Layer     → Validation and factory classes
```

### Technologies
- Java 8+
- No external dependencies required
- In-memory storage using ArrayList

### How to Compile and Run

```bash
# Navigate to src/main/java
cd src/main/java

# Compile all files
javac application/**/*.java application/*.java

# Run the application
java application.MenuApp
```

### Project Structure

```
src/main/java/application/
├── domain/
│   ├── Guest.java
│   ├── Employee.java
│   ├── BedRoom.java
│   ├── BedRoomType.java
│   └── EmployeeRole.java
├── repository/
│   ├── GuestRepository.java
│   ├── EmployeeRepository.java
│   └── BedRoomRepository.java
├── service/
│   ├── GuestServiceImpl.java
│   ├── EmployeeServiceImpl.java
│   └── BedRoomServiceImpl.java
├── ports/
│   ├── IGuestService.java
│   ├── IEmployeeService.java
│   └── IBedRoomService.java
├── view/
│   ├── GuestView.java
│   ├── EmployeeView.java
│   └── BedRoomView.java
├── util/
│   ├── Validator.java
│   └── EntityFactory.java
└── MenuApp.java
```

### Design Patterns Used
1. **Singleton**: All repositories use singleton pattern
2. **Factory**: EntityFactory for object creation
3. **Dependency Inversion**: Services depend on interfaces (ports)
4. **Repository Pattern**: Data access abstraction

### SOLID Principles
- **S**ingle Responsibility: Each class has one clear purpose
- **O**pen/Closed: Extensible through interfaces
- **L**iskov Substitution: Interface implementations are interchangeable
- **I**nterface Segregation**: Small, focused interfaces
- **D**ependency Inversion: High-level modules depend on abstractions

### Business Rules Implemented
- Guests must be at least 18 years old
- Cannot delete a checked-in guest
- Cannot assign an occupied room
- Room becomes dirty after checkout
- Cannot delete occupied rooms
- Duplicate document IDs and emails are prevented

### Testing the System

Try these operations:

1. **Create some rooms**
   - Room Management → Create Room
   - Add rooms like "101", "102", "201" with different types

2. **Create a guest**
   - Guest Management → Create Guest
   - Fill in guest information

3. **Check-in a guest**
   - Guest Management → Check-In Guest
   - Select available room

4. **View reports**
   - Main Menu → Reports & Statistics

### Author
Academic Project - Clean Architecture Implementation

### License
Educational use only

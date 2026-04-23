# Hotel Management System - Complete Implementation Guide

## Table of Contents
1. [Project Structure](#project-structure)
2. [Domain Layer (Entities)](#domain-layer)
3. [Repository Layer](#repository-layer)
4. [Service Layer](#service-layer)
5. [Ports (Interfaces)](#ports-layer)
6. [View Layer](#view-layer)
7. [Utility Classes](#utility-classes)
8. [Main Application](#main-application)
9. [How to Run](#how-to-run)

---

## Project Structure

```
src/main/java/application/
├── domain/
│   ├── Guest.java
│   ├── Employee.java
│   ├── BedRoom.java
│   ├── BedRoomType.java (enum)
│   └── EmployeeRole.java (enum)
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

---

## Complete File Implementations

> **Note**: All files below are ready to copy and use. They follow clean code practices and include comments for clarity.


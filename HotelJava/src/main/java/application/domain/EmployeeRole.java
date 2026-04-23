package application.domain;

/**
 * Enum representing different employee roles in the hotel
 */
public enum EmployeeRole {
    RECEPTIONIST("Receptionist"),
    HOUSEKEEPER("Housekeeper"),
    MANAGER("Manager"),
    CONCIERGE("Concierge"),
    MAINTENANCE("Maintenance"),
    CHEF("Chef"),
    WAITER("Waiter"),
    SECURITY("Security");

    private final String displayName;

    EmployeeRole(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}

package application.domain;

/**
 * Enum representing different room types in the hotel
 */
public enum BedRoomType {
    SINGLE("Single", 1),
    DOUBLE("Double", 2),
    TWIN("Twin", 2),
    SUITE("Suite", 4),
    DELUXE("Deluxe", 3),
    PRESIDENTIAL("Presidential Suite", 6);

    private final String displayName;
    private final int standardCapacity;

    BedRoomType(String displayName, int standardCapacity) {
        this.displayName = displayName;
        this.standardCapacity = standardCapacity;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getStandardCapacity() {
        return standardCapacity;
    }

    @Override
    public String toString() {
        return displayName;
    }
}

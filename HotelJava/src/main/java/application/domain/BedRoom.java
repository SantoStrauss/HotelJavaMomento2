package application.domain;

/**
 * BedRoom entity representing a hotel room
 */
public class BedRoom {
    private Long id;
    private String roomNumber;
    private BedRoomType type;
    private Double pricePerNight;
    private Integer floor;
    private Integer capacity;
    private boolean isOccupied;
    private boolean isClean;
    private String description;

    // Constructors
    public BedRoom() {
        this.isOccupied = false;
        this.isClean = true;
    }

    public BedRoom(Long id, String roomNumber, BedRoomType type, 
                   Double pricePerNight, Integer floor, Integer capacity) {
        this.id = id;
        setRoomNumber(roomNumber);
        setType(type);
        setPricePerNight(pricePerNight);
        setFloor(floor);
        setCapacity(capacity);
        this.isOccupied = false;
        this.isClean = true;
    }

    // Getters and Setters with validation
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        if (roomNumber == null || roomNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Room number cannot be null or empty");
        }
        this.roomNumber = roomNumber.trim();
    }

    public BedRoomType getType() {
        return type;
    }

    public void setType(BedRoomType type) {
        if (type == null) {
            throw new IllegalArgumentException("Room type cannot be null");
        }
        this.type = type;
    }

    public Double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(Double pricePerNight) {
        if (pricePerNight == null || pricePerNight <= 0) {
            throw new IllegalArgumentException("Price per night must be positive");
        }
        this.pricePerNight = pricePerNight;
    }

    public Integer getFloor() {
        return floor;
    }

    public void setFloor(Integer floor) {
        if (floor == null || floor < 0) {
            throw new IllegalArgumentException("Floor must be a non-negative number");
        }
        this.floor = floor;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        if (capacity == null || capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    public boolean isClean() {
        return isClean;
    }

    public void setClean(boolean clean) {
        isClean = clean;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Checks if room is available for booking
     */
    public boolean isAvailable() {
        return !isOccupied && isClean;
    }

    @Override
    public String toString() {
        return "BedRoom{" +
                "id=" + id +
                ", roomNumber='" + roomNumber + '\'' +
                ", type=" + type +
                ", pricePerNight=" + pricePerNight +
                ", floor=" + floor +
                ", capacity=" + capacity +
                ", isOccupied=" + isOccupied +
                ", isClean=" + isClean +
                ", available=" + isAvailable() +
                '}';
    }
}

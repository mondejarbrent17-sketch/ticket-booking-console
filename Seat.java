public abstract class Seat implements Bookable {
    // Encapsulation: private fields
    private String seatNumber;
    private String seatType;
    private String status; // "Open" or "Booked"
    private String eventName;
    private String eventDate;

    // Constructor
    public Seat(String seatNumber, String seatType, String eventName, String eventDate) {
        this.seatNumber = seatNumber;
        this.seatType = seatType;
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.status = "Open";
    }

    // Abstract method - each subclass prices itself
    public abstract double getPrice();

    // Encapsulation: controlled access via getters
    public String getSeatNumber() { return seatNumber; }
    public String getSeatType()   { return seatType; }
    public String getStatus()     { return status; }
    public String getEventName()  { return eventName; }
    public String getEventDate()  { return eventDate; }

    // Controlled update through methods
    protected void setStatus(String status) { this.status = status; }

    @Override
    public boolean isAvailable() {
        return status.equals("Open");
    }

    @Override
    public boolean book() {
        if (isAvailable()) {
            status = "Booked";
            return true;
        }
        return false;
    }

    @Override
    public boolean cancel() {
        if (!isAvailable()) {
            status = "Open";
            return true;
        }
        return false;
    }

    // Polymorphic display method
    public void displayInfo() {
        System.out.printf("%-5s %-10s %-10s PHP %,.2f%n",
                seatNumber, seatType, status, getPrice());
    }
}
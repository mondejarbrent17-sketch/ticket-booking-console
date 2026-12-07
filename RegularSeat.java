public class RegularSeat extends Seat {
    private static final double BASE_PRICE = 350.00;

    public RegularSeat(String seatNumber, String eventName, String eventDate) {
        super(seatNumber, "Regular", eventName, eventDate);
    }

    @Override
    public double getPrice() {
        return BASE_PRICE;
    }
}
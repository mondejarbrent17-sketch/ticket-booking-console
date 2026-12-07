public class VipSeat extends Seat {
    private static final double BASE_PRICE = 750.00;
    private static final double VIP_ADDON = 150.00; // free popcorn + priority

    public VipSeat(String seatNumber, String eventName, String eventDate) {
        super(seatNumber, "VIP", eventName, eventDate);
    }

    @Override
    public double getPrice() {
        return BASE_PRICE + VIP_ADDON;
    }
}
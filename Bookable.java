public interface Bookable {
    boolean book();
    boolean cancel();
    boolean isAvailable();
}
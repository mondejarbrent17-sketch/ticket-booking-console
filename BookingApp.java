import java.util.Scanner;

public class BookingApp {

   
    private static Seat[] seats = new Seat[10];
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadSampleData();
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Choose: ");

            switch (choice) {
                case 1:
                    viewSeats();
                    break;
                case 2:
                    bookSeats();
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you! Goodbye.");
                    break;
                default:
                    System.out.println("Invalid menu number. Try again.");
            }
        }
        scanner.close();
    }

   
    private static void loadSampleData() {
        String event = "UAAP Finals Game 3";
        String date = "2026-12-15 6:00 PM";

        seats[0] = new RegularSeat("A1", event, date);
        seats[1] = new RegularSeat("A2", event, date);
        seats[2] = new RegularSeat("A3", event, date);
        seats[3] = new RegularSeat("A4", event, date);
        seats[4] = new RegularSeat("A5", event, date);
        seats[5] = new VipSeat("V1", event, date);
        seats[6] = new VipSeat("V2", event, date);
        seats[7] = new VipSeat("V3", event, date);
        seats[8] = new VipSeat("V4", event, date);
        seats[9] = new VipSeat("V5", event, date);
    }

    private static void printMenu() {
        System.out.println("\n===== TICKET BOOKING SYSTEM =====");
        System.out.println("[1] View seats");
        System.out.println("[2] Book seats");
        System.out.println("[0] Exit");
    }

    private static void viewSeats() {
        System.out.println("\n--- Available Seats ---");
        System.out.printf("%-5s %-10s %-10s %s%n", "No.", "Type", "Status", "Price");
        System.out.println("--------------------------------------------");

        
        for (Seat seat : seats) {
            seat.displayInfo();
        }
    }

           private static void bookSeats() {
        viewSeats();
        boolean keepBooking = true;

        while (keepBooking) {
            System.out.print("\nEnter seat number to book (0 to cancel): ");
            String seatInput = scanner.nextLine().trim().toUpperCase();

            if (seatInput.equals("0")) {
                System.out.println("Booking cancelled.");
                return; 
            }

            int index = findSeatIndex(seatInput);
            
            if (index == -1) {
                System.out.println("Seat '" + seatInput + "' does not exist. Please try again.");
                continue;
            }

            Seat chosen = seats[index];
            Bookable bookable = chosen;

            if (!bookable.isAvailable()) {
                System.out.println("Seat " + seatInput + " is already booked. Please try again.");
                continue;
            }

            // KINI ANG CONFIRMATION
                        // KINI ANG CONFIRMATION
            String confirm = "";
            while (true) {
                System.out.print("Are you sure you want to book seat " + seatInput + "? (Y/N): ");
                confirm = scanner.nextLine().trim().toUpperCase();
                if (confirm.equals("Y") || confirm.equals("N")) {
                    break;
                } else {
                    System.out.println("Please enter Y for yes and N for no.");
                }
            }

                        if (confirm.equals("Y")) {
                if (bookable.book()) {
                    double total = chosen.getPrice();
                    printSummary(chosen, total);
                    
                    // KINI ANG PANGUTANA KUNG GUSTO PA MAG-ADD
                    String another = "";
                    while (true) {
                        System.out.print("Do you want to book another seat? (Y/N): ");
                        another = scanner.nextLine().trim().toUpperCase();
                        if (another.equals("Y") || another.equals("N")) {
                            break; // Kagawas sa loop kung sakto ang gi-type
                        } else {
                            System.out.println("Please enter Y for yes and N for no.");
                        }
                    }
                    
                    if (!another.equals("Y")) {
                        keepBooking = false; // Dili na mo-loop, balik sa main menu
                    } else {
                        viewSeats(); // Ipakita balik ang listahan kung gusto mag-book usab
                    }
                }
            } else {
                System.out.println("Booking for seat " + seatInput + " was cancelled. Please choose another seat.");
                continue; // Balik sa simula ng loop (pangayo balik ug seat)
            }
        }
    }
    private static int findSeatIndex(String seatNumber) {
        for (int i = 0; i < seats.length; i++) {
            if (seats[i].getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return i;
            }
        }
        return -1;
    }

    private static void printSummary(Seat seat, double total) {
        System.out.println("\n===== BOOKING SUMMARY =====");
        System.out.println("Event    : " + seat.getEventName());
        System.out.println("Date     : " + seat.getEventDate());
        System.out.println("Seat No. : " + seat.getSeatNumber());
        System.out.println("Type     : " + seat.getSeatType());
        System.out.printf("Price    : PHP %,.2f%n", seat.getPrice());
        System.out.printf("TOTAL    : PHP %,.2f%n", total);
        System.out.println("Status   : " + seat.getStatus());
        System.out.println("===========================");
    }

   
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
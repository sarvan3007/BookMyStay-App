import java.util.*;

// Custom Exception
class BookingException extends Exception {
    public BookingException(String message) {
        super(message);
    }
}

// Booking Model
class Booking {
    String bookingId;
    String roomType;
    int roomsBooked;
    boolean isCancelled;

    public Booking(String bookingId, String roomType, int roomsBooked) {
        this.bookingId = bookingId;
        this.roomType = roomType;
        this.roomsBooked = roomsBooked;
        this.isCancelled = false;
    }
}

// Renamed class to avoid duplicate error
class BookingSystemUC10 {

    private Map<String, Integer> inventory = new HashMap<>();
    private Map<String, Booking> bookings = new HashMap<>();
    private Stack<String> rollbackStack = new Stack<>();

    public BookingSystemUC10() {
        inventory.put("Single", 5);
        inventory.put("Double", 3);
        inventory.put("Suite", 2);
    }

    public void displayInventory() {
        System.out.println("\nCurrent Inventory:");
        for (String type : inventory.keySet()) {
            System.out.println(type + ": " + inventory.get(type));
        }
    }

    public void createBooking(String bookingId, String roomType, int count) throws BookingException {

        if (!inventory.containsKey(roomType)) {
            throw new BookingException("Invalid room type.");
        }

        if (count <= 0) {
            throw new BookingException("Room count must be greater than zero.");
        }

        int available = inventory.get(roomType);
        if (count > available) {
            throw new BookingException("Not enough rooms available.");
        }

        // Update inventory
        inventory.put(roomType, available - count);

        // Save booking
        bookings.put(bookingId, new Booking(bookingId, roomType, count));

        // Push to stack
        rollbackStack.push(bookingId);

        System.out.println("Booking confirmed. ID: " + bookingId);
    }

    public void cancelBooking(String bookingId) throws BookingException {

        if (!bookings.containsKey(bookingId)) {
            throw new BookingException("Booking does not exist.");
        }

        Booking booking = bookings.get(bookingId);

        if (booking.isCancelled) {
            throw new BookingException("Booking already cancelled.");
        }

        // LIFO rule
        if (!rollbackStack.peek().equals(bookingId)) {
            throw new BookingException("Cancellation must follow LIFO order.");
        }

        // Remove from stack
        rollbackStack.pop();

        // Restore inventory
        int current = inventory.get(booking.roomType);
        inventory.put(booking.roomType, current + booking.roomsBooked);

        // Mark cancelled
        booking.isCancelled = true;

        System.out.println("Booking cancelled successfully. ID: " + bookingId);
    }
}

// Main Class
public class UC10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookingSystemUC10 system = new BookingSystemUC10();

        system.displayInventory();

        try {
            // Booking
            System.out.print("\nEnter Booking ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Room Type (Single/Double/Suite): ");
            String type = sc.nextLine();

            System.out.print("Enter number of rooms: ");
            int count = sc.nextInt();

            system.createBooking(id, type, count);

            system.displayInventory();

            sc.nextLine(); // clear buffer

            // Cancellation
            System.out.print("\nEnter Booking ID to cancel: ");
            String cancelId = sc.nextLine();

            system.cancelBooking(cancelId);

        } catch (BookingException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: Invalid input.");
        }

        system.displayInventory();
        sc.close();
    }
}


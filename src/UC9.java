import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Custom Exception
class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}

// Validator Class
class InvalidBookingValidator {

    public static void validate(String roomType, int roomsRequested, Map<String, Integer> inventory)
            throws InvalidBookingException {

        // Validate room type
        if (!inventory.containsKey(roomType)) {
            throw new InvalidBookingException("Error: Invalid room type selected.");
        }

        // Validate number of rooms
        if (roomsRequested <= 0) {
            throw new InvalidBookingException("Error: Number of rooms must be greater than zero.");
        }

        // Validate availability
        int available = inventory.get(roomType);
        if (roomsRequested > available) {
            throw new InvalidBookingException("Error: Not enough rooms available. Only " + available + " left.");
        }
    }
}

// Booking System
class BookingSystem {
    private Map<String, Integer> inventory = new HashMap<>();

    public BookingSystem() {
        inventory.put("Single", 5);
        inventory.put("Double", 3);
        inventory.put("Suite", 2);
    }

    public void displayInventory() {
        System.out.println("\nAvailable Rooms:");
        for (String type : inventory.keySet()) {
            System.out.println(type + ": " + inventory.get(type));
        }
    }

    public void bookRoom(String roomType, int count) throws InvalidBookingException {

        // Fail-fast validation
        InvalidBookingValidator.validate(roomType, count, inventory);

        // Update inventory safely
        int available = inventory.get(roomType);
        inventory.put(roomType, available - count);

        System.out.println("Booking successful for " + count + " " + roomType + " room(s).");
    }
}

// Main Class
public class UC9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookingSystem system = new BookingSystem();

        system.displayInventory();

        try {
            System.out.print("\nEnter room type (Single/Double/Suite): ");
            String roomType = sc.nextLine();

            System.out.print("Enter number of rooms: ");
            int count = sc.nextInt();

            system.bookRoom(roomType, count);

        } catch (InvalidBookingException e) {
            // Graceful failure handling
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: Invalid input format.");
        }

        // System remains stable
        system.displayInventory();
        sc.close();
    }
}

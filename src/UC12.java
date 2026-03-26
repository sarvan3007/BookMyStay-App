import java.io.*;
import java.util.*;

// Renamed Booking class
class BookingUC12 implements Serializable {
    String bookingId;
    String roomType;
    int roomsBooked;

    public BookingUC12(String bookingId, String roomType, int roomsBooked) {
        this.bookingId = bookingId;
        this.roomType = roomType;
        this.roomsBooked = roomsBooked;
    }

    public String toString() {
        return bookingId + " - " + roomType + " (" + roomsBooked + ")";
    }
}

// Wrapper class
class SystemState implements Serializable {
    Map<String, Integer> inventory;
    Map<String, BookingUC12> bookings;

    public SystemState(Map<String, Integer> inventory, Map<String, BookingUC12> bookings) {
        this.inventory = inventory;
        this.bookings = bookings;
    }
}

// Persistence Service
class PersistenceService {

    private static final String FILE_NAME = "system_state.dat";

    public static void save(SystemState state) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(state);
            System.out.println("System state saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving system state.");
        }
    }

    public static SystemState load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            System.out.println("System state loaded successfully.");
            return (SystemState) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("No previous data found. Starting fresh.");
        } catch (Exception e) {
            System.out.println("Corrupted data. Starting with clean state.");
        }
        return null;
    }
}

// Booking System
class BookingSystemUC12 {

    Map<String, Integer> inventory = new HashMap<>();
    Map<String, BookingUC12> bookings = new HashMap<>();

    public BookingSystemUC12() {
        SystemState state = PersistenceService.load();

        if (state != null) {
            this.inventory = state.inventory;
            this.bookings = state.bookings;
        } else {
            inventory.put("Single", 5);
            inventory.put("Double", 3);
            inventory.put("Suite", 2);
        }
    }

    public void createBooking(String id, String type, int count) {
        if (!inventory.containsKey(type)) {
            System.out.println("Invalid room type.");
            return;
        }

        int available = inventory.get(type);
        if (count > available) {
            System.out.println("Not enough rooms available.");
            return;
        }

        inventory.put(type, available - count);
        bookings.put(id, new BookingUC12(id, type, count));

        System.out.println("Booking successful: " + id);
    }

    public void displayState() {
        System.out.println("\nInventory:");
        for (String type : inventory.keySet()) {
            System.out.println(type + ": " + inventory.get(type));
        }

        System.out.println("\nBookings:");
        for (BookingUC12 b : bookings.values()) {
            System.out.println(b);
        }
    }

    public void saveState() {
        SystemState state = new SystemState(inventory, bookings);
        PersistenceService.save(state);
    }
}

// Main Class
public class UC12 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookingSystemUC12 system = new BookingSystemUC12();

        system.displayState();

        System.out.print("\nEnter Booking ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Room Type (Single/Double/Suite): ");
        String type = sc.nextLine();

        System.out.print("Enter number of rooms: ");
        int count = sc.nextInt();

        system.createBooking(id, type, count);

        system.displayState();

        system.saveState();

        sc.close();
    }
}

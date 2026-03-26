import java.util.*;

// Enum for safety
enum RoomType {
    SINGLE, DOUBLE, SUITE
}

public class UC3 {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();

        System.out.println("INITIAL INVENTORY:\n");
        inventory.displayInventory();

        // 🔍 Search available rooms
        SearchService search = new SearchService(inventory);
        search.searchAvailableRooms();

        // Booking
        System.out.println("\nBooking a SINGLE Room...");
        if (inventory.bookRoom(RoomType.SINGLE)) {
            System.out.println("Booking successful!");
        } else {
            System.out.println("Booking failed!");
        }

        System.out.println("\nUpdated Inventory:\n");
        inventory.displayInventory();

        // Cancel
        System.out.println("\nCancelling a SINGLE Room...");
        inventory.cancelRoom(RoomType.SINGLE);

        System.out.println("\nFinal Inventory:\n");
        inventory.displayInventory();
    }
}

// Room Model (only data)
class Room {
    private RoomType type;
    private int beds;
    private int size;
    private double price;

    public Room(RoomType type, int beds, int size, double price) {
        this.type = type;
        this.beds = beds;
        this.size = size;
        this.price = price;
    }

    public RoomType getType() {
        return type;
    }

    public void display(int availability) {
        System.out.println(type + " Room:");
        System.out.println("Beds: " + beds);
        System.out.println("Size: " + size + " sqft");
        System.out.println("Price per night: " + price);
        System.out.println("Available: " + availability);
        System.out.println();
    }
}

// Inventory (single source of truth)
class RoomInventory {

    private Map<RoomType, Integer> availability;
    private Map<RoomType, Room> rooms;

    public RoomInventory() {
        availability = new HashMap<>();
        rooms = new HashMap<>();

        rooms.put(RoomType.SINGLE, new Room(RoomType.SINGLE, 1, 250, 1500.0));
        rooms.put(RoomType.DOUBLE, new Room(RoomType.DOUBLE, 2, 400, 2500.0));
        rooms.put(RoomType.SUITE, new Room(RoomType.SUITE, 3, 750, 5000.0));

        availability.put(RoomType.SINGLE, 5);
        availability.put(RoomType.DOUBLE, 3);
        availability.put(RoomType.SUITE, 2);
    }

    public int getAvailability(RoomType type) {
        return availability.getOrDefault(type, 0);
    }

    public boolean bookRoom(RoomType type) {
        int available = getAvailability(type);

        if (available > 0) {
            availability.put(type, available - 1);
            return true;
        }
        return false;
    }

    public void cancelRoom(RoomType type) {
        availability.put(type, getAvailability(type) + 1);
    }

    public void displayInventory() {
        for (RoomType type : RoomType.values()) {
            rooms.get(type).display(getAvailability(type));
        }
    }
}

// 🔍 Search Service (READ-ONLY)
class SearchService {

    private RoomInventory inventory;

    public SearchService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    public void searchAvailableRooms() {
        System.out.println("\nAVAILABLE ROOMS:\n");

        for (RoomType type : RoomType.values()) {
            int available = inventory.getAvailability(type);

            if (available > 0) {
                System.out.println(type + " rooms available: " + available);
            }
        }
    }
}


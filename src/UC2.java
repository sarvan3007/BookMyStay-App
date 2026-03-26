import java.util.HashMap;
import java.util.Map;

public class UC2 {

    // Enum for Room Types (avoids string errors)
    enum RoomType {
        SINGLE, DOUBLE, SUITE
    }

    /**
     * Abstract Room Class
     */
    static abstract class Room {
        private int beds;
        private double size;
        private double price;

        public Room(int beds, double size, double price) {
            this.beds = beds;
            this.size = size;
            this.price = price;
        }

        public int getBeds() {
            return beds;
        }

        public double getSize() {
            return size;
        }

        public double getPrice() {
            return price;
        }

        public abstract void displayDetails();
    }

    // Single Room
    static class SingleRoom extends Room {
        public SingleRoom() {
            super(1, 250, 1500.0);
        }

        public void displayDetails() {
            System.out.println("Single Room:");
            System.out.println("Beds: " + getBeds());
            System.out.println("Size: " + getSize() + " sqft");
            System.out.println("Price per night: " + getPrice());
        }
    }

    // Double Room
    static class DoubleRoom extends Room {
        public DoubleRoom() {
            super(2, 400, 2500.0);
        }

        public void displayDetails() {
            System.out.println("Double Room:");
            System.out.println("Beds: " + getBeds());
            System.out.println("Size: " + getSize() + " sqft");
            System.out.println("Price per night: " + getPrice());
        }
    }

    // Suite Room
    static class SuiteRoom extends Room {
        public SuiteRoom() {
            super(3, 750, 5000.0);
        }

        public void displayDetails() {
            System.out.println("Suite Room:");
            System.out.println("Beds: " + getBeds());
            System.out.println("Size: " + getSize() + " sqft");
            System.out.println("Price per night: " + getPrice());
        }
    }

    /**
     * Room Inventory Class
     */
    static class RoomInventory {

        private Map<RoomType, Integer> availability;
        private Map<RoomType, Room> rooms;

        public RoomInventory() {
            availability = new HashMap<>();
            rooms = new HashMap<>();

            // Initialize rooms
            rooms.put(RoomType.SINGLE, new SingleRoom());
            rooms.put(RoomType.DOUBLE, new DoubleRoom());
            rooms.put(RoomType.SUITE, new SuiteRoom());

            // Initialize availability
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
            System.out.println("Hotel Room Inventory Status:\n");

            for (RoomType type : RoomType.values()) {
                rooms.get(type).displayDetails();
                System.out.println("Available: " + getAvailability(type));
                System.out.println();
            }
        }
    }

    /**
     * Main Method
     */
    public static void main(String[] args) {

        System.out.println("Hotel Room Initialization\n");

        RoomInventory inventory = new RoomInventory();

        // Display all rooms
        inventory.displayInventory();

        // Demo booking
        System.out.println("Booking a SINGLE room...\n");
        inventory.bookRoom(RoomType.SINGLE);

        inventory.displayInventory();
    }
}

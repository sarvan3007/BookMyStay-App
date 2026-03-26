import java.util.*;

// Use existing RoomType enum from UC3/UC5

// Renamed Reservation to avoid duplicate
class ReservationUC6 {
    private String guestName;
    private RoomType roomType;

    public ReservationUC6(String guestName, RoomType roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() { return guestName; }
    public RoomType getRoomType() { return roomType; }
}

// Booking queue
class BookingRequestQueueUC6 {
    private Queue<ReservationUC6> queue = new LinkedList<>();

    public void addRequest(ReservationUC6 r) { queue.offer(r); }
    public ReservationUC6 getNextRequest() { return queue.poll(); }
    public boolean isEmpty() { return queue.isEmpty(); }
}

// Booking service
class BookingServiceUC6 {
    private RoomInventory inventory;
    private Set<String> allocatedRoomIds = new HashSet<>();
    private Map<RoomType, Set<String>> allocationMap = new HashMap<>();

    public BookingServiceUC6(RoomInventory inventory) {
        this.inventory = inventory;
        for (RoomType type : RoomType.values()) {
            allocationMap.put(type, new HashSet<>());
        }
    }

    public void processRequests(BookingRequestQueueUC6 queue) {
        while (!queue.isEmpty()) {
            ReservationUC6 r = queue.getNextRequest();
            RoomType type = r.getRoomType();

            System.out.println("Processing: " + r.getGuestName() + " (" + type + ")");

            if (inventory.getAvailability(type) > 0) {
                String roomId = generateRoomId(type);
                allocatedRoomIds.add(roomId);
                allocationMap.get(type).add(roomId);
                inventory.bookRoom(type);

                System.out.println("✅ Booking Confirmed: Room ID " + roomId + "\n");
            } else {
                System.out.println("❌ Booking Failed (No rooms available)\n");
            }
        }
    }

    private String generateRoomId(RoomType type) {
        String id;
        do { id = type.toString().charAt(0) + "-" + (100 + new Random().nextInt(900)); }
        while (allocatedRoomIds.contains(id));
        return id;
    }

    public void displayAllocations() {
        System.out.println("\nFinal Room Allocations:");
        for (RoomType type : RoomType.values()) {
            System.out.println(type + ": " + allocationMap.get(type));
        }
    }
}

// Main class
public class UC6 {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        BookingRequestQueueUC6 queue = new BookingRequestQueueUC6();

        queue.addRequest(new ReservationUC6("Alice", RoomType.SINGLE));
        queue.addRequest(new ReservationUC6("Bob", RoomType.DOUBLE));
        queue.addRequest(new ReservationUC6("Charlie", RoomType.SUITE));
        queue.addRequest(new ReservationUC6("David", RoomType.SINGLE));

        BookingServiceUC6 service = new BookingServiceUC6(inventory);
        service.processRequests(queue);

        service.displayAllocations();
        inventory.displayInventory();
    }
}

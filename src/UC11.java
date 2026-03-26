import java.util.*;

// Booking Request Model
class BookingRequest {
    String guestName;
    String roomType;
    int rooms;

    public BookingRequest(String guestName, String roomType, int rooms) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.rooms = rooms;
    }
}

// Shared Booking System (Thread-Safe)
class ConcurrentBookingSystem {

    private Map<String, Integer> inventory = new HashMap<>();

    public ConcurrentBookingSystem() {
        inventory.put("Single", 3);
        inventory.put("Double", 2);
        inventory.put("Suite", 1);
    }

    // Synchronized critical section
    public synchronized void processBooking(BookingRequest request) {

        System.out.println(Thread.currentThread().getName() +
                " processing booking for " + request.guestName);

        if (!inventory.containsKey(request.roomType)) {
            System.out.println("Invalid room type for " + request.guestName);
            return;
        }

        int available = inventory.get(request.roomType);

        if (request.rooms <= available) {
            // Simulate delay (to expose race condition if not synchronized)
            try { Thread.sleep(100); } catch (InterruptedException e) {}

            inventory.put(request.roomType, available - request.rooms);

            System.out.println("Booking SUCCESS for " + request.guestName +
                    " (" + request.rooms + " " + request.roomType + ")");
        } else {
            System.out.println("Booking FAILED for " + request.guestName +
                    " (Not enough " + request.roomType + ")");
        }
    }

    public void displayInventory() {
        System.out.println("\nFinal Inventory:");
        for (String type : inventory.keySet()) {
            System.out.println(type + ": " + inventory.get(type));
        }
    }
}

// Booking Processor (Thread)
class BookingProcessor extends Thread {

    private Queue<BookingRequest> queue;
    private ConcurrentBookingSystem system;

    public BookingProcessor(Queue<BookingRequest> queue, ConcurrentBookingSystem system, String name) {
        super(name);
        this.queue = queue;
        this.system = system;
    }

    public void run() {
        while (true) {
            BookingRequest request;

            // Synchronize queue access
            synchronized (queue) {
                if (queue.isEmpty()) {
                    break;
                }
                request = queue.poll();
            }

            // Process booking (thread-safe)
            system.processBooking(request);
        }
    }
}

// Main Class
public class UC11 {

    public static void main(String[] args) {

        // Shared queue
        Queue<BookingRequest> queue = new LinkedList<>();

        // Add booking requests
        queue.add(new BookingRequest("Guest1", "Single", 1));
        queue.add(new BookingRequest("Guest2", "Single", 2));
        queue.add(new BookingRequest("Guest3", "Double", 1));
        queue.add(new BookingRequest("Guest4", "Double", 2));
        queue.add(new BookingRequest("Guest5", "Suite", 1));
        queue.add(new BookingRequest("Guest6", "Suite", 1));

        ConcurrentBookingSystem system = new ConcurrentBookingSystem();

        // Create multiple threads
        Thread t1 = new BookingProcessor(queue, system, "Thread-1");
        Thread t2 = new BookingProcessor(queue, system, "Thread-2");
        Thread t3 = new BookingProcessor(queue, system, "Thread-3");

        // Start threads
        t1.start();
        t2.start();
        t3.start();

        // Wait for completion
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Final inventory
        system.displayInventory();
    }
}

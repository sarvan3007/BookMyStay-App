import java.util.*;

// ❌ REMOVE enum RoomType (already exists in UC3)

// Reservation (Booking Request)
class Reservation {
    private String guestName;
    private RoomType roomType;

    public Reservation(String guestName, RoomType roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public void display() {
        System.out.println("Guest: " + guestName + ", Requested Room: " + roomType);
    }
}

// Booking Request Queue (FIFO)
class BookingRequestQueue {

    private Queue<Reservation> queue;

    public BookingRequestQueue() {
        queue = new LinkedList<>();
    }

    public void addRequest(Reservation reservation) {
        queue.offer(reservation);
        System.out.println("Request added.");
    }

    public void displayQueue() {
        System.out.println("\nBooking Request Queue:\n");

        if (queue.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }

        for (Reservation r : queue) {
            r.display();
        }
    }

    public Reservation peekNextRequest() {
        return queue.peek();
    }
}

// Main Class
public class UC5 {

    public static void main(String[] args) {

        BookingRequestQueue queue = new BookingRequestQueue();

        System.out.println("Adding Booking Requests...\n");

        queue.addRequest(new Reservation("Alice", RoomType.SINGLE));
        queue.addRequest(new Reservation("Bob", RoomType.DOUBLE));
        queue.addRequest(new Reservation("Charlie", RoomType.SUITE));
        queue.addRequest(new Reservation("David", RoomType.SINGLE));

        queue.displayQueue();

        System.out.println("\nNext Request to Process:");

        Reservation next = queue.peekNextRequest();
        if (next != null) {
            next.display();
        }
    }
}





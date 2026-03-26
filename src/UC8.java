import java.util.*;

// Standalone Reservation for UC8
class ReservationUC8 {
    private String reservationId;
    private String guestName;
    private RoomType roomType; // use existing RoomType
    private double totalCost; // includes room + add-ons if needed

    public ReservationUC8(String reservationId, String guestName, RoomType roomType, double totalCost) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
        this.totalCost = totalCost;
    }

    public String getReservationId() { return reservationId; }
    public String getGuestName() { return guestName; }
    public RoomType getRoomType() { return roomType; }
    public double getTotalCost() { return totalCost; }

    public void display() {
        System.out.println("Reservation ID: " + reservationId +
                ", Guest: " + guestName +
                ", Room: " + roomType +
                ", Total Cost: $" + totalCost);
    }
}

// Booking History (tracks confirmed reservations)
class BookingHistory {
    private List<ReservationUC8> history = new ArrayList<>();

    public void addReservation(ReservationUC8 reservation) {
        history.add(reservation);
        System.out.println("Added reservation to history: " + reservation.getReservationId());
    }

    public List<ReservationUC8> getAllReservations() {
        return Collections.unmodifiableList(history); // read-only
    }
}

// Reporting service
class BookingReportService {
    private BookingHistory history;

    public BookingReportService(BookingHistory history) {
        this.history = history;
    }

    public void generateReport() {
        System.out.println("\n--- Booking History Report ---");
        if (history.getAllReservations().isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }
        for (ReservationUC8 r : history.getAllReservations()) {
            r.display();
        }

        double totalRevenue = history.getAllReservations()
                .stream()
                .mapToDouble(ReservationUC8::getTotalCost)
                .sum();
        System.out.println("Total Revenue from all bookings: $" + totalRevenue);
    }
}

// Demo main class
public class UC8 {

    public static void main(String[] args) {
        BookingHistory history = new BookingHistory();
        BookingReportService reportService = new BookingReportService(history);

        // Simulate confirmed reservations
        history.addReservation(new ReservationUC8("S-101", "Alice", RoomType.SINGLE, 1500.0));
        history.addReservation(new ReservationUC8("D-202", "Bob", RoomType.DOUBLE, 2500.0));
        history.addReservation(new ReservationUC8("S-102", "David", RoomType.SINGLE, 1500.0));

        // Generate booking report
        reportService.generateReport();
    }
}

import java.util.*;

// Simple Service class
class AddOnService {
    private String name;
    private double price;

    public AddOnService(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return name + " ($" + price + ")";
    }
}

// Manages mapping between reservation ID and services
class AddOnServiceManager {
    private Map<String, List<AddOnService>> reservationServices = new HashMap<>();

    // Attach service to a reservation
    public void addService(String reservationId, AddOnService service) {
        reservationServices
                .computeIfAbsent(reservationId, k -> new ArrayList<>())
                .add(service);
        System.out.println("Added service " + service.getName() + " to reservation " + reservationId);
    }

    // Get all services for a reservation
    public List<AddOnService> getServices(String reservationId) {
        return reservationServices.getOrDefault(reservationId, new ArrayList<>());
    }

    // Calculate total add-on cost
    public double getTotalCost(String reservationId) {
        return getServices(reservationId).stream()
                .mapToDouble(AddOnService::getPrice)
                .sum();
    }

    // Display all reservations and services
    public void displayAll() {
        System.out.println("\nAdd-On Service Summary:");
        for (String resId : reservationServices.keySet()) {
            System.out.println("Reservation " + resId + ": " + getServices(resId) +
                    ", Total Add-On Cost: $" + getTotalCost(resId));
        }
    }
}

// Demo main class
public class UC7 {

    public static void main(String[] args) {

        AddOnServiceManager manager = new AddOnServiceManager();

        // Predefined add-on services
        AddOnService breakfast = new AddOnService("Breakfast", 20.0);
        AddOnService spa = new AddOnService("Spa Access", 50.0);
        AddOnService airportPickup = new AddOnService("Airport Pickup", 30.0);

        // Simulate existing reservations (from UC6)
        String res1 = "S-101"; // Alice
        String res2 = "D-202"; // Bob
        String res3 = "S-102"; // David

        // Guests select add-on services
        manager.addService(res1, breakfast);
        manager.addService(res1, spa);

        manager.addService(res2, airportPickup);

        manager.addService(res3, breakfast);
        manager.addService(res3, airportPickup);

        // Display all add-on selections and total costs
        manager.displayAll();
    }
}


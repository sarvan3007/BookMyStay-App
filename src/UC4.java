public class UC4 {

    public static void main(String[] args) {

        // ✅ Use your EXISTING RoomInventory class
        RoomInventory inventory = new RoomInventory();

        SearchService search = new SearchService(inventory);

        // ✅ Only viewing (no changes to inventory)
        search.searchAvailableRooms();
    }
}
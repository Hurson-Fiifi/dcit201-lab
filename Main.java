
public class Main {

    public static void main(String[] args) {

        // Create EventManager
        EventManager manager = new EventManager();

        // Create events
        Event event1 = new Event(
            "E001", "Abena's Birthday Party", "Accra",
            50, 100
        );

        Event event2 = new Event(
            "E002", "Kofi's Graduation Party", "Kumasi",
            30, 50
        );

        Event event3 = new Event(
            "E003", "Ama's Wedding", "Cape Coast",
            100, 20
        );

        // Add events
        manager.addEvent(event1);
        manager.addEvent(event2);
        manager.addEvent(event3);

        // Display all events
        System.out.println("\nALL EVENTS");
        manager.displayEvents();

        // Book tickets
        System.out.println("\nBOOKING TICKETS");

        manager.bookEventTickets("E001", 20);
        manager.bookEventTickets("E002", 10);
        manager.bookEventTickets("E003", 20);

        // Try booking when tickets are finished
        System.out.println("\nTESTING EXTRA BOOKING");

        manager.bookEventTickets("E003", 5);

        // Cancel some tickets
        System.out.println("\nCANCELLING TICKETS");

        manager.cancelEventTickets("E001", 5);

        // Try cancelling more tickets than sold
        System.out.println("\nTESTING EXTRA CANCELLATION");

        manager.cancelEventTickets("E002", 20);

        // Display available events
        System.out.println("\nEVENTS WITH AVAILABLE TICKETS");

        manager.displayAvailableEvents();

        // Display total revenue
        System.out.println("\nTOTAL REVENUE");

        System.out.println(
            "GHc " + manager.calculateTotalRevenue()
        );
    }
}

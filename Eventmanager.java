
import java.util.ArrayList;

public class EventManager {

    // List to store events
    private ArrayList<Event> events;

    // Constructor
    public EventManager() {
        events = new ArrayList<>();
    }

    // Add an event
    public void addEvent(Event event) {

        if (findEvent(event.getEventId()) == null) {
            events.add(event);
            System.out.println("Event added successfully.");
        } else {
            System.out.println("Event ID already exists.");
        }
    }

    // Find an event
    public Event findEvent(String eventId) {

        for (Event event : events) {

            if (event.getEventId().equals(eventId)) {
                return event;
            }
        }

        return null;
    }

    // Book tickets
    public void bookEventTickets(String eventId, int quantity) {

        Event event = findEvent(eventId);

        if (event != null) {

            if (event.bookTickets(quantity)) {
                System.out.println("Booking successful!");
            } else {
                System.out.println("Booking failed. Not enough tickets.");
            }

        } else {
            System.out.println("Event not found.");
        }
    }

    // Cancel tickets
    public void cancelEventTickets(String eventId, int quantity) {

        Event event = findEvent(eventId);

        if (event != null) {

            if (event.cancelTickets(quantity)) {
                System.out.println("Tickets cancelled successfully.");
            } else {
                System.out.println("Cancellation failed.");
            }

        } else {
            System.out.println("Event not found.");
        }
    }

    // Display all events
    public void displayEvents() {

        for (Event event : events) {
            System.out.println(event);
            System.out.println("--------------------");
        }
    }

    // Display events with available tickets
    public void displayAvailableEvents() {

        for (Event event : events) {

            if (event.getAvailableTickets() > 0) {
                System.out.println(event);
                System.out.println("--------------------");
            }
        }
    }

    // Calculate total revenue
    public double calculateTotalRevenue() {

        double total = 0;

        for (Event event : events) {
            total = total + event.calculateRevenue();
        }

        return total;
    }
}

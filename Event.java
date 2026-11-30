
public class Event {

    // Private variables
    private String eventId;
    private String eventName;
    private String venue;
    private double ticketPrice;
    private int totalTickets;
    private int ticketsSold;

    // Constructor
    public Event(String eventId, String eventName, String venue,
                 double ticketPrice, int totalTickets) {

        this.eventId = eventId;
        this.eventName = eventName;
        this.venue = venue;
        this.ticketsSold = 0;

        setTicketPrice(ticketPrice);
        setTotalTickets(totalTickets);
    }

    // Getters
    public String getEventId() {
        return eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public String getVenue() {
        return venue;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public int getTicketsSold() {
        return ticketsSold;
    }

    // Setters
    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public void setTicketPrice(double ticketPrice) {
        if (ticketPrice > 0) {
            this.ticketPrice = ticketPrice;
        } else {
            System.out.println("Price must be greater than zero.");
        }
    }

    public void setTotalTickets(int totalTickets) {
        if (totalTickets > 0 && totalTickets >= ticketsSold) {
            this.totalTickets = totalTickets;
        } else {
            System.out.println("Invalid number of tickets.");
        }
    }

    // Book tickets
    public boolean bookTickets(int quantity) {

        if (quantity > 0 && quantity <= getAvailableTickets()) {
            ticketsSold = ticketsSold + quantity;
            return true;
        } else {
            return false;
        }
    }

    // Cancel tickets
    public boolean cancelTickets(int quantity) {

        if (quantity > 0 && quantity <= ticketsSold) {
            ticketsSold = ticketsSold - quantity;
            return true;
        } else {
            return false;
        }
    }

    // Check available tickets
    public int getAvailableTickets() {
        return totalTickets - ticketsSold;
    }

    // Calculate revenue
    public double calculateRevenue() {
        return ticketsSold * ticketPrice;
    }

    // Display event details
    public String toString() {

        return "Event ID: " + eventId +
               "\nEvent Name: " + eventName +
               "\nVenue: " + venue +
               "\nTicket Price: GHc " + ticketPrice +
               "\nTotal Tickets: " + totalTickets +
               "\nTickets Sold: " + ticketsSold +
               "\nAvailable Tickets: " + getAvailableTickets();
    }
}

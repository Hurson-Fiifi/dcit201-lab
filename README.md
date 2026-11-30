# Lab Assignment: Encapsulation in Java

## 1. Problem Statement

An event organizer needs a system to manage events and ticket bookings. Each event has a limited number of tickets. Customers should be able to book tickets, cancel bookings, and check the number of tickets remaining.

Design the system using encapsulation. The available ticket count must not be changed directly. All bookings and cancellations must be handled through controlled methods that prevent invalid operations.

## 2. System Requirements

### A. Event Class

Create an `Event` class with the following private fields:

- `eventId` (`String`): Unique identifier for the event.
- `eventName` (`String`): Name of the event.
- `venue` (`String`): Location of the event.
- `ticketPrice` (`double`): Price of one ticket.
- `totalTickets` (`int`): Total number of tickets made available.
- `ticketsSold` (`int`): Number of tickets already sold.

Implement the following:

- A constructor to initialize all fields. A new event should initially have zero tickets sold.
- Getters for all fields.
- Setters for `eventName`, `venue`, `ticketPrice`, and `totalTickets`.
- `ticketPrice` must be greater than zero.
- `totalTickets` must be greater than zero and cannot be set below the number of tickets already sold.
- Do not provide a setter for `ticketsSold`.
- `bookTickets(int quantity)` should increase the number of tickets sold only when the quantity is greater than zero and enough tickets remain.
- `cancelTickets(int quantity)` should decrease the number of tickets sold only when the quantity is greater than zero and does not exceed the number already sold.
- `getAvailableTickets()` should return the number of tickets remaining.
- `calculateRevenue()` should return `ticketsSold * ticketPrice`.
- Override `toString()` to display event information, tickets sold, and available tickets.

**GitHub Commit:** After completing the Event Class, commit and push your changes to GitHub.

### B. EventManager Class

Create an `EventManager` class with:

- A private list of `Event` objects.
- A constructor that initializes the list.
- `addEvent(Event event)` to add an event. Event IDs must be unique.
- `findEvent(String eventId)` to return an event using its ID.
- `bookEventTickets(String eventId, int quantity)` to book tickets for an event.
- `cancelEventTickets(String eventId, int quantity)` to cancel tickets for an event.
- `displayEvents()` to display all events.
- `displayAvailableEvents()` to display only events that still have tickets available.
- `calculateTotalRevenue()` to return the total ticket revenue from all events.

The manager must use the public methods of `Event` to perform bookings and cancellations.

**GitHub Commit:** After completing the EventManager Class, commit and push your changes to GitHub.

### C. Main Class and Testing

Create a main class that:

1. Creates an `EventManager`.
2. Adds at least three events with different ticket prices and capacities.
3. Displays all events.
4. Books tickets for different events.
5. Books tickets until one event has no tickets remaining.
6. Attempts to book more tickets than are available and handles the operation appropriately.
7. Cancels some tickets from an event.
8. Attempts to cancel more tickets than have been sold.
9. Displays events that still have tickets available.
10. Displays the total revenue from all events.

**GitHub Commit:** After completing Event Ticket Booking, commit and push your changes to GitHub.

---

**GitHub Commit:** After completing Main Class and Testing, commit and push your changes to GitHub.

---

## 3. Submission Requirements

Push your complete source code to your assigned GitHub repository before the submission deadline. Ensure all required files are committed and pushed successfully.

Once the deadline passes, access to the submission repository will be restricted, and you will no longer be able to push or submit changes. Late submissions will not be accepted.

## 4. Academic Integrity

### AI Usage Prohibition

Do not use AI tools to generate, write, or complete this lab. Violating this rule will attract heavy penalties that will directly affect your assignment mark.

### Plagiarism

Do not copy code from other students, online sources, or previously submitted assignments. Plagiarism will attract heavy penalties that will directly affect your assignment mark.

### Code Defence

You must understand and be able to explain every part of your submitted code. You may be required to demonstrate your application and answer questions about your implementation. Inability to adequately explain your code may trigger penalties on your assignment mark.

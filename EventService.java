
package service;

import model.Event;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.sql.SQLException;

import repository.EventRepository;
import exception.EventNotFoundException;

public class EventService {

    private EventRepository repository = new EventRepository();

    // HashMap for storing events using Event ID
    private Map<Integer, Event> eventCache = new HashMap<>();

    // Create Event
    public void createEvent(Event event) throws SQLException {

        if (event.getEventName() == null ||
            event.getEventName().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Event name cannot be empty!"
            );
        }

        if (event.getCapacity() <= 0) {
            throw new IllegalArgumentException(
                "Capacity must be greater than zero!"
            );
        }

        if (!event.getEndTime().isAfter(event.getStartTime())) {
            throw new IllegalArgumentException(
                "End time must be after start time!"
            );
        }

        if (repository.hasConflict(event)) {
            throw new IllegalArgumentException(
                "Event conflict! Another event is already scheduled at this venue and time."
            );
        }

        if (repository.addEvent(event)) {
            System.out.println("Event created successfully!");
            eventCache.clear();
        }
    }

    // Display All Events
    public void displayEvents() throws SQLException {

        List<Event> events = repository.getAllEvents();

        if (events.isEmpty()) {
            System.out.println("No events found!");
            return;
        }

        for (Event event : events) {
            System.out.println("-------------------------");
            System.out.println(event);
        }
    }

    // Search Event using HashMap
    public void searchEvent(int id)
            throws SQLException, EventNotFoundException {

        Event event;

        if (eventCache.containsKey(id)) {

            System.out.println("Event retrieved from HashMap!");
            event = eventCache.get(id);

        } else {

            event = repository.getEventById(id);

            if (event == null) {
                throw new EventNotFoundException(
                    "Event with ID " + id + " not found!"
                );
            }

            eventCache.put(id, event);

            System.out.println("Event retrieved from database!");
        }

        System.out.println(event);
    }

    // Cancel Event
    public void cancelEvent(int id)
            throws SQLException, EventNotFoundException {

        if (!repository.cancelEvent(id)) {
            throw new EventNotFoundException(
                "Event not found or already cancelled!"
            );
        }

        eventCache.remove(id);

        System.out.println("Event cancelled successfully!");
    }

    // Update Event
    public void updateEvent(Event event)
            throws SQLException, EventNotFoundException {

        if (event.getCapacity() <= 0) {
            throw new IllegalArgumentException(
                "Capacity must be greater than zero!"
            );
        }

        if (!event.getEndTime().isAfter(event.getStartTime())) {
            throw new IllegalArgumentException(
                "End time must be after start time!"
            );
        }

        if (repository.hasConflict(event)) {
            throw new IllegalArgumentException(
                "Event conflict! Another event is already scheduled at this venue and time."
            );
        }

        if (!repository.updateEvent(event)) {
            throw new EventNotFoundException(
                "Event not found or already cancelled!"
            );
        }

        eventCache.remove(event.getEventId());

        System.out.println("Event updated successfully!");
    }

    // Get All Events
    public List<Event> getAllEvents() throws SQLException {
        return repository.getAllEvents();
    }
}

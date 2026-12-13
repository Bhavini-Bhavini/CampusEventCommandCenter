
package service;

import model.Event;
import model.Registration;
import repository.EventRepository;
import repository.RegistrationRepository;

import java.sql.SQLException;
import java.util.List;

public class ReportService {

    private EventRepository eventRepository =
            new EventRepository();

    private RegistrationRepository registrationRepository =
            new RegistrationRepository();

    public void generateEventReport(int eventId)
            throws SQLException {

        Event event = eventRepository.getEventById(eventId);

        if (event == null) {
            System.out.println("Event not found!");
            return;
        }

        List<Registration> registrations =
                registrationRepository.getRegistrationsByEvent(eventId);

        long confirmed = 0;
        long waiting = 0;
        long attended = 0;

        for (Registration registration : registrations) {

            if ("CONFIRMED".equals(registration.getStatus())) {
                confirmed++;

                if (registration.isAttended()) {
                    attended++;
                }
            }

            if ("WAITLISTED".equals(registration.getStatus())) {
                waiting++;
            }
        }

        int totalCapacity = event.getCapacity();

        int availableSeats = Math.max(
                0, totalCapacity - (int) confirmed
        );

        double utilization = 0;
        double registrationPercentage = 0;
        double attendancePercentage = 0;

        if (totalCapacity > 0) {
            utilization = (confirmed * 100.0) / totalCapacity;
            registrationPercentage = utilization;
        }

        if (confirmed > 0) {
            attendancePercentage =
                    (attended * 100.0) / confirmed;
        }

        System.out.println("\n==================================");
        System.out.println("           EVENT REPORT");
        System.out.println("==================================");

        System.out.println("Event ID: " + event.getEventId());
        System.out.println("Event Name: " + event.getEventName());
        System.out.println("Event Date: " + event.getEventDate());
        System.out.println("Venue: " + event.getVenue());

        System.out.println("----------------------------------");

        System.out.println("Total Capacity: " + totalCapacity);
        System.out.println("Confirmed Registrations: " + confirmed);
        System.out.println("Waiting List: " + waiting);
        System.out.println("Attendance Count: " + attended);
        System.out.println("Available Seats: " + availableSeats);

        System.out.printf(
                "Seat Utilization: %.2f%%%n",
                utilization
        );

        System.out.printf(
                "Registration Percentage: %.2f%%%n",
                registrationPercentage
        );

        System.out.printf(
                "Attendance Percentage: %.2f%%%n",
                attendancePercentage
        );

        System.out.println("==================================");
    }
}

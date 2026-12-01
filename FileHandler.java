
package utility;

import model.Event;
import model.Registration;
import repository.RegistrationRepository;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class FileHandler {

    public static void exportEvents(List<Event> events)
            throws IOException {

        try (FileWriter writer =
                new FileWriter("Events_Report.csv")) {

            writer.write(
                "Event ID,Event Name,Date,Start Time,End Time,Venue,Capacity,Status\n"
            );

            for (Event event : events) {
                writer.write(
                    event.getEventId() + "," +
                    csv(event.getEventName()) + "," +
                    event.getEventDate() + "," +
                    event.getStartTime() + "," +
                    event.getEndTime() + "," +
                    csv(event.getVenue()) + "," +
                    event.getCapacity() + "," +
                    event.getStatus() + "\n"
                );
            }

            System.out.println(
                "Events exported successfully to Events_Report.csv"
            );
        }
    }

    public static void exportRegistrations(
            List<Registration> registrations)
            throws IOException {

        try (FileWriter writer =
                new FileWriter("Registrations_Report.csv")) {

            writer.write(
                "Registration ID,Student ID,Event ID,Registration Time,Status,Attended\n"
            );

            for (Registration registration : registrations) {
                writer.write(
                    registration.getRegistrationId() + "," +
                    csv(registration.getStudentId()) + "," +
                    registration.getEventId() + "," +
                    registration.getRegistrationTime() + "," +
                    registration.getStatus() + "," +
                    registration.isAttended() + "\n"
                );
            }

            System.out.println(
                "Registrations exported successfully to Registrations_Report.csv"
            );
        }
    }

    public static void exportEventAttendance(List<Event> events)
            throws IOException, SQLException {

        RegistrationRepository repository =
                new RegistrationRepository();

        try (FileWriter writer =
                new FileWriter("Event_Attendance_Report.csv")) {

            writer.write(
                "Event ID,Event Name,Total Capacity,Confirmed Registrations,Waiting List,Students Attended,Attendance Percentage\n"
            );

            for (Event event : events) {

                List<Registration> registrations =
                        repository.getRegistrationsByEvent(
                                event.getEventId()
                        );

                long confirmed = 0;
                long waiting = 0;
                long attended = 0;

                // Count registrations using a normal loop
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

                double attendancePercentage = 0;

                if (confirmed > 0) {
                    attendancePercentage =
                            (attended * 100.0) / confirmed;
                }

                writer.write(
                    event.getEventId() + "," +
                    csv(event.getEventName()) + "," +
                    event.getCapacity() + "," +
                    confirmed + "," +
                    waiting + "," +
                    attended + "," +
                    String.format("%.2f", attendancePercentage) +
                    "%\n"
                );
            }

            System.out.println(
                "Attendance report exported successfully to Event_Attendance_Report.csv"
            );
        }
    }

    private static String csv(String value) {

        if (value == null) {
            return "";
        }

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}

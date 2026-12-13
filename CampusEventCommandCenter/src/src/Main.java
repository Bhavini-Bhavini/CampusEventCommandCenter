
package src;

import utility.FileHandler;

import service.EventService;
import service.ReportService;
import service.RegistrationService;
import service.BackgroundReportService;

import model.Event;
import model.Student;
import model.Registration;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EventService eventService = new EventService();
        RegistrationService registrationService =
                new RegistrationService();
        ReportService reportService = new ReportService();

        BackgroundReportService backgroundReportService =
                new BackgroundReportService();

        while (true) {

            System.out.println("\n================================");
            System.out.println(" CAMPUS EVENT COMMAND CENTER");
            System.out.println("================================");

            
System.out.println("1. Create Event");
System.out.println("2. Display All Events");
System.out.println("3. Search Event");
System.out.println("4. Update Event");
System.out.println("5. Cancel Event");
System.out.println("6. Exit");
System.out.println("7. Add Student");
System.out.println("8. Display All Students");
System.out.println("9. Register Student for Event");
System.out.println("10. Display All Registrations");
System.out.println("11. Display Event Registrations");
System.out.println("12. Cancel Student Registration");
System.out.println("13. Generate Event Report");
System.out.println("14. Mark Student Attendance");
System.out.println("15. Export Events to CSV");
System.out.println("16. Export Registrations to CSV");
System.out.println("17. Generate Event Report in Background");
System.out.println("18. Export Event Attendance Report to CSV");

            System.out.print("\nEnter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    // CREATE EVENT
                    case 1:

                        System.out.print("Event Name: ");
                        String name = sc.nextLine();

                        System.out.print("Description: ");
                        String description = sc.nextLine();

                        System.out.print("Date (YYYY-MM-DD): ");
                        LocalDate date =
                                LocalDate.parse(sc.nextLine());

                        System.out.print("Start Time (HH:MM): ");
                        LocalTime start =
                                LocalTime.parse(sc.nextLine());

                        System.out.print("End Time (HH:MM): ");
                        LocalTime end =
                                LocalTime.parse(sc.nextLine());

                        System.out.print("Venue: ");
                        String venue = sc.nextLine();

                        System.out.print("Capacity: ");
                        int capacity = sc.nextInt();
                        sc.nextLine();

                        Event event = new Event(
                                0, name, description, date,
                                start, end, venue, capacity,
                                "ACTIVE"
                        );

                        eventService.createEvent(event);
                        break;

                    // DISPLAY ALL EVENTS
                    case 2:

                        eventService.displayEvents();
                        break;

                    // SEARCH EVENT
                    case 3:

                        System.out.print("Enter Event ID: ");
                        int searchId = sc.nextInt();
                        sc.nextLine();

                        eventService.searchEvent(searchId);
                        break;

                    // UPDATE EVENT
                    case 4:

                        System.out.print("Enter Event ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("New Event Name: ");
                        String newName = sc.nextLine();

                        System.out.print("New Description: ");
                        String newDescription = sc.nextLine();

                        System.out.print("New Date (YYYY-MM-DD): ");
                        LocalDate newDate =
                                LocalDate.parse(sc.nextLine());

                        System.out.print("New Start Time (HH:MM): ");
                        LocalTime newStart =
                                LocalTime.parse(sc.nextLine());

                        System.out.print("New End Time (HH:MM): ");
                        LocalTime newEnd =
                                LocalTime.parse(sc.nextLine());

                        System.out.print("New Venue: ");
                        String newVenue = sc.nextLine();

                        System.out.print("New Capacity: ");
                        int newCapacity = sc.nextInt();
                        sc.nextLine();

                        Event updatedEvent = new Event(
                                updateId, newName, newDescription,
                                newDate, newStart, newEnd,
                                newVenue, newCapacity, "ACTIVE"
                        );

                        eventService.updateEvent(updatedEvent);
                        break;

                    // CANCEL EVENT
                    case 5:

                        System.out.print("Enter Event ID: ");
                        int cancelId = sc.nextInt();
                        sc.nextLine();

                        eventService.cancelEvent(cancelId);
                        break;

                    // EXIT
                    case 6:

                        backgroundReportService.shutdown();

                        System.out.println(
                                "Thank you for using Campus Event Command Center!"
                        );

                        sc.close();
                        return;

                    // ADD STUDENT
                    case 7:

                        System.out.print("Student ID: ");
                        String studentId = sc.nextLine();

                        System.out.print("Student Name: ");
                        String studentName = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        System.out.print("Department: ");
                        String department = sc.nextLine();

                        Student student = new Student(
                                studentId,
                                studentName,
                                email,
                                department
                        );

                        boolean added =
                                registrationService.addStudent(student);

                        if (added) {
                            System.out.println(
                                    "Student added successfully!");
                        }

                        break;

                    // DISPLAY ALL STUDENTS
                    case 8:

                        List<Student> students =
                                registrationService.displayAllStudents();

                        System.out.println("\n--- ALL STUDENTS ---");

                        if (students.isEmpty()) {

                            System.out.println("No students found.");

                        } else {

                            for (Student s : students) {

                                System.out.println(
                                        "Student ID: " + s.getStudentId());

                                System.out.println(
                                        "Name: " + s.getStudentName());

                                System.out.println(
                                        "Email: " + s.getEmail());

                                System.out.println(
                                        "Department: " + s.getDepartment());

                                System.out.println("--------------------");
                            }
                        }

                        break;

                    // REGISTER STUDENT FOR EVENT
                    case 9:

                        System.out.print("Enter Student ID: ");
                        String registerStudentId = sc.nextLine();

                        System.out.print("Enter Event ID: ");
                        int registerEventId = sc.nextInt();
                        sc.nextLine();

                        String message =
                                registrationService.registerStudent(
                                        registerStudentId,
                                        registerEventId
                                );

                        System.out.println(message);
                        break;

                    // DISPLAY ALL REGISTRATIONS
                    case 10:

                        List<Registration> registrations =
                                registrationService.displayAllRegistrations();

                        System.out.println("\n--- ALL REGISTRATIONS ---");

                        if (registrations.isEmpty()) {

                            System.out.println("No registrations found.");

                        } else {

                            for (Registration r : registrations) {

                                System.out.println(
                                        "Registration ID: "
                                        + r.getRegistrationId());

                                System.out.println(
                                        "Student ID: " + r.getStudentId());

                                System.out.println(
                                        "Event ID: " + r.getEventId());

                                System.out.println(
                                        "Registration Time: "
                                        + r.getRegistrationTime());

                                System.out.println(
                                        "Status: " + r.getStatus());

                                System.out.println(
                                        "Attended: " + r.isAttended());

                                System.out.println("--------------------");
                            }
                        }

                        break;

                    // DISPLAY EVENT REGISTRATIONS
                    case 11:

                        System.out.print("Enter Event ID: ");
                        int eventId = sc.nextInt();
                        sc.nextLine();

                        List<Registration> eventRegistrations =
                                registrationService
                                .displayEventRegistrations(eventId);

                        System.out.println(
                                "\n--- EVENT REGISTRATIONS ---");

                        if (eventRegistrations.isEmpty()) {

                            System.out.println(
                                    "No registrations for this event.");

                        } else {

                            for (Registration r : eventRegistrations) {

                                System.out.println(
                                        "Registration ID: "
                                        + r.getRegistrationId());

                                System.out.println(
                                        "Student ID: " + r.getStudentId());

                                System.out.println(
                                        "Status: " + r.getStatus());

                                System.out.println(
                                        "Attended: " + r.isAttended());

                                System.out.println("--------------------");
                            }
                        }

                        break;

                    // CANCEL STUDENT REGISTRATION
                    case 12:

                        System.out.print("Enter Registration ID: ");
                        int registrationId = sc.nextInt();
                        sc.nextLine();

                        String result =
                                registrationService.cancelRegistration(
                                        registrationId
                                );

                        System.out.println(result);
                        break;

                    // GENERATE EVENT REPORT
                    case 13:

                        System.out.print("Enter Event ID: ");
                        int reportEventId = sc.nextInt();
                        sc.nextLine();

                        reportService.generateEventReport(reportEventId);
                        break;

                    // MARK STUDENT ATTENDANCE
                    case 14:

                        System.out.print("Enter Registration ID: ");
                        int attendanceId = sc.nextInt();
                        sc.nextLine();

                        String attendanceMessage =
                                registrationService.markAttendance(
                                        attendanceId);

                        System.out.println(attendanceMessage);
                        break;

                    // EXPORT EVENTS TO CSV
                    case 15:

                        FileHandler.exportEvents(
                                new repository.EventRepository()
                                .getAllEvents()
                        );

                        break;

                    // EXPORT REGISTRATIONS TO CSV
                    case 16:

                        FileHandler.exportRegistrations(
                                new repository.RegistrationRepository()
                                .getAllRegistrations()
                        );

                        break;

                    // GENERATE EVENT REPORT IN BACKGROUND
                    case 17:

                        System.out.print("Enter Event ID: ");
                        int backgroundEventId = sc.nextInt();
                        sc.nextLine();

                        backgroundReportService
                                .generateReportInBackground(
                                        backgroundEventId
                                );

                        System.out.println(
                                "Report task submitted. You can continue using the application."
                        );

                        break;
                        
                    case 18:

                        try {
                            List<Event> events =
                                    eventService.getAllEvents();

                            FileHandler.exportEventAttendance(events);

                        } catch (Exception e) {
                            System.out.println(
                                    "Error exporting attendance report: "
                                    + e.getMessage()
                            );
                        }

                        break;

                    default:

                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}






















package service;

import model.Student;

import model.Event;
import model.Registration;

import repository.StudentRepository;
import repository.EventRepository;
import repository.RegistrationRepository;

import exception.EventNotFoundException;
import exception.DuplicateRegistrationException;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class RegistrationService {

    private StudentRepository studentRepository =
            new StudentRepository();

    private EventRepository eventRepository =
            new EventRepository();

    private RegistrationRepository registrationRepository =
            new RegistrationRepository();


    // Add a new student
    public boolean addStudent(Student student) throws SQLException {

        if (student.getStudentId() == null ||
                student.getStudentId().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Student ID cannot be empty.");
        }

        if (student.getStudentName() == null ||
                student.getStudentName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Student name cannot be empty.");
        }

        return studentRepository.addStudent(student);
    }


    // Register a student for an event
    public String registerStudent(String studentId, int eventId)
            throws SQLException, EventNotFoundException,
            DuplicateRegistrationException {

        // Check whether student exists
        Student student =
                studentRepository.getStudentById(studentId);

        if (student == null) {
            throw new IllegalArgumentException(
                    "Student does not exist. Add the student first.");
        }

        // Check whether event exists
        Event event = eventRepository.getEventById(eventId);

        if (event == null) {
            throw new EventNotFoundException(
                    "Event not found!");
        }

        // Check whether event is active
        if (!"ACTIVE".equalsIgnoreCase(event.getStatus())) {
            throw new IllegalArgumentException(
                    "This event is not active.");
        }

        // Prevent duplicate registration
        if (registrationRepository.isStudentRegistered(
                studentId, eventId)) {

            throw new DuplicateRegistrationException(
                    "Student is already registered for this event.");
        }

        // Check available seats
        int confirmedCount =
                registrationRepository.getConfirmedCount(eventId);

        String registrationStatus;

        if (confirmedCount < event.getCapacity()) {
            registrationStatus = "CONFIRMED";
        } else {
            registrationStatus = "WAITLISTED";
        }

        // Create registration object
        Registration registration = new Registration(
                0,
                studentId,
                eventId,
                LocalDateTime.now(),
                registrationStatus,
                false
        );

        // Save registration in database
        boolean result =
                registrationRepository.addRegistration(registration);

        if (result) {

            if (registrationStatus.equals("CONFIRMED")) {
                return "Student registered successfully! Seat confirmed.";
            } else {
                return "Event is full! Student added to waiting list.";
            }
        }

        return "Registration could not be completed.";
    }


    // Display all students
    public List<Student> displayAllStudents() throws SQLException {

        return studentRepository.getAllStudents();
    }


    // Display all registrations
    public List<Registration> displayAllRegistrations()
            throws SQLException {

        return registrationRepository.getAllRegistrations();
    }


    // Display registrations for a particular event
    public List<Registration> displayEventRegistrations(int eventId)
            throws SQLException, EventNotFoundException {

        Event event = eventRepository.getEventById(eventId);

        if (event == null) {
            throw new EventNotFoundException(
                    "Event not found!");
        }

        return registrationRepository.getRegistrationsByEvent(eventId);
    }
 // Cancel registration
    public String cancelRegistration(int registrationId)
            throws SQLException {

        return registrationRepository
                .cancelRegistrationAndPromote(registrationId);
    }
    public String markAttendance(int registrationId) throws SQLException {

        Registration registration =
                registrationRepository.getRegistrationById(registrationId);

        if (registration == null) {
            return "Registration not found!";
        }

        if (!"CONFIRMED".equals(registration.getStatus())) {
            return "Attendance can only be marked for confirmed registrations.";
        }

        if (registration.isAttended()) {
            return "Attendance has already been marked!";
        }

        if (registrationRepository.markAttendance(registrationId)) {
            return "Attendance marked successfully!";
        }

        return "Unable to mark attendance.";
    }
}

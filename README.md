# Campus Event Command Centre

A Java-based application developed to manage campus events, student registrations, attendance, and event reports. The system provides a menu-driven interface and uses MySQL for storing and managing event-related information.

## Project Overview

The Campus Event Command Centre is designed to simplify the management of college events. It allows administrators to create and manage events, maintain student records, handle registrations, track attendance, and generate reports.

The project demonstrates core Java concepts, Object-Oriented Programming, JDBC connectivity, exception handling, Java Collections, file handling, and multithreading.

## Features

- **Event Management:** Create, display, search, update, and cancel events.
- **Student Management:** Add and display student details.
- **Registration Management:** Register students for events and manage their registrations.
- **Waiting List Management:** Handle registrations when event seats are unavailable.
- **Event Search:** Search events using Event ID with HashMap-based caching.
- **Attendance Management:** Mark and track student attendance.
- **CSV Export:** Export event, registration, and attendance reports.
- **Report Generation:** Generate event-related reports.
- **Background Processing:** Generate reports using Java ExecutorService.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| MySQL | Database management |
| JDBC | Database connectivity |
| HashMap | Event search caching |
| Queue | Waiting-list management |
| ArrayList | Collection management |
| LocalDate and LocalTime | Date and time handling |
| File Handling | CSV report generation |
| ExecutorService | Background processing |

## Project Structure

```text
CampusEventCommandCentre/
│
├── src/
│   │
│   ├── Database/
│   │   ├── DBConnection.java
│   │   └── package-info.java
│   │
│   ├── exception/
│   │   ├── DuplicateRegistrationException.java
│   │   ├── EventNotFoundException.java
│   │   ├── package-info.java
│   │   └── SeatUnavailableException.java
│   │
│   ├── model/
│   │   ├── Event.java
│   │   ├── Registration.java
│   │   └── Student.java
│   │
│   ├── repository/
│   │   ├── EventRepository.java
│   │   ├── package-info.java
│   │   ├── RegistrationRepository.java
│   │   └── StudentRepository.java
│   │
│   ├── service/
│   │   ├── BackgroundReportService.java
│   │   ├── EventService.java
│   │   ├── package-info.java
│   │   ├── RegistrationService.java
│   │   └── ReportService.java
│   │
│   ├── src/
│   │   └── Main.java
│   │
│   ├── utility/
│   │   └── FileHandler.java
│   │
│   └── module-info.java
│
├── .classpath
├── .project
├── Events_Report.csv
└── Event_Attendance_Report.csv
```

## Package Description

| Package | Description |
|---|---|
| Database | Establishes the MySQL database connection. |
| exception | Contains custom exceptions for event and registration operations. |
| model | Defines the Event, Student, and Registration classes. |
| repository | Handles database operations for events, students, and registrations. |
| service | Contains the main application logic and report generation functionality. |
| src | Contains the Main class that runs the application. |
| utility | Contains file-handling functionality for CSV exports. |

## Database Configuration

The application uses MySQL to store event, student, and registration information.

Before running the project:

1. Install and configure MySQL Server.
2. Create the required database and tables.
3. Open `DBConnection.java`.
4. Configure the database URL, username, and password according to your MySQL setup.

Example JDBC connection:

```java
String url = "jdbc:mysql://localhost:3306/your_database";
String username = "your_username";
String password = "your_password";
```

Replace the placeholder values with your actual database credentials.

## How to Run the Project

1. Install JDK and MySQL Server.
2. Open the project in Eclipse or another Java IDE.
3. Add MySQL Connector/J to the project build path.
4. Configure the database connection in `DBConnection.java`.
5. Run `Main.java`.
6. Use the console menu to access the available operations.

## Important Java Concepts Used

- Classes and Objects
- Encapsulation
- Inheritance and Polymorphism, where applicable
- Exception Handling
- JDBC
- Java Collections
- HashMap-based caching
- Queue-based waiting-list management
- Java Date-Time API
- File Handling
- Multithreading using ExecutorService

## Reports and CSV Files

The application supports exporting event-related information into CSV files, including:

- Events Report
- Student Registration Report
- Event Attendance Report

The generated CSV files can be opened using Microsoft Excel or other spreadsheet applications.

## Conclusion

The Campus Event Command Centre demonstrates the practical implementation of Java programming concepts and database connectivity in an event management system. It provides an organized approach to managing campus events, students, registrations, attendance, and reports.


# Campus Event Command Centre

A menu-driven Java and MySQL application for managing campus events, students, registrations, attendance, and reports. The project also includes a Java Concepts Practice section to demonstrate topics from the Semester III Programming in Java course.

## Main Features

- Create, display, search, update, and cancel events.
- Add and display students.
- Register students for events.
- Manage confirmed registrations and waiting lists.
- Search events using a HashMap cache.
- Mark student attendance.
- Generate event reports.
- Export events, registrations, and attendance reports to CSV.
- Generate reports in the background using `ExecutorService`.
- Practice core Java syllabus concepts from the console menu.

## Technologies

- Java
- MySQL
- JDBC
- Java Collections Framework
- Java Date-Time API
- Exception Handling
- Generics, Lambda Expressions, and Stream API
- File Handling
- Multithreading and Synchronization

## Project Structure

```text
CampusEventCommandCenter/
├── src/
│   ├── Database/
│   ├── exception/
│   ├── model/
│   ├── repository/
│   ├── service/
│   ├── src/
│   │   └── Main.java
│   ├── utility/
│   ├── practice/
│   │   ├── CampusActivity.java
│   │   ├── Displayable.java
│   │   ├── Workshop.java
│   │   ├── Seminar.java
│   │   ├── GenericSearch.java
│   │   ├── JavaConceptsPractice.java
│   │   └── ConcurrencyPractice.java
│   └── module-info.java
├── Events_Report.csv
├── Registrations_Report.csv
└── Event_Attendance_Report.csv
```

## Java Syllabus Coverage

| Course topic | Project implementation |
|---|---|
| Classes, objects, methods, constructors | Event, Student, Registration and practice classes |
| `this`, `static`, inheritance, polymorphism | Existing model classes and OOP practice examples |
| Abstraction and interfaces | `CampusActivity` and `Displayable` |
| Multidimensional arrays | Java Concepts Practice |
| String immutability and pool | Java Concepts Practice |
| String comparison, search, formatting | Java Concepts Practice |
| StringBuilder and StringBuffer | Java Concepts Practice |
| Wrapper classes | Java Concepts Practice |
| Checked and unchecked exceptions | JDBC/file operations and exception practice |
| `try`, `catch`, `finally`, multi-catch | Java Concepts Practice |
| `throw`, `throws`, custom exceptions | Project exception classes and validation |
| ArrayList, LinkedList, HashSet, LinkedHashSet, TreeSet | Collections practice |
| HashMap, LinkedHashMap, TreeMap | Event cache and collections practice |
| Queue, Deque, PriorityQueue | Waiting-list logic and collections practice |
| Iterator and ListIterator | Collections practice |
| Comparable, Comparator, Collections utilities | Sorting practice |
| Thread, Runnable, start, run, sleep, join | Background services and concurrency practice |
| Thread states and execution tracing | Concurrency practice |\n| Daemon threads, priorities and interrupt | Concurrency practice |
| Synchronization and shared data | Synchronized counter example |
| `wait()`, `notify()`, `notifyAll()` | Producer-consumer example |
| JDBC, Connection, Statement, PreparedStatement, ResultSet | Repository and database classes |
| Lambda expressions and functional interfaces | Generic search and Stream practice |
| Stream operations | Filter, map, sorted, distinct, skip, limit |
| Generics | `GenericSearch<T>` |
| Byte and character streams | File streams practice |\n| StreamTokenizer | File streams practice |
| CSV and file handling | `FileHandler` |

## Database Setup

1. Install MySQL Server.
2. Create the database and tables expected by the repository classes.
3. Open `src/Database/DBConnection.java`.
4. Set your own database URL, username, and password.
5. Add MySQL Connector/J to the project build path.

Example connection format:

```java
String url = "jdbc:mysql://localhost:3306/your_database";
String username = "your_username";
String password = "your_password";
```

Use your actual database details. Do not upload real passwords to a public repository.

## Run the Project

1. Open the project in Eclipse.
2. Confirm that the JDK is configured.
3. Add MySQL Connector/J to the build path.
4. Configure the database connection.
5. Run `src/Main.java` (package `src`).
6. Select an option from the console menu.

## New Practice Menu

The main menu includes:

- **19. Java Concepts Practice**
  - OOP concepts
  - Arrays, strings, and wrapper classes
  - Collections, iterators, and sorting
  - Generics, lambdas, and streams
  - Exception handling
  - Byte and character file streams
- **20. Multithreading and Concurrency Practice**
  - Thread and Runnable
  - `start()`, `sleep()`, and `join()`
  - Thread state observations
  - Synchronization
  - Producer-consumer communication using `wait()` and `notifyAll()`

The practice section is kept separate from the event-management workflow so the examples are easier to study and explain.

## CSV Reports

The application can generate:

- `Events_Report.csv`
- `Registrations_Report.csv`
- `Event_Attendance_Report.csv`

The Java file-stream practice may also create `Java_Practice.txt` when that menu option is run.

## Notes

- The practice examples use simple syntax and are intended for learning and viva preparation.
- Thread execution order and printed thread states can vary between runs because the operating system schedules threads.
- The database must be configured locally before database-backed menu options can work.

## Academic Project

**Course:** Programming in Java  
**Institution:** Chitkara University  
**Project:** Campus Event Command Centre

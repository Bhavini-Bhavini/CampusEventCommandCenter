
package repository;

import Database.DBConnection;
import model.Registration;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.LinkedList;


public class RegistrationRepository {

    // Register a student for an event
    public boolean addRegistration(Registration registration)
            throws SQLException {

        String sql = "INSERT INTO registrations "
                + "(student_id, event_id, registration_time, status, attended) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, registration.getStudentId());
            ps.setInt(2, registration.getEventId());

            if (registration.getRegistrationTime() != null) {
                ps.setTimestamp(3,
                        Timestamp.valueOf(registration.getRegistrationTime()));
            } else {
                ps.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
            }

            ps.setString(4, registration.getStatus());
            ps.setBoolean(5, registration.isAttended());

            return ps.executeUpdate() > 0;
        }
    }

    // Find registration using registration ID
    public Registration getRegistrationById(int registrationId)
            throws SQLException {

        String sql = "SELECT * FROM registrations WHERE registration_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, registrationId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapRegistration(rs);
                }
            }
        }

        return null;
    }

    // Display all registrations
    public List<Registration> getAllRegistrations()
            throws SQLException {

        List<Registration> registrations = new ArrayList<>();

        String sql = "SELECT * FROM registrations ORDER BY registration_time";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                registrations.add(mapRegistration(rs));
            }
        }

        return registrations;
    }

    // Find registrations for a particular event
    public List<Registration> getRegistrationsByEvent(int eventId)
            throws SQLException {

        List<Registration> registrations = new ArrayList<>();

        String sql = "SELECT * FROM registrations "
                + "WHERE event_id = ? ORDER BY registration_time";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, eventId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    registrations.add(mapRegistration(rs));
                }
            }
        }

        return registrations;
    }

    // Check whether a student is already registered
    public boolean isStudentRegistered(String studentId, int eventId)
            throws SQLException {

        String sql = "SELECT registration_id FROM registrations "
                + "WHERE student_id = ? AND event_id = ? "
                + "AND status IN ('CONFIRMED', 'WAITLISTED')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, studentId);
            ps.setInt(2, eventId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Update registration status
    public boolean updateRegistrationStatus(int registrationId, String status)
            throws SQLException {

        String sql = "UPDATE registrations SET status = ? "
                + "WHERE registration_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, registrationId);

            return ps.executeUpdate() > 0;
        }
    }
 // Mark student attendance
 public boolean markAttendance(int registrationId)
         throws SQLException {

     String sql = "UPDATE registrations SET attended = TRUE "
             + "WHERE registration_id = ? "
             + "AND status = 'CONFIRMED' "
             + "AND attended = FALSE";

     try (Connection con = DBConnection.getConnection();
          PreparedStatement ps = con.prepareStatement(sql)) {

         ps.setInt(1, registrationId);

         return ps.executeUpdate() > 0;
     }
 }


    // Count confirmed registrations for an event
    public int getConfirmedCount(int eventId) throws SQLException {

        String sql = "SELECT COUNT(*) FROM registrations "
                + "WHERE event_id = ? AND status = 'CONFIRMED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, eventId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return 0;
    }

    // Count students on waiting list
    public int getWaitingListCount(int eventId) throws SQLException {

        String sql = "SELECT COUNT(*) FROM registrations "
                + "WHERE event_id = ? AND status = 'WAITLISTED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, eventId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return 0;
    }

    // Convert database record into Registration object
    private Registration mapRegistration(ResultSet rs)
            throws SQLException {

        Timestamp timestamp = rs.getTimestamp("registration_time");

        return new Registration(
                rs.getInt("registration_id"),
                rs.getString("student_id"),
                rs.getInt("event_id"),
                timestamp != null ? timestamp.toLocalDateTime() : null,
                rs.getString("status"),
                rs.getBoolean("attended")
        );
        
    }

 // Cancel registration and promote the next student
 public String cancelRegistrationAndPromote(int registrationId)
         throws SQLException {

     String message = "";

     try (Connection con = DBConnection.getConnection()) {

         con.setAutoCommit(false);

         try {

             int eventId;
             String currentStatus;

             // Find registration
             String findSql =
                     "SELECT event_id, status FROM registrations "
                     + "WHERE registration_id = ?";

             try (PreparedStatement ps =
                     con.prepareStatement(findSql)) {

                 ps.setInt(1, registrationId);

                 try (ResultSet rs = ps.executeQuery()) {

                     if (!rs.next()) {
                         throw new SQLException(
                                 "Registration not found!");
                     }

                     eventId = rs.getInt("event_id");
                     currentStatus = rs.getString("status");
                 }
             }

             // Lock the event row during this transaction
             String lockSql =
                     "SELECT event_id FROM events "
                     + "WHERE event_id = ? FOR UPDATE";

             try (PreparedStatement ps =
                     con.prepareStatement(lockSql)) {

                 ps.setInt(1, eventId);

                 try (ResultSet rs = ps.executeQuery()) {

                     if (!rs.next()) {
                         throw new SQLException(
                                 "Event not found!");
                     }
                 }
             }

             // Lock and recheck the registration
             String checkSql =
                     "SELECT status FROM registrations "
                     + "WHERE registration_id = ? FOR UPDATE";

             try (PreparedStatement ps =
                     con.prepareStatement(checkSql)) {

                 ps.setInt(1, registrationId);

                 try (ResultSet rs = ps.executeQuery()) {

                     if (!rs.next()) {
                         throw new SQLException(
                                 "Registration not found!");
                     }

                     currentStatus = rs.getString("status");
                 }
             }

             if (!"CONFIRMED".equals(currentStatus)
                     && !"WAITLISTED".equals(currentStatus)) {

                 throw new SQLException(
                         "Registration is already cancelled or inactive.");
             }

             // Cancel registration
             String cancelSql =
                     "UPDATE registrations SET status = 'CANCELLED' "
                     + "WHERE registration_id = ?";

             try (PreparedStatement ps =
                     con.prepareStatement(cancelSql)) {

                 ps.setInt(1, registrationId);
                 ps.executeUpdate();
             }

             // Promote the next student only if a confirmed seat was freed
             if ("CONFIRMED".equals(currentStatus)) {

                 Queue<Integer> waitingQueue = new LinkedList<>();

                 String queueSql =
                         "SELECT registration_id FROM registrations "
                         + "WHERE event_id = ? AND status = 'WAITLISTED' "
                         + "ORDER BY registration_time, registration_id "
                         + "FOR UPDATE";

                 try (PreparedStatement ps =
                         con.prepareStatement(queueSql)) {

                     ps.setInt(1, eventId);

                     try (ResultSet rs = ps.executeQuery()) {

                         while (rs.next()) {
                             waitingQueue.add(
                                     rs.getInt("registration_id"));
                         }
                     }
                 }

                 // Get the first student in the queue
                 Integer nextRegistration = waitingQueue.poll();

                 if (nextRegistration != null) {

                     String promoteSql =
                             "UPDATE registrations "
                             + "SET status = 'CONFIRMED' "
                             + "WHERE registration_id = ? "
                             + "AND status = 'WAITLISTED'";

                     try (PreparedStatement ps =
                             con.prepareStatement(promoteSql)) {

                         ps.setInt(1, nextRegistration);
                         ps.executeUpdate();
                     }

                     message =
                             "Registration cancelled successfully! "
                             + "Next waiting student promoted.";
                 } else {

                     message =
                             "Registration cancelled successfully! "
                             + "One seat is now available.";
                 }

             } else {

                 message =
                         "Waiting-list registration cancelled successfully.";
             }

             con.commit();

         } catch (SQLException | RuntimeException e) {

             con.rollback();
             throw e;
         }

     }

     return message;
 }

}

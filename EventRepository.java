
package repository;

import Database.DBConnection;
import model.Event;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventRepository {

    public boolean addEvent(Event event) throws SQLException {

        String sql = "INSERT INTO events " +
                "(event_name, description, event_date, " +
                "start_time, end_time, venue, capacity, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, event.getEventName());
            ps.setString(2, event.getDescription());
            ps.setDate(3, Date.valueOf(event.getEventDate()));
            ps.setTime(4, Time.valueOf(event.getStartTime()));
            ps.setTime(5, Time.valueOf(event.getEndTime()));
            ps.setString(6, event.getVenue());
            ps.setInt(7, event.getCapacity());
            ps.setString(8, event.getStatus());

            return ps.executeUpdate() > 0;
        }
    }

    public List<Event> getAllEvents() throws SQLException {

        List<Event> events = new ArrayList<>();

        String sql = "SELECT * FROM events";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Event event = new Event(
                    rs.getInt("event_id"),
                    rs.getString("event_name"),
                    rs.getString("description"),
                    rs.getDate("event_date").toLocalDate(),
                    rs.getTime("start_time").toLocalTime(),
                    rs.getTime("end_time").toLocalTime(),
                    rs.getString("venue"),
                    rs.getInt("capacity"),
                    rs.getString("status")
                );

                events.add(event);
            }
        }

        return events;
    }

    public Event getEventById(int eventId) throws SQLException {

        String sql = "SELECT * FROM events WHERE event_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, eventId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Event(
                        rs.getInt("event_id"),
                        rs.getString("event_name"),
                        rs.getString("description"),
                        rs.getDate("event_date").toLocalDate(),
                        rs.getTime("start_time").toLocalTime(),
                        rs.getTime("end_time").toLocalTime(),
                        rs.getString("venue"),
                        rs.getInt("capacity"),
                        rs.getString("status")
                    );
                }
            }
        }

        return null;
    }

    public boolean updateEvent(Event event) throws SQLException {

        String sql = "UPDATE events SET event_name=?, " +
                "description=?, event_date=?, start_time=?, " +
                "end_time=?, venue=?, capacity=? " +
                "WHERE event_id=? AND status='ACTIVE'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, event.getEventName());
            ps.setString(2, event.getDescription());
            ps.setDate(3, Date.valueOf(event.getEventDate()));
            ps.setTime(4, Time.valueOf(event.getStartTime()));
            ps.setTime(5, Time.valueOf(event.getEndTime()));
            ps.setString(6, event.getVenue());
            ps.setInt(7, event.getCapacity());
            ps.setInt(8, event.getEventId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean cancelEvent(int eventId) throws SQLException {

        String sql = "UPDATE events SET status='CANCELLED' " +
                     "WHERE event_id=? AND status='ACTIVE'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, eventId);

            return ps.executeUpdate() > 0;
        }
    }
    
 // Check whether another active event overlaps
    public boolean hasConflict(Event event) throws SQLException {

        String sql = "SELECT COUNT(*) FROM events "
                + "WHERE event_date = ? "
                + "AND venue = ? "
                + "AND status = 'ACTIVE' "
                + "AND start_time < ? "
                + "AND end_time > ? "
                + "AND event_id <> ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, java.sql.Date.valueOf(event.getEventDate()));
            ps.setString(2, event.getVenue());
            ps.setTime(3, java.sql.Time.valueOf(event.getEndTime()));
            ps.setTime(4, java.sql.Time.valueOf(event.getStartTime()));
            ps.setInt(5, event.getEventId());

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }

        return false;
    }
}

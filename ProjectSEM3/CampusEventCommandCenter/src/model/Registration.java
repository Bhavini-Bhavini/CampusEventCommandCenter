
package model;

import java.time.LocalDateTime;

public class Registration {

    private int registrationId;
    private String studentId;
    private int eventId;
    private LocalDateTime registrationTime;
    private String status;
    private boolean attended;

    public Registration(int registrationId,
                        String studentId,
                        int eventId,
                        LocalDateTime registrationTime,
                        String status,
                        boolean attended) {

        this.registrationId = registrationId;
        this.studentId = studentId;
        this.eventId = eventId;
        this.registrationTime = registrationTime;
        this.status = status;
        this.attended = attended;
    }

    public int getRegistrationId() {
        return registrationId;
    }

    public String getStudentId() {
        return studentId;
    }

    public int getEventId() {
        return eventId;
    }

    public LocalDateTime getRegistrationTime() {
        return registrationTime;
    }

    public String getStatus() {
        return status;
    }

    public boolean isAttended() {
        return attended;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setAttended(boolean attended) {
        this.attended = attended;
    }
    
    
}

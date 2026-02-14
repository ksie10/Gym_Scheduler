package memoranda;
import java.util.Collection;
import memoranda.date.CalendarDate;

/**
 * Student interface for martial arts gym scheduler.
 * Represents a student/member enrolled in the gym.
 */
public interface Student {
    String getID();

    String getName();
    void setName(String name);

    String getEmail();
    void setEmail(String email);

    String getPhone();
    void setPhone(String phone);

    String getCurrentBeltRank();
    void setCurrentBeltRank(String beltRank);

    CalendarDate getEnrollmentDate();
    void setEnrollmentDate(CalendarDate date);

    CalendarDate getBeltStartDate();
    void setBeltStartDate(CalendarDate date);

    int getTotalClassesAttended();
    void setTotalClassesAttended(int count);

    int getClassesAtCurrentBelt();
    void setClassesAtCurrentBelt(int count);

    boolean isEligibleForAdvancement();
    void setEligibleForAdvancement(boolean eligible);

    Collection getAttendanceRecords();

    Collection getBeltProgressionHistory();

    nu.xom.Element getContent();
}

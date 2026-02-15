package memoranda;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.Date;

import memoranda.date.CalendarDate;
import memoranda.scheduling.ClassLevel;
import memoranda.scheduling.Scheduler;

class BBPublicClassEnrollmentUS57Test {

    private static class StubStudent implements Student {
        private final String belt;
        StubStudent(String belt) { this.belt = belt; }

        @Override public String getCurrentBeltRank() { return belt; }

        // Unused methods (minimal stubs)
        @Override public String getID() { return "id"; }
        @Override public String getName() { return "name"; }
        @Override public void setName(String name) {}
        @Override public String getEmail() { return ""; }
        @Override public void setEmail(String email) {}
        @Override public String getPhone() { return ""; }
        @Override public void setPhone(String phone) {}
        @Override public void setCurrentBeltRank(String beltRank) {}
        @Override public CalendarDate getEnrollmentDate() { return null; }
        @Override public void setEnrollmentDate(CalendarDate date) {}
        @Override public CalendarDate getBeltStartDate() { return null; }
        @Override public void setBeltStartDate(CalendarDate date) {}
        @Override public int getTotalClassesAttended() { return 0; }
        @Override public void setTotalClassesAttended(int count) {}
        @Override public int getClassesAtCurrentBelt() { return 0; }
        @Override public void setClassesAtCurrentBelt(int count) {}
        @Override public boolean isEligibleForAdvancement() { return false; }
        @Override public void setEligibleForAdvancement(boolean eligible) {}
        @Override public java.util.Collection getAttendanceRecords() { return null; }
        @Override public java.util.Collection getBeltProgressionHistory() { return null; }
        @Override public nu.xom.Element getContent() { return null; }
    }

    @Test
    void bb_enrollAdvancedClass_purpleBeltRejectedAndNotStored() {
        Scheduler scheduler = new Scheduler();
        Student purple = new StubStudent("PURPLE");

        Date classTime = new Date(1700000000000L);

        boolean enrolled = scheduler.enrollStudentInPublicClass(purple, classTime, ClassLevel.ADVANCED);

        assertFalse(enrolled);
        assertFalse(scheduler.getEnrolledStudents(classTime).contains(purple));
    }
}


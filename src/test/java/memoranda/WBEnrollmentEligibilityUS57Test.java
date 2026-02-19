package memoranda;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import memoranda.date.CalendarDate;
import memoranda.scheduling.ClassLevel;

class WBEnrollmentEligibilityUS57Test {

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
    void wb_canEnrollInPublicClass_coversBeginnerAdvancedThresholdAndNullGuards() {
        Student purple = new StubStudent("PURPLE");
        Student blue = new StubStudent("BLUE");

        assertTrue(EligibilityService.canEnrollInPublicClass(purple, ClassLevel.BEGINNER));
        assertFalse(EligibilityService.canEnrollInPublicClass(purple, ClassLevel.ADVANCED));
        assertTrue(EligibilityService.canEnrollInPublicClass(blue, ClassLevel.ADVANCED));

        assertFalse(EligibilityService.canEnrollInPublicClass(null, ClassLevel.BEGINNER));
        assertFalse(EligibilityService.canEnrollInPublicClass(blue, null));
    }
}


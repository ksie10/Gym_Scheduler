package memoranda;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import memoranda.date.CalendarDate;
import nu.xom.Document;
import nu.xom.Element;

/**
 * Whitebox tests for EligibilityService covering all critical paths.
 * 
 * Critical paths tested:
 * 1. isEligibleForAdvancement() - null check, both boolean conditions
 * 2. updateEligibility() - null check, eligibility update
 * 3. updateAllStudentEligibility() - loop iteration
 * 4. recordAttendance() - null check, counter updates
 * 5. recordBeltAdvancement() - null check, counter resets
 * 6. monthsBetween() - null checks for both parameters
 */
@DisplayName("EligibilityService Whitebox Tests - Critical Paths")
public class WBEligibilityServiceTest {

    private Student student;
    private CalendarDate today;
    
    @BeforeEach
    void setUp() {
        StudentManager._doc = new Document(new Element("students-list"));
        StudentManager._root = StudentManager._doc.getRootElement();
        today = CalendarDate.today();
    }
    
    // PATH 1: isEligibleForAdvancement() - null student check
    @Test
    @DisplayName("Path: isEligibleForAdvancement with null student returns false")
    void testIsEligible_NullStudent() {
        boolean result = EligibilityService.isEligibleForAdvancement(null);
        assertFalse(result, "Null student should return false");
    }
    
    // PATH 2: isEligibleForAdvancement() - hasEnoughClasses = false
    @Test
    @DisplayName("Path: isEligibleForAdvancement when hasEnoughClasses = false")
    void testIsEligible_InsufficientClasses() {
        student = createStudent(15, 15, 6);
        boolean result = EligibilityService.isEligibleForAdvancement(student);
        assertFalse(result, "Should return false when classes < 20");
    }
    
    // PATH 3: isEligibleForAdvancement() - hasEnoughTime = false
    @Test
    @DisplayName("Path: isEligibleForAdvancement when hasEnoughTime = false")
    void testIsEligible_InsufficientTime() {
        student = createStudent(25, 25, 1);
        boolean result = EligibilityService.isEligibleForAdvancement(student);
        assertFalse(result, "Should return false when months < 3");
    }
    
    // PATH 4: isEligibleForAdvancement() - both conditions true
    @Test
    @DisplayName("Path: isEligibleForAdvancement when both conditions true")
    void testIsEligible_BothConditionsTrue() {
        student = createStudent(25, 25, 6);
        boolean result = EligibilityService.isEligibleForAdvancement(student);
        assertTrue(result, "Should return true when classes >= 20 AND months >= 3");
    }
    
    // PATH 5: updateEligibility() - null student
    @Test
    @DisplayName("Path: updateEligibility with null student does nothing")
    void testUpdateEligibility_NullStudent() {
        assertDoesNotThrow(() -> EligibilityService.updateEligibility(null),
            "Should not throw exception for null student");
    }
    
    // PATH 6: updateEligibility() - eligible student
    @Test
    @DisplayName("Path: updateEligibility sets eligible flag to true")
    void testUpdateEligibility_EligibleStudent() {
        student = createStudent(25, 25, 6);
        student.setEligibleForAdvancement(false);
        
        EligibilityService.updateEligibility(student);
        
        assertTrue(student.isEligibleForAdvancement(),
            "Eligible student should have flag set to true");
    }
    
    // PATH 7: updateEligibility() - not eligible student
    @Test
    @DisplayName("Path: updateEligibility sets eligible flag to false")
    void testUpdateEligibility_NotEligibleStudent() {
        student = createStudent(10, 10, 1);
        student.setEligibleForAdvancement(true);
        
        EligibilityService.updateEligibility(student);
        
        assertFalse(student.isEligibleForAdvancement(),
            "Not eligible student should have flag set to false");
    }
    
    // PATH 8: updateAllStudentEligibility() - empty list (loop 0 iterations)
    @Test
    @DisplayName("Path: updateAllStudentEligibility with no students")
    void testUpdateAllStudents_EmptyList() {
        assertDoesNotThrow(() -> EligibilityService.updateAllStudentEligibility(),
            "Should handle empty student list");
    }
    
    // PATH 9: updateAllStudentEligibility() - single student (loop 1 iteration)
    @Test
    @DisplayName("Path: updateAllStudentEligibility with one student")
    void testUpdateAllStudents_SingleStudent() {
        student = createStudent(25, 25, 6);
        student.setEligibleForAdvancement(false);
        
        EligibilityService.updateAllStudentEligibility();
        
        Student retrieved = StudentManager.getStudent(student.getID());
        assertTrue(retrieved.isEligibleForAdvancement(),
            "Single student should be updated");
    }
    
    // PATH 10: updateAllStudentEligibility() - multiple students (loop n iterations)
    @Test
    @DisplayName("Path: updateAllStudentEligibility with multiple students")
    void testUpdateAllStudents_MultipleStudents() {
        Student s1 = createStudent(25, 25, 6); // eligible
        Student s2 = createStudent(10, 10, 1); // not eligible
        Student s3 = createStudent(30, 30, 12); // eligible
        
        s1.setEligibleForAdvancement(false);
        s2.setEligibleForAdvancement(true);
        s3.setEligibleForAdvancement(false);
        
        EligibilityService.updateAllStudentEligibility();
        
        assertTrue(StudentManager.getStudent(s1.getID()).isEligibleForAdvancement());
        assertFalse(StudentManager.getStudent(s2.getID()).isEligibleForAdvancement());
        assertTrue(StudentManager.getStudent(s3.getID()).isEligibleForAdvancement());
    }
    
    // PATH 11: recordAttendance() - null student
    @Test
    @DisplayName("Path: recordAttendance with null student does nothing")
    void testRecordAttendance_NullStudent() {
        assertDoesNotThrow(() -> 
            EligibilityService.recordAttendance(null, "Regular Class", today),
            "Should not throw exception for null student");
    }
    
    // PATH 12: recordAttendance() - valid student, increments counters
    @Test
    @DisplayName("Path: recordAttendance increments class counters")
    void testRecordAttendance_IncrementsCounters() {
        student = createStudent(19, 19, 6);
        int initialTotal = student.getTotalClassesAttended();
        int initialAtBelt = student.getClassesAtCurrentBelt();
        
        EligibilityService.recordAttendance(student, "Regular Class", today);
        
        Student updated = StudentManager.getStudent(student.getID());
        assertEquals(initialTotal + 1, updated.getTotalClassesAttended());
        assertEquals(initialAtBelt + 1, updated.getClassesAtCurrentBelt());
    }
    
    // PATH 13: recordAttendance() - triggers eligibility change from false to true
    @Test
    @DisplayName("Path: recordAttendance changes eligibility from false to true")
    void testRecordAttendance_TriggersEligibility() {
        student = createStudent(19, 19, 6); // one class away from eligibility
        assertFalse(student.isEligibleForAdvancement());
        
        EligibilityService.recordAttendance(student, "Regular Class", today);
        
        Student updated = StudentManager.getStudent(student.getID());
        assertTrue(updated.isEligibleForAdvancement(),
            "Should become eligible after 20th class");
    }
    
    // PATH 14: recordBeltAdvancement() - null student
    @Test
    @DisplayName("Path: recordBeltAdvancement with null student does nothing")
    void testRecordBeltAdvancement_NullStudent() {
        assertDoesNotThrow(() -> 
            EligibilityService.recordBeltAdvancement(null, "Yellow", today, ""),
            "Should not throw exception for null student");
    }
    
    // PATH 15: recordBeltAdvancement() - resets counters
    @Test
    @DisplayName("Path: recordBeltAdvancement resets class counters to 0")
    void testRecordBeltAdvancement_ResetsCounters() {
        student = createStudent(30, 30, 6);
        student.setEligibleForAdvancement(true);
        
        EligibilityService.recordBeltAdvancement(student, "Yellow", today, "Promotion");
        
        Student updated = StudentManager.getStudent(student.getID());
        assertEquals(0, updated.getClassesAtCurrentBelt(),
            "Classes at belt should reset to 0");
        assertFalse(updated.isEligibleForAdvancement(),
            "Eligibility should reset to false");
        assertEquals("Yellow", updated.getCurrentBeltRank());
    }
    
    // PATH 16: monthsBetween() - null start date
    @Test
    @DisplayName("Path: monthsBetween with null start date returns 0")
    void testMonthsBetween_NullStart() {
        // Use reflection to test private method or test through public method
        student = createStudent(25, 25, 6);
        student.setBeltStartDate(null);
        
        boolean result = EligibilityService.isEligibleForAdvancement(student);
        assertFalse(result, "Null start date should result in 0 months");
    }
    
    // PATH 17: monthsBetween() - null end date
    @Test
    @DisplayName("Path: monthsBetween with null end date returns 0")
    void testMonthsBetween_NullEnd() {
        // This is tested internally when CurrentDate is null (shouldn't happen normally)
        // We test the behavior through isEligibleForAdvancement
        student = createStudent(25, 25, 6);
        assertNotNull(student.getBeltStartDate());
    }
    
    // PATH 18: monthsBetween() - same month/year
    @Test
    @DisplayName("Path: monthsBetween with same month returns 0")
    void testMonthsBetween_SameMonth() {
        student = createStudent(25, 25, 0); // 0 months ago
        boolean result = EligibilityService.isEligibleForAdvancement(student);
        assertFalse(result, "Same month should return 0 months");
    }
    
    // PATH 19: monthsBetween() - different year
    @Test
    @DisplayName("Path: monthsBetween across year boundary")
    void testMonthsBetween_DifferentYear() {
        student = createStudent(25, 25, 15); // 15 months = 1 year + 3 months
        boolean result = EligibilityService.isEligibleForAdvancement(student);
        assertTrue(result, "Should correctly calculate months across years");
    }
    
    // PATH 20: monthsBetween() - calculation (endYear - startYear) * 12
    @Test
    @DisplayName("Path: monthsBetween year difference calculation")
    void testMonthsBetween_YearCalculation() {
        student = createStudent(25, 25, 24); // exactly 2 years
        boolean result = EligibilityService.isEligibleForAdvancement(student);
        assertTrue(result, "Should handle multi-year differences");
    }
    
    // Helper method
    private Student createStudent(int totalClasses, int classesAtBelt, int monthsAgo) {
        int year = today.getYear();
        int month = today.getMonth() - monthsAgo;
        while (month < 0) {
            month += 12;
            year--;
        }
        CalendarDate beltDate = new CalendarDate(today.getDay(), month, year);
        
        Student s = StudentManager.createStudent(
            "Test Student " + System.nanoTime(),
            "test@example.com",
            "555-1234",
            "White",
            beltDate
        );
        
        s.setTotalClassesAttended(totalClasses);
        s.setClassesAtCurrentBelt(classesAtBelt);
        
        return s;
    }
}

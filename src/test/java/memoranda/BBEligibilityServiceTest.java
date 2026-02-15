package memoranda;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import memoranda.date.CalendarDate;
import nu.xom.Document;
import nu.xom.Element;

/**
 * Blackbox tests for EligibilityService using Equivalence Partitioning.
 *
 * Equivalence Classes for isEligible():
 * 1. Classes attended: [0-19] (invalid), [20-∞] (valid)
 * 2. Months at current belt: [0-2] (invalid), [3-∞] (valid)
 *
 * Combined partitions:
 * - Both invalid (classes < 20 AND months < 3)
 * - Classes invalid, months valid (classes < 20 AND months ≥ 3)
 * - Classes valid, months invalid (classes ≥ 20 AND months < 3)
 * - Both valid (classes ≥ 20 AND months ≥ 3)
 */
@DisplayName("EligibilityService Blackbox Tests")
public class BBEligibilityServiceTest {

    private Student student;
    private CalendarDate today;

    @BeforeEach
    void setUp() {
        // Initialize StudentManager with empty document
        StudentManager._doc = new Document(new Element("students-list"));
        StudentManager._root = StudentManager._doc.getRootElement();

        today = CalendarDate.today();
    }

    private Student createStudent(int totalClasses, int classesAtBelt, int monthsAgo) {
        // Create date in the past by calculating year and month
        int year = today.getYear();
        int month = today.getMonth() - monthsAgo;
        while (month < 0) {
            month += 12;
            year--;
        }
        CalendarDate beltDate = new CalendarDate(today.getDay(), month, year);

        Student s = StudentManager.createStudent(
                "Test Student",
                "test@example.com",
                "555-1234",
                "White",
                beltDate
        );

        // Set total classes and classes at current belt
        s.setTotalClassesAttended(totalClasses);
        s.setClassesAtCurrentBelt(classesAtBelt);

        return s;
    }

    // Partition 1: Both invalid (classes < 20 AND months < 3)
    @Test
    @DisplayName("Partition 1: Not eligible - classes below threshold (0 classes, 0 months)")
    void testNotEligible_BothInvalid_ZeroClasses() {
        student = createStudent(0, 0, 0);
        assertFalse(EligibilityService.isEligibleForAdvancement(student),
                "Student with 0 classes and 0 months should not be eligible");
    }

    @Test
    @DisplayName("Partition 1: Not eligible - classes below threshold (10 classes, 1 month)")
    void testNotEligible_BothInvalid_MidRange() {
        student = createStudent(10, 10, 1);
        assertFalse(EligibilityService.isEligibleForAdvancement(student),
                "Student with 10 classes and 1 month should not be eligible");
    }

    @Test
    @DisplayName("Partition 1: Not eligible - boundary (19 classes, 2 months)")
    void testNotEligible_BothInvalid_Boundary() {
        student = createStudent(19, 19, 2);
        assertFalse(EligibilityService.isEligibleForAdvancement(student),
                "Student with 19 classes and 2 months should not be eligible");
    }

    // Partition 2: Classes invalid, months valid (classes < 20 AND months ≥ 3)
    @Test
    @DisplayName("Partition 2: Not eligible - insufficient classes (0 classes, 3 months)")
    void testNotEligible_InsufficientClasses_MinMonths() {
        student = createStudent(0, 0, 3);
        assertFalse(EligibilityService.isEligibleForAdvancement(student),
                "Student with 0 classes and 3 months should not be eligible");
    }

    @Test
    @DisplayName("Partition 2: Not eligible - insufficient classes (15 classes, 6 months)")
    void testNotEligible_InsufficientClasses_MidMonths() {
        student = createStudent(15, 15, 6);
        assertFalse(EligibilityService.isEligibleForAdvancement(student),
                "Student with 15 classes and 6 months should not be eligible");
    }

    @Test
    @DisplayName("Partition 2: Not eligible - boundary (19 classes, 12 months)")
    void testNotEligible_InsufficientClasses_Boundary() {
        student = createStudent(19, 19, 12);
        assertFalse(EligibilityService.isEligibleForAdvancement(student),
                "Student with 19 classes and 12 months should not be eligible");
    }

    // Partition 3: Classes valid, months invalid (classes ≥ 20 AND months < 3)
    @Test
    @DisplayName("Partition 3: Not eligible - insufficient time at belt (20 classes, 0 months)")
    void testNotEligible_InsufficientTime_MinClasses() {
        student = createStudent(20, 20, 0);
        assertFalse(EligibilityService.isEligibleForAdvancement(student),
                "Student with 20 classes and 0 months should not be eligible");
    }

    @Test
    @DisplayName("Partition 3: Not eligible - insufficient time at belt (30 classes, 1 month)")
    void testNotEligible_InsufficientTime_MidClasses() {
        student = createStudent(30, 30, 1);
        assertFalse(EligibilityService.isEligibleForAdvancement(student),
                "Student with 30 classes and 1 month should not be eligible");
    }

    @Test
    @DisplayName("Partition 3: Not eligible - boundary (50 classes, 2 months)")
    void testNotEligible_InsufficientTime_Boundary() {
        student = createStudent(50, 50, 2);
        assertFalse(EligibilityService.isEligibleForAdvancement(student),
                "Student with 50 classes and 2 months should not be eligible");
    }

    // Partition 4: Both valid (classes ≥ 20 AND months ≥ 3)
    @Test
    @DisplayName("Partition 4: Eligible - minimum requirements (20 classes, 3 months)")
    void testEligible_MinimumRequirements() {
        student = createStudent(20, 20, 3);
        assertTrue(EligibilityService.isEligibleForAdvancement(student),
                "Student with 20 classes and 3 months should be eligible");
    }

    @Test
    @DisplayName("Partition 4: Eligible - mid range (30 classes, 6 months)")
    void testEligible_MidRange() {
        student = createStudent(30, 30, 6);
        assertTrue(EligibilityService.isEligibleForAdvancement(student),
                "Student with 30 classes and 6 months should be eligible");
    }

    @Test
    @DisplayName("Partition 4: Eligible - high values (100 classes, 24 months)")
    void testEligible_HighValues() {
        student = createStudent(100, 100, 24);
        assertTrue(EligibilityService.isEligibleForAdvancement(student),
                "Student with 100 classes and 24 months should be eligible");
    }

    // Boundary value tests
    @Test
    @DisplayName("Boundary: Just below class threshold (19 classes, 3 months)")
    void testBoundary_JustBelowClassThreshold() {
        student = createStudent(19, 19, 3);
        assertFalse(EligibilityService.isEligibleForAdvancement(student),
                "Student with 19 classes (just below threshold) should not be eligible");
    }

    @Test
    @DisplayName("Boundary: At class threshold (20 classes, 3 months)")
    void testBoundary_AtClassThreshold() {
        student = createStudent(20, 20, 3);
        assertTrue(EligibilityService.isEligibleForAdvancement(student),
                "Student with 20 classes (at threshold) should be eligible");
    }

    @Test
    @DisplayName("Boundary: Just above class threshold (21 classes, 3 months)")
    void testBoundary_JustAboveClassThreshold() {
        student = createStudent(21, 21, 3);
        assertTrue(EligibilityService.isEligibleForAdvancement(student),
                "Student with 21 classes (just above threshold) should be eligible");
    }

    @Test
    @DisplayName("Boundary: Just below time threshold (20 classes, 2 months)")
    void testBoundary_JustBelowTimeThreshold() {
        student = createStudent(20, 20, 2);
        assertFalse(EligibilityService.isEligibleForAdvancement(student),
                "Student with 2 months (just below threshold) should not be eligible");
    }

    @Test
    @DisplayName("Boundary: At time threshold (20 classes, 3 months)")
    void testBoundary_AtTimeThreshold() {
        student = createStudent(20, 20, 3);
        assertTrue(EligibilityService.isEligibleForAdvancement(student),
                "Student with 3 months (at threshold) should be eligible");
    }

    @Test
    @DisplayName("Boundary: Just above time threshold (20 classes, 4 months)")
    void testBoundary_JustAboveTimeThreshold() {
        student = createStudent(20, 20, 4);
        assertTrue(EligibilityService.isEligibleForAdvancement(student),
                "Student with 4 months (just above threshold) should be eligible");
    }

    // Edge cases
    @Test
    @DisplayName("Edge: Total classes > classes at belt (100 total, 15 at belt, 6 months)")
    void testEdge_TotalClassesGreaterThanBeltClasses() {
        student = createStudent(100, 15, 6);
        assertFalse(EligibilityService.isEligibleForAdvancement(student),
                "Eligibility should be based on classes at current belt, not total");
    }

    @Test
    @DisplayName("Edge: Exactly at both boundaries (20 classes, 3 months)")
    void testEdge_ExactlyAtBothBoundaries() {
        student = createStudent(20, 20, 3);
        assertTrue(EligibilityService.isEligibleForAdvancement(student),
                "Student exactly at both thresholds should be eligible");
    }
}

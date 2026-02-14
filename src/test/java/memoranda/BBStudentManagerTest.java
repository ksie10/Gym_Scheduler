package memoranda;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Vector;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import memoranda.date.CalendarDate;
import nu.xom.Document;
import nu.xom.Element;

/**
 * Blackbox tests for StudentManager using Equivalence Partitioning.
 *
 * Equivalence Classes:
 * 1. Student name: null, empty, valid non-empty
 * 2. Student email: null, empty, valid
 * 3. Student phone: null, empty, valid
 * 4. Belt rank: null, empty, valid
 * 5. Belt date: null, past, today, future
 * 6. Student ID: non-existent, existing
 */
@DisplayName("StudentManager Blackbox Tests")
public class BBStudentManagerTest {

    @BeforeEach
    void setUp() {
        // Initialize with empty document
        StudentManager._doc = new Document(new Element("students-list"));
        StudentManager._root = StudentManager._doc.getRootElement();
    }

    // CREATE STUDENT TESTS - Valid partitions
    @Test
    @DisplayName("Create: Valid student with all fields")
    void testCreateStudent_ValidAllFields() {
        CalendarDate date = CalendarDate.today();
        Student student = StudentManager.createStudent(
                "John Doe",
                "john@example.com",
                "555-1234",
                "White",
                date
        );

        assertNotNull(student, "Student should be created");
        assertEquals("John Doe", student.getName());
        assertEquals("john@example.com", student.getEmail());
        assertEquals("555-1234", student.getPhone());
        assertEquals("White", student.getCurrentBeltRank());
    }

    @Test
    @DisplayName("Create: Valid student with minimal data (empty optional fields)")
    void testCreateStudent_ValidMinimalData() {
        CalendarDate date = CalendarDate.today();
        Student student = StudentManager.createStudent(
                "Jane Smith",
                "",
                "",
                "Blue",
                date
        );

        assertNotNull(student, "Student should be created with minimal data");
        assertEquals("Jane Smith", student.getName());
        assertEquals("", student.getEmail());
        assertEquals("", student.getPhone());
    }

    @Test
    @DisplayName("Create: Valid student with past belt date")
    void testCreateStudent_PastBeltDate() {
        CalendarDate today = CalendarDate.today();
        int year = today.getYear();
        int month = today.getMonth() - 6;
        if (month < 0) {
            month += 12;
            year--;
        }
        CalendarDate pastDate = new CalendarDate(today.getDay(), month, year);

        Student student = StudentManager.createStudent(
                "Test Student",
                "test@test.com",
                "555-0000",
                "Yellow",
                pastDate
        );

        assertNotNull(student, "Student should be created with past date");
    }

    @Test
    @DisplayName("Create: Valid student with today's belt date")
    void testCreateStudent_TodayBeltDate() {
        Student student = StudentManager.createStudent(
                "New Student",
                "new@test.com",
                "555-9999",
                "White",
                CalendarDate.today()
        );

        assertNotNull(student, "Student should be created with today's date");
    }

    // GET STUDENT TESTS - Equivalence partitions
    @Test
    @DisplayName("Get: Existing student by valid ID")
    void testGetStudent_ExistingStudent() {
        CalendarDate date = CalendarDate.today();
        Student created = StudentManager.createStudent(
                "Alice Cooper",
                "alice@example.com",
                "555-5555",
                "Green",
                date
        );

        String id = created.getID();
        Student retrieved = StudentManager.getStudent(id);

        assertNotNull(retrieved, "Should retrieve existing student");
        assertEquals(id, retrieved.getID());
        assertEquals("Alice Cooper", retrieved.getName());
    }

    @Test
    @DisplayName("Get: Non-existent student ID")
    void testGetStudent_NonExistentStudent() {
        Student retrieved = StudentManager.getStudent("non-existent-id-12345");

        assertNull(retrieved, "Should return null for non-existent student");
    }

    @Test
    @DisplayName("Get: Empty string ID")
    void testGetStudent_EmptyID() {
        Student retrieved = StudentManager.getStudent("");

        assertNull(retrieved, "Should return null for empty ID");
    }

    // GET ALL STUDENTS TESTS
    @Test
    @DisplayName("GetAll: Empty student list")
    void testGetAllStudents_EmptyList() {
        Vector students = StudentManager.getAllStudents();

        assertNotNull(students, "Should return non-null vector");
        assertEquals(0, students.size(), "Should return empty vector when no students");
    }

    @Test
    @DisplayName("GetAll: Single student")
    void testGetAllStudents_SingleStudent() {
        StudentManager.createStudent(
                "Only Student",
                "only@test.com",
                "555-0001",
                "Orange",
                CalendarDate.today()
        );

        Vector students = StudentManager.getAllStudents();

        assertEquals(1, students.size(), "Should return 1 student");
    }

    @Test
    @DisplayName("GetAll: Multiple students")
    void testGetAllStudents_MultipleStudents() {
        CalendarDate date = CalendarDate.today();

        StudentManager.createStudent("Student 1", "s1@test.com", "111", "White", date);
        StudentManager.createStudent("Student 2", "s2@test.com", "222", "Yellow", date);
        StudentManager.createStudent("Student 3", "s3@test.com", "333", "Green", date);

        Vector students = StudentManager.getAllStudents();

        assertEquals(3, students.size(), "Should return all 3 students");
    }

    // REMOVE STUDENT TESTS
    @Test
    @DisplayName("Remove: Existing student")
    void testRemoveStudent_ExistingStudent() {
        Student student = StudentManager.createStudent(
                "To Remove",
                "remove@test.com",
                "555-1111",
                "Purple",
                CalendarDate.today()
        );

        String id = student.getID();
        StudentManager.removeStudent(id);

        Student retrieved = StudentManager.getStudent(id);
        assertNull(retrieved, "Student should be removed");
    }

    @Test
    @DisplayName("Remove: Non-existent student")
    void testRemoveStudent_NonExistentStudent() {
        int initialCount = StudentManager.getAllStudents().size();

        StudentManager.removeStudent("non-existent-id-99999");

        int finalCount = StudentManager.getAllStudents().size();
        assertEquals(initialCount, finalCount, "Count should not change when removing non-existent student");
    }

    // UPDATE STUDENT TESTS
    @Test
    @DisplayName("Update: Existing student with valid data")
    void testUpdateStudent_ValidData() {
        Student student = StudentManager.createStudent(
                "Original Name",
                "original@test.com",
                "555-0000",
                "White",
                CalendarDate.today()
        );

        String id = student.getID();

        // Update student fields
        student.setName("Updated Name");
        student.setEmail("updated@test.com");
        student.setPhone("555-9999");
        student.setCurrentBeltRank("Black");
        StudentManager.updateStudent(student);

        Student updated = StudentManager.getStudent(id);
        assertEquals("Updated Name", updated.getName());
        assertEquals("updated@test.com", updated.getEmail());
        assertEquals("555-9999", updated.getPhone());
        assertEquals("Black", updated.getCurrentBeltRank());
    }

    @Test
    @DisplayName("Update: Non-existent student")
    void testUpdateStudent_NonExistentStudent() {
        int initialCount = StudentManager.getAllStudents().size();

        // Updating null or non-existent student should not crash
        StudentManager.updateStudent(null);

        int finalCount = StudentManager.getAllStudents().size();
        assertEquals(initialCount, finalCount, "Count should not change when updating non-existent student");
    }

    // GET COUNT TESTS
    @Test
    @DisplayName("Count: Zero students")
    void testGetAllStudentsCount_Zero() {
        assertEquals(0, StudentManager.getAllStudentsCount(), "Count should be 0 for empty list");
    }

    @Test
    @DisplayName("Count: Multiple students")
    void testGetAllStudentsCount_Multiple() {
        CalendarDate date = CalendarDate.today();
        StudentManager.createStudent("S1", "s1@test.com", "111", "White", date);
        StudentManager.createStudent("S2", "s2@test.com", "222", "Yellow", date);
        StudentManager.createStudent("S3", "s3@test.com", "333", "Green", date);
        StudentManager.createStudent("S4", "s4@test.com", "444", "Blue", date);

        assertEquals(4, StudentManager.getAllStudentsCount(), "Count should be 4");
    }

    // BOUNDARY TESTS
    @Test
    @DisplayName("Boundary: Very long name (255 characters)")
    void testBoundary_VeryLongName() {
        String longName = "A".repeat(255);
        Student student = StudentManager.createStudent(
                longName,
                "long@test.com",
                "555-1234",
                "White",
                CalendarDate.today()
        );

        assertNotNull(student, "Should handle very long names");
        assertEquals(longName, student.getName());
    }

    @Test
    @DisplayName("Boundary: Special characters in name")
    void testBoundary_SpecialCharactersInName() {
        Student student = StudentManager.createStudent(
                "O'Brien-Smith III",
                "obrien@test.com",
                "555-1234",
                "White",
                CalendarDate.today()
        );

        assertNotNull(student, "Should handle special characters in name");
        assertEquals("O'Brien-Smith III", student.getName());
    }
}

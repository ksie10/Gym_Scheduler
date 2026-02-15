package memoranda;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Collection;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import memoranda.date.CalendarDate;
import nu.xom.Attribute;
import nu.xom.Document;
import nu.xom.Element;

/**
 * Whitebox tests for StudentImpl covering all critical paths.
 * 
 * Critical paths tested:
 * 1. Getter methods - null attribute check
 * 2. setAttr() - attribute exists vs doesn't exist
 * 3. getAttendanceRecords() - loop 0, 1, n iterations
 * 4. getBeltProgressionHistory() - loop 0, 1, n iterations
 * 5. equals() - instanceof check, ID comparison
 */
@DisplayName("StudentImpl Whitebox Tests - Critical Paths")
public class WBStudentImplTest {

    private Element element;
    private StudentImpl student;
    
    @BeforeEach
    void setUp() {
        StudentManager._doc = new Document(new Element("students-list"));
        StudentManager._root = StudentManager._doc.getRootElement();
        
        element = new Element("student");
        element.addAttribute(new Attribute("id", "test-id-123"));
        student = new StudentImpl(element);
    }
    
    // PATH 1: getName() - attribute is null
    @Test
    @DisplayName("Path: getName when attribute is null returns empty string")
    void testGetName_NullAttribute() {
        String name = student.getName();
        assertEquals("", name, "Should return empty string when attribute is null");
    }
    
    // PATH 2: getName() - attribute exists
    @Test
    @DisplayName("Path: getName when attribute exists returns value")
    void testGetName_AttributeExists() {
        element.addAttribute(new Attribute("name", "John Doe"));
        String name = student.getName();
        assertEquals("John Doe", name);
    }
    
    // PATH 3: getEmail() - attribute is null
    @Test
    @DisplayName("Path: getEmail when attribute is null returns empty string")
    void testGetEmail_NullAttribute() {
        String email = student.getEmail();
        assertEquals("", email);
    }
    
    // PATH 4: getEmail() - attribute exists
    @Test
    @DisplayName("Path: getEmail when attribute exists returns value")
    void testGetEmail_AttributeExists() {
        element.addAttribute(new Attribute("email", "john@example.com"));
        String email = student.getEmail();
        assertEquals("john@example.com", email);
    }
    
    // PATH 5: getPhone() - attribute is null
    @Test
    @DisplayName("Path: getPhone when attribute is null returns empty string")
    void testGetPhone_NullAttribute() {
        String phone = student.getPhone();
        assertEquals("", phone);
    }
    
    // PATH 6: getPhone() - attribute exists
    @Test
    @DisplayName("Path: getPhone when attribute exists returns value")
    void testGetPhone_AttributeExists() {
        element.addAttribute(new Attribute("phone", "555-1234"));
        String phone = student.getPhone();
        assertEquals("555-1234", phone);
    }
    
    // PATH 7: setAttr() - attribute is null (adds new attribute)
    @Test
    @DisplayName("Path: setAttr when attribute doesn't exist adds it")
    void testSetAttr_AttributeDoesNotExist() {
        student.setName("Jane Smith");
        assertEquals("Jane Smith", student.getName());
        assertNotNull(element.getAttribute("name"));
    }
    
    // PATH 8: setAttr() - attribute exists (updates existing attribute)
    @Test
    @DisplayName("Path: setAttr when attribute exists updates it")
    void testSetAttr_AttributeExists() {
        element.addAttribute(new Attribute("name", "Original Name"));
        student.setName("Updated Name");
        
        assertEquals("Updated Name", student.getName());
        assertEquals(1, countAttributes(element, "name"),
            "Should not create duplicate attributes");
    }
    
    // PATH 9: setAttr() - multiple updates to same attribute
    @Test
    @DisplayName("Path: setAttr multiple updates to same attribute")
    void testSetAttr_MultipleUpdates() {
        student.setEmail("first@test.com");
        student.setEmail("second@test.com");
        student.setEmail("third@test.com");
        
        assertEquals("third@test.com", student.getEmail());
        assertEquals(1, countAttributes(element, "email"));
    }
    
    // PATH 10: getAttendanceRecords() - 0 records (loop 0 iterations)
    @Test
    @DisplayName("Path: getAttendanceRecords with no records")
    void testGetAttendanceRecords_EmptyList() {
        Collection records = student.getAttendanceRecords();
        
        assertNotNull(records);
        assertEquals(0, records.size());
    }
    
    // PATH 11: getAttendanceRecords() - 1 record (loop 1 iteration)
    @Test
    @DisplayName("Path: getAttendanceRecords with single record")
    void testGetAttendanceRecords_SingleRecord() {
        Element record = new Element("attendanceRecord");
        element.appendChild(record);
        
        Collection records = student.getAttendanceRecords();
        
        assertEquals(1, records.size());
    }
    
    // PATH 12: getAttendanceRecords() - n records (loop n iterations)
    @Test
    @DisplayName("Path: getAttendanceRecords with multiple records")
    void testGetAttendanceRecords_MultipleRecords() {
        element.appendChild(new Element("attendanceRecord"));
        element.appendChild(new Element("attendanceRecord"));
        element.appendChild(new Element("attendanceRecord"));
        
        Collection records = student.getAttendanceRecords();
        
        assertEquals(3, records.size());
    }
    
    // PATH 13: getBeltProgressionHistory() - 0 records (loop 0 iterations)
    @Test
    @DisplayName("Path: getBeltProgressionHistory with no history")
    void testGetBeltProgressionHistory_EmptyList() {
        Collection history = student.getBeltProgressionHistory();
        
        assertNotNull(history);
        assertEquals(0, history.size());
    }
    
    // PATH 14: getBeltProgressionHistory() - 1 record (loop 1 iteration)
    @Test
    @DisplayName("Path: getBeltProgressionHistory with single entry")
    void testGetBeltProgressionHistory_SingleEntry() {
        Element progression = new Element("beltProgression");
        element.appendChild(progression);
        
        Collection history = student.getBeltProgressionHistory();
        
        assertEquals(1, history.size());
    }
    
    // PATH 15: getBeltProgressionHistory() - n records (loop n iterations)
    @Test
    @DisplayName("Path: getBeltProgressionHistory with multiple entries")
    void testGetBeltProgressionHistory_MultipleEntries() {
        element.appendChild(new Element("beltProgression"));
        element.appendChild(new Element("beltProgression"));
        element.appendChild(new Element("beltProgression"));
        element.appendChild(new Element("beltProgression"));
        
        Collection history = student.getBeltProgressionHistory();
        
        assertEquals(4, history.size());
    }
    
    // PATH 16: equals() - object is not Student instance
    @Test
    @DisplayName("Path: equals when object is not a Student")
    void testEquals_NotStudentInstance() {
        boolean result = student.equals("not a student");
        assertFalse(result);
    }
    
    // PATH 17: equals() - object is null
    @Test
    @DisplayName("Path: equals when object is null")
    void testEquals_NullObject() {
        boolean result = student.equals(null);
        assertFalse(result);
    }
    
    // PATH 18: equals() - same ID
    @Test
    @DisplayName("Path: equals when IDs match")
    void testEquals_SameId() {
        Element element2 = new Element("student");
        element2.addAttribute(new Attribute("id", "test-id-123"));
        Student student2 = new StudentImpl(element2);
        
        boolean result = student.equals(student2);
        assertTrue(result);
    }
    
    // PATH 19: equals() - different ID
    @Test
    @DisplayName("Path: equals when IDs differ")
    void testEquals_DifferentId() {
        Element element2 = new Element("student");
        element2.addAttribute(new Attribute("id", "different-id"));
        Student student2 = new StudentImpl(element2);
        
        boolean result = student.equals(student2);
        assertFalse(result);
    }
    
    // PATH 20: equals() - same object reference
    @Test
    @DisplayName("Path: equals with same object reference")
    void testEquals_SameReference() {
        boolean result = student.equals(student);
        assertTrue(result);
    }
    
    // PATH 21: toString() returns name
    @Test
    @DisplayName("Path: toString returns student name")
    void testToString_ReturnsName() {
        student.setName("Test Student");
        String result = student.toString();
        assertEquals("Test Student", result);
    }
    
    // PATH 22: All setters modify attributes correctly
    @Test
    @DisplayName("Path: All setters work through setAttr")
    void testAllSetters_ModifyAttributes() {
        student.setName("John");
        student.setEmail("john@test.com");
        student.setPhone("555-1111");
        student.setCurrentBeltRank("Yellow");
        student.setTotalClassesAttended(50);
        student.setClassesAtCurrentBelt(25);
        student.setEligibleForAdvancement(true);
        
        assertEquals("John", student.getName());
        assertEquals("john@test.com", student.getEmail());
        assertEquals("555-1111", student.getPhone());
        assertEquals("Yellow", student.getCurrentBeltRank());
        assertEquals(50, student.getTotalClassesAttended());
        assertEquals(25, student.getClassesAtCurrentBelt());
        assertTrue(student.isEligibleForAdvancement());
    }
    
    // PATH 23: Date setters and getters
    @Test
    @DisplayName("Path: Date setters store and retrieve correctly")
    void testDateSettersGetters() {
        CalendarDate enrollDate = new CalendarDate(15, 5, 2023);
        CalendarDate beltDate = new CalendarDate(1, 8, 2024);
        
        student.setEnrollmentDate(enrollDate);
        student.setBeltStartDate(beltDate);
        
        assertNotNull(student.getEnrollmentDate());
        assertNotNull(student.getBeltStartDate());
    }
    
    // Helper method
    private int countAttributes(Element elem, String attrName) {
        int count = 0;
        for (int i = 0; i < elem.getAttributeCount(); i++) {
            if (elem.getAttribute(i).getLocalName().equals(attrName)) {
                count++;
            }
        }
        return count;
    }
}

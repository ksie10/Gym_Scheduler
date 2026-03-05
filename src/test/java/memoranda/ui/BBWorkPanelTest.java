package memoranda.ui;

import memoranda.scheduling.Scheduler;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.SwingUtilities;
import java.awt.Color;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Blackbox unit tests for WorkPanel - Students Panel Integration
 */
public class BBWorkPanelTest {
    
    private WorkPanel workPanel;
    private static final Color OLIVE_COLOR = new Color(0x72, 0xa1, 0x14);
    private static final Color SILVER_COLOR = new Color(0xb8, 0xb8, 0xb8);
    
    @BeforeEach
    public void setUp() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            workPanel = new WorkPanel(new Scheduler());
        });
    }
    
    @AfterEach
    public void tearDown() {
        workPanel = null;
    }
    
    /**
     * Test 1: Verify Students button exists and is visible
     * Blackbox: User should see a Students button in the toolbar
     */
    @Test
    public void testStudentsButtonExists() {
        assertNotNull(workPanel.studentsB, "Students button should exist");
        assertTrue(workPanel.studentsB.isVisible(), "Students button should be visible");
        assertTrue(workPanel.studentsB.isEnabled(), "Students button should be enabled");
    }
    
    /**
     * Test 2: Verify Students button has correct text label
     * Blackbox: User should see "Students" label on the button
     */
    @Test
    public void testStudentsButtonLabel() {
        assertEquals("Students", workPanel.studentsB.getText(), 
            "Students button should display 'Students' text");
    }
    
    /**
     * Test 3: Verify clicking Students button changes its state
     * Blackbox: User should see visual feedback when clicking the button
     */
    @Test
    public void testStudentsButtonClickChangesState() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            workPanel.studentsB.doClick();
        });
        
        assertTrue(workPanel.studentsB.isOpaque(), 
            "Students button should be opaque (selected) after clicking");
    }
    
    /**
     * Test 4: Verify Students button has correct background color when selected
     * Blackbox: User should see olive background color when Students is selected
     */
    @Test
    public void testStudentsButtonSelectedBackgroundColor() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            workPanel.studentsB.doClick();
        });
        
        assertEquals(OLIVE_COLOR, workPanel.studentsB.getBackground(),
            "Selected Students button should have olive background color");
    }
    
    /**
     * Test 5: Verify Students button has correct text color when selected
     * Blackbox: User should see white text when Students is selected
     */
    @Test
    public void testStudentsButtonSelectedTextColor() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            workPanel.studentsB.doClick();
        });
        
        assertEquals(Color.WHITE, workPanel.studentsB.getForeground(),
            "Selected Students button should have white text color");
    }
    
    /**
     * Test 6: Verify only one button is selected at a time
     * Blackbox: User should see only Students button selected after clicking it
     */
    @Test
    public void testExclusiveSelection() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            workPanel.studentsB.doClick();
        });
        
        assertTrue(workPanel.studentsB.isOpaque(), 
            "Students button should be selected");
        assertFalse(workPanel.agendaB.isOpaque(), 
            "Agenda button should not be selected");
        assertFalse(workPanel.eventsB.isOpaque(), 
            "Events button should not be selected");
        assertFalse(workPanel.tasksB.isOpaque(), 
            "Tasks button should not be selected");
        assertFalse(workPanel.notesB.isOpaque(), 
            "Notes button should not be selected");
        assertFalse(workPanel.filesB.isOpaque(), 
            "Files button should not be selected");
    }
    
    /**
     * Test 7: Verify previously selected button is deselected
     * Blackbox: User should see Agenda button deselected when Students is clicked
     */
    @Test
    public void testPreviousButtonDeselected() throws Exception {
        assertTrue(workPanel.agendaB.isOpaque(), 
            "Agenda should initially be selected");
        
        SwingUtilities.invokeAndWait(() -> {
            workPanel.studentsB.doClick();
        });
        
        assertFalse(workPanel.agendaB.isOpaque(), 
            "Agenda button should be deselected after Students is clicked");
        assertEquals(SILVER_COLOR, workPanel.agendaB.getBackground(),
            "Deselected button should have silver background");
    }
    
    /**
     * Test 8: Verify Students button can be clicked multiple times
     * Blackbox: User should be able to click Students button repeatedly without errors
     */
    @Test
    public void testMultipleClicks() {
        assertDoesNotThrow(() -> {
            SwingUtilities.invokeAndWait(() -> {
                workPanel.studentsB.doClick();
                workPanel.studentsB.doClick();
                workPanel.studentsB.doClick();
            });
        }, "Multiple clicks on Students button should not cause errors");
    }
    
    /**
     * Test 9: Verify panel switching works correctly
     * Blackbox: User should be able to navigate between different panels
     */
    @Test
    public void testPanelSwitching() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            workPanel.studentsB.doClick();
        });
        assertTrue(workPanel.studentsB.isOpaque(), "Students should be selected");
        
        SwingUtilities.invokeAndWait(() -> {
            workPanel.tasksB.doClick();
        });
        assertTrue(workPanel.tasksB.isOpaque(), "Tasks should be selected");
        assertFalse(workPanel.studentsB.isOpaque(), "Students should be deselected");
        
        SwingUtilities.invokeAndWait(() -> {
            workPanel.studentsB.doClick();
        });
        assertTrue(workPanel.studentsB.isOpaque(), "Students should be selected again");
        assertFalse(workPanel.tasksB.isOpaque(), "Tasks should be deselected");
    }
    
    /**
     * Test 10: Verify all navigation buttons exist
     * Blackbox: User should see all expected navigation buttons
     */
    @Test
    public void testAllNavigationButtonsExist() {
        assertNotNull(workPanel.agendaB, "Agenda button should exist");
        assertNotNull(workPanel.eventsB, "Events button should exist");
        assertNotNull(workPanel.tasksB, "Tasks button should exist");
        assertNotNull(workPanel.notesB, "Notes button should exist");
        assertNotNull(workPanel.filesB, "Resources button should exist");
        assertNotNull(workPanel.studentsB, "Students button should exist");
        
        assertTrue(workPanel.agendaB.isVisible(), "Agenda button should be visible");
        assertTrue(workPanel.eventsB.isVisible(), "Events button should be visible");
        assertTrue(workPanel.tasksB.isVisible(), "Tasks button should be visible");
        assertTrue(workPanel.notesB.isVisible(), "Notes button should be visible");
        assertTrue(workPanel.filesB.isVisible(), "Resources button should be visible");
        assertTrue(workPanel.studentsB.isVisible(), "Students button should be visible");
    }
}

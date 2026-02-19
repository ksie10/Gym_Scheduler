package memoranda;

import memoranda.date.CalendarDate;
import memoranda.date.CurrentDate;
import memoranda.belt.BeltRank;
import memoranda.scheduling.ClassLevel;



/**
 * EligibilityService contains business logic for determining
 * student eligibility for belt advancement.
 */
public class EligibilityService {

    private static final int MIN_CLASSES_FOR_ADVANCEMENT = 20;
    private static final int MIN_MONTHS_AT_BELT = 3;

    /**
     * Evaluates if a student is eligible for advancement based on:
     * - Minimum classes attended at current belt
     * - Minimum time spent at current belt
     *
     * @param student The student to evaluate
     * @return true if student meets eligibility criteria
     */
    public static boolean isEligibleForAdvancement(Student student) {
        if (student == null) {
            return false;
        }

        int classesAtBelt = student.getClassesAtCurrentBelt();
        CalendarDate beltStartDate = student.getBeltStartDate();
        CalendarDate today = CurrentDate.get();

        boolean hasEnoughClasses = classesAtBelt >= MIN_CLASSES_FOR_ADVANCEMENT;
        boolean hasEnoughTime = monthsBetween(beltStartDate, today) >= MIN_MONTHS_AT_BELT;

        return hasEnoughClasses && hasEnoughTime;
    }

    /**
     * Updates the eligibility flag for a student based on current data.
     *
     * @param student The student to update
     */
    public static void updateEligibility(Student student) {
        if (student != null) {
            boolean eligible = isEligibleForAdvancement(student);
            student.setEligibleForAdvancement(eligible);
        }
    }

    /**
     * Updates eligibility flags for all students in the system.
     */
    public static void updateAllStudentEligibility() {
        java.util.Vector students = StudentManager.getAllStudents();
        for (int i = 0; i < students.size(); i++) {
            Student student = (Student) students.get(i);
            updateEligibility(student);
        }
        StudentManager.updateStudent(null);
    }

    /**
     * Records a class attendance for a student and updates their eligibility.
     *
     * @param student The student who attended
     * @param classType The type of class attended
     * @param date The date of attendance
     */
    public static void recordAttendance(Student student, String classType, CalendarDate date) {
        if (student == null) {
            return;
        }

        AttendanceRecord record = new AttendanceRecord(date, classType, "");
        student.getContent().appendChild(record.getContent());

        int totalClasses = student.getTotalClassesAttended();
        student.setTotalClassesAttended(totalClasses + 1);
        
        int classesAtBelt = student.getClassesAtCurrentBelt();
        student.setClassesAtCurrentBelt(classesAtBelt + 1);

        updateEligibility(student);
        StudentManager.updateStudent(student);
    }

    /**
     * Records a belt progression for a student and resets their belt-specific counters.
     *
     * @param student The student who advanced
     * @param newBelt The new belt rank
     * @param date The date of advancement
     * @param notes Optional notes about the advancement
     */
    public static void recordBeltAdvancement(Student student, String newBelt,
                                             CalendarDate date, String notes) {
        if (student == null) {
            return;
        }

        String oldBelt = student.getCurrentBeltRank();
        BeltProgression progression = new BeltProgression(oldBelt, newBelt, date, notes);
        student.getContent().appendChild(progression.getContent());

        student.setCurrentBeltRank(newBelt);
        student.setBeltStartDate(date);
        student.setClassesAtCurrentBelt(0);
        student.setEligibleForAdvancement(false);

        StudentManager.updateStudent(student);
    }

    /**
     * Calculates the number of months between two dates.
     *
     * @param start Start date
     * @param end End date
     * @return Number of months between the dates
     */
private static int monthsBetween(CalendarDate start, CalendarDate end) {
    if (start == null || end == null) {
        return 0;
    }

        int startYear = start.getYear();
        int startMonth = start.getMonth();
        int endYear = end.getYear();
        int endMonth = end.getMonth();

        int yearDifference = endYear - startYear;
        int monthDifference = endMonth - startMonth;
        int totalMonths = (yearDifference * 12) + monthDifference;
        
        return totalMonths;
    }

    /**
     * Gets the minimum number of classes required for advancement.
     *
     * @return Minimum class count
     */
    public static int getMinClassesForAdvancement() {
        return MIN_CLASSES_FOR_ADVANCEMENT;
    }

    /**
     * Gets the minimum number of months required at current belt.
     *
     * @return Minimum months at belt
     */
    public static int getMinMonthsAtBelt() {
        return MIN_MONTHS_AT_BELT;
    }
    
    /**
     * US57: Students may not enroll in ADVANCED public classes unless they are at least BLUE belt.
     *
     * BEGINNER classes: always allowed.
     * ADVANCED classes: requires belt >= BLUE.
     *
     * @param student The student attempting to enroll
     * @param level The class level (BEGINNER/ADVANCED)
     * @return true if student may enroll, false otherwise
     */
    public static boolean canEnrollInPublicClass(Student student, ClassLevel level) {
        if (student == null || level == null) {
            return false;
        }

        if (level == ClassLevel.BEGINNER) {
            return true;
        }

        String rawRank = student.getCurrentBeltRank();
        if (rawRank == null || rawRank.trim().isEmpty()) {
            return false;
        }

        BeltRank rank;
        try {
            rank = BeltRank.parse(rawRank);
        } catch (IllegalArgumentException ex) {
            return false;
        }

        return rank.level() >= BeltRank.BLUE.level();
    }

    
    
    
}

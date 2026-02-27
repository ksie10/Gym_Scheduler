package memoranda.DesktopNotification;

import memoranda.Student;
import memoranda.scheduling.Room;
import memoranda.trainer.Trainer;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * This class represents a "class" object for a scheduled student in a public class
 * Prior to this class, information for a class was found in Scheduler.java
 * This class represents a "class" object, allowing for a notification to be sent, based on the data stored here
 * @author Zachary Davis
 */
public class ClassObject {
    private final Date date;
    private final Room room;
    private final Trainer trainer;
    private final List<Student> students;

    /**
     * Constructor for the class object
     * @param date the date of the public class
     * @param room the room of the public class
     * @param trainer the trainer of the public class
     * @throws IllegalArgumentException if any parameters are null
     */
    public ClassObject(Date date, Room room, Trainer trainer) throws IllegalArgumentException {
        if (date == null || room == null || trainer == null) {
            throw new IllegalArgumentException("Date, room, and/or trainer CANNOT be null!");
        }
        this.date = date;
        this.room = room;
        this.trainer = trainer;
        this.students = new ArrayList<>();
    }

    /**
     * Getter for the date of the class
     * @return date
     */
    public Date getDate() {
        return date;
    }

    /**
     * Getter for the room of the class
     * @return room
     */
    public Room getRoom() {
        return room;
    }

    /**
     * Getter for the trainer of the class
     * @return trainer
     */
    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Gets a new list of students in the class
     * @return a new list of students, allowing the original list to be immutable
     */
    public List<Student> getStudents() {
        return new ArrayList<>(students);
    }

    /**
     * Adds a new student to this class
     * @param student the student to be added
     * @throws IllegalArgumentException added student CANNOT be null
     */
    public void addStudent(Student student) throws IllegalArgumentException {
        if (student == null) {
            throw new IllegalArgumentException("Student CANNOT be null!");
        }
        if (!students.contains(student)) {
            students.add(student);
        }
    }
}

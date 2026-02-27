package memoranda.DesktopNotification;

import memoranda.Student;
import memoranda.scheduling.Room;
import memoranda.trainer.Trainer;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ClassObject {
    private final Date date;
    private final Room room;
    private final Trainer trainer;
    private final List<Student> students;

    public ClassObject(Date date, Room room, Trainer trainer) throws IllegalArgumentException {
        if (date == null || room == null || trainer == null) {
            throw new IllegalArgumentException("Date, room, and/or trainer CANNOT be null!");
        }
        this.date = date;
        this.room = room;
        this.trainer = trainer;
        this.students = new ArrayList<>();
    }

    public Date getDate() {
        return date;
    }

    public Room getRoom() {
        return room;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public List<Student> getStudents() {
        return new ArrayList<>(students);
    }

    public void addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
        }
    }
}

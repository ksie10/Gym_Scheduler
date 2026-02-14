package memoranda;

import java.util.Vector;

import memoranda.date.CalendarDate;
import memoranda.util.CurrentStorage;
import memoranda.util.Util;
import nu.xom.Attribute;
import nu.xom.Document;
import nu.xom.Element;
import nu.xom.Elements;

public class StudentManager {

    public static Document _doc = null;
    static Element _root = null;

    static {
        init();
    }

    public static void init() {
        CurrentStorage.get().openStudentManager();
        if (_doc == null) {
            _root = new Element("students-list");
            _doc = new Document(_root);
        } else {
            _root = _doc.getRootElement();
        }
    }

    public static Student getStudent(String id) {
        Elements students = _root.getChildElements("student");
        for (int i = 0; i < students.size(); i++) {
            Element studentElement = (Element) students.get(i);
            String studentId = studentElement.getAttribute("id").getValue();
            if (studentId.equals(id)) {
                return new StudentImpl(studentElement);
            }
        }
        return null;
    }

    public static Vector getAllStudents() {
        Elements students = _root.getChildElements("student");
        Vector v = new Vector();
        for (int i = 0; i < students.size(); i++) {
            v.add(new StudentImpl((Element) students.get(i)));
        }
        return v;
    }

    public static int getAllStudentsCount() {
        try {
            Elements students = _root.getChildElements("student");
            return students.size();
        } catch (NullPointerException e) {
            return 0;
        }
    }

    public static Vector getEligibleStudents() {
        Elements students = _root.getChildElements("student");
        Vector v = new Vector();
        for (int i = 0; i < students.size(); i++) {
            Student student = new StudentImpl((Element) students.get(i));
            if (student.isEligibleForAdvancement()) {
                v.add(student);
            }
        }
        return v;
    }

    public static int getEligibleStudentsCount() {
        Elements students = _root.getChildElements("student");
        int count = 0;
        for (int i = 0; i < students.size(); i++) {
            Student student = new StudentImpl((Element) students.get(i));
            if (student.isEligibleForAdvancement()) {
                count++;
            }
        }
        return count;
    }

    public static Vector getStudentsByBeltRank(String beltRank) {
        Elements students = _root.getChildElements("student");
        Vector v = new Vector();
        for (int i = 0; i < students.size(); i++) {
            Student student = new StudentImpl((Element) students.get(i));
            if (student.getCurrentBeltRank().equalsIgnoreCase(beltRank)) {
                v.add(student);
            }
        }
        return v;
    }

    public static Student createStudent(String id, String name, String email, String phone,
                                        String beltRank, CalendarDate enrollmentDate) {
        Element el = new Element("student");
        el.addAttribute(new Attribute("id", id));
        _root.appendChild(el);
        Student student = new StudentImpl(el);
        student.setName(name);
        student.setEmail(email);
        student.setPhone(phone);
        student.setCurrentBeltRank(beltRank);
        student.setEnrollmentDate(enrollmentDate);
        student.setBeltStartDate(enrollmentDate);
        student.setTotalClassesAttended(0);
        student.setClassesAtCurrentBelt(0);
        student.setEligibleForAdvancement(false);
        CurrentStorage.get().storeStudentManager();
        return student;
    }

    public static Student createStudent(String name, String email, String phone,
                                        String beltRank, CalendarDate enrollmentDate) {
        return createStudent(Util.generateId(), name, email, phone, beltRank, enrollmentDate);
    }

    public static void removeStudent(String id) {
        Student student = getStudent(id);
        if (student == null) {
            return;
        }
        Elements students = _root.getChildElements("student");
        for (int i = 0; i < students.size(); i++) {
            Element studentElement = (Element) students.get(i);
            String studentId = studentElement.getAttribute("id").getValue();
            if (studentId.equals(id)) {
                _root.removeChild(studentElement);
                CurrentStorage.get().storeStudentManager();
                return;
            }
        }
    }

    public static void updateStudent(Student student) {
        CurrentStorage.get().storeStudentManager();
    }
}



package memoranda;

import memoranda.date.CalendarDate;
import nu.xom.Attribute;
import nu.xom.Element;

/**
 * AttendanceRecord represents a single class attendance entry for a student.
 */
public class AttendanceRecord {

    private Element _element;

    public AttendanceRecord(Element element) {
        _element = element;
    }

    public AttendanceRecord(CalendarDate date, String classType, String notes) {
        _element = new Element("attendanceRecord");
        setDate(date);
        setClassType(classType);
        setNotes(notes);
    }

    public CalendarDate getDate() {
        Attribute attr = _element.getAttribute("date");
        if (attr != null && !attr.getValue().isEmpty()) {
            return new CalendarDate(attr.getValue());
        }
        return CalendarDate.today();
    }

    public void setDate(CalendarDate date) {
        setAttr("date", date.toString());
    }

    public String getClassType() {
        Attribute attr = _element.getAttribute("classType");
        if (attr == null) {
            return "";
        }
        return attr.getValue();
    }

    public void setClassType(String classType) {
        setAttr("classType", classType);
    }

    public String getNotes() {
        Attribute attr = _element.getAttribute("notes");
        if (attr == null) {
            return "";
        }
        return attr.getValue();
    }

    public void setNotes(String notes) {
        setAttr("notes", notes);
    }

    public Element getContent() {
        return _element;
    }

    private void setAttr(String a, String value) {
        Attribute attr = _element.getAttribute(a);
        if (attr == null) {
            _element.addAttribute(new Attribute(a, value));
        } else {
            attr.setValue(value);
        }
    }

    public String toString() {
        return getDate().toString() + " - " + getClassType();
    }
}

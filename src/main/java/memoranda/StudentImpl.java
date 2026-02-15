package memoranda;
import java.util.Collection;
import java.util.Vector;

import memoranda.date.CalendarDate;
import nu.xom.Attribute;
import nu.xom.Element;
import nu.xom.Elements;

public class StudentImpl implements Student {

    private Element _element = null;

    public StudentImpl(Element studentElement) {
        _element = studentElement;
    }

    public Element getContent() {
        return _element;
    }

    public String getID() {
        return _element.getAttribute("id").getValue();
    }

    public String getName() {
        Attribute attr = _element.getAttribute("name");
        if (attr == null) {
            return "";
        }
        return attr.getValue();
    }

    public void setName(String name) {
        setAttr("name", name);
    }

    public String getEmail() {
        Attribute attr = _element.getAttribute("email");
        if (attr == null) {
            return "";
        }
        return attr.getValue();
    }

    public void setEmail(String email) {
        setAttr("email", email);
    }

    public String getPhone() {
        Attribute attr = _element.getAttribute("phone");
        if (attr == null) {
            return "";
        }
        return attr.getValue();
    }

    public void setPhone(String phone) {
        setAttr("phone", phone);
    }

    public String getCurrentBeltRank() {
        Attribute attr = _element.getAttribute("currentBeltRank");
        if (attr == null) {
            return "White";
        }
        return attr.getValue();
    }

    public void setCurrentBeltRank(String beltRank) {
        setAttr("currentBeltRank", beltRank);
    }

    public CalendarDate getEnrollmentDate() {
        Attribute attr = _element.getAttribute("enrollmentDate");
        if (attr != null && !attr.getValue().isEmpty()) {
            return new CalendarDate(attr.getValue());
        }
        return CalendarDate.today();
    }

    public void setEnrollmentDate(CalendarDate date) {
        setAttr("enrollmentDate", date.toString());
    }

public CalendarDate getBeltStartDate() {
    Attribute attr = _element.getAttribute("beltStartDate");
    if (attr == null) {
        return null;
    }

    String val = attr.getValue();
    if (val == null || val.isBlank()) {
        return null;
    }

    return new CalendarDate(val);
}

public void setBeltStartDate(CalendarDate date) {
    if (date == null) {
        // Either remove the attribute or set it empty
        setAttr("beltStartDate", "");
        return;
    }
    setAttr("beltStartDate", date.toString());
}


    public int getTotalClassesAttended() {
        Attribute attr = _element.getAttribute("totalClassesAttended");
        if (attr == null) {
            return 0;
        }
        try {
            return Integer.parseInt(attr.getValue());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public void setTotalClassesAttended(int count) {
        setAttr("totalClassesAttended", String.valueOf(count));
    }

    public int getClassesAtCurrentBelt() {
        Attribute attr = _element.getAttribute("classesAtCurrentBelt");
        if (attr == null) {
            return 0;
        }
        try {
            return Integer.parseInt(attr.getValue());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public void setClassesAtCurrentBelt(int count) {
        setAttr("classesAtCurrentBelt", String.valueOf(count));
    }

    public boolean isEligibleForAdvancement() {
        Attribute attr = _element.getAttribute("eligibleForAdvancement");
        if (attr == null) {
            return false;
        }
        return attr.getValue().equalsIgnoreCase("true");
    }

    public void setEligibleForAdvancement(boolean eligible) {
        setAttr("eligibleForAdvancement", String.valueOf(eligible));
    }

    public Collection getAttendanceRecords() {
        Elements records = _element.getChildElements("attendanceRecord");
        Vector v = new Vector();
        for (int i = 0; i < records.size(); i++) {
            v.add(records.get(i));
        }
        return v;
    }

    public Collection getBeltProgressionHistory() {
        Elements history = _element.getChildElements("beltProgression");
        Vector v = new Vector();
        for (int i = 0; i < history.size(); i++) {
            v.add(history.get(i));
        }
        return v;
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
        return getName();
    }

    public boolean equals(Object o) {
        return ((o instanceof Student) && (((Student)o).getID().equals(this.getID())));
    }
}

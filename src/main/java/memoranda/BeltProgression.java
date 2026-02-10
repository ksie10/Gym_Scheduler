package memoranda;

import memoranda.date.CalendarDate;
import nu.xom.Attribute;
import nu.xom.Element;

/**
 * BeltProgression represents a belt rank change in a student's history.
 */
public class BeltProgression {

    private Element _element;

    public BeltProgression(Element element) {
        _element = element;
    }

    public BeltProgression(String fromBelt, String toBelt, CalendarDate date, String notes) {
        _element = new Element("beltProgression");
        setFromBelt(fromBelt);
        setToBelt(toBelt);
        setDate(date);
        setNotes(notes);
    }

    public String getFromBelt() {
        Attribute attr = _element.getAttribute("fromBelt");
        if (attr == null) {
            return "";
        }
        return attr.getValue();
    }

    public void setFromBelt(String fromBelt) {
        setAttr("fromBelt", fromBelt);
    }

    public String getToBelt() {
        Attribute attr = _element.getAttribute("toBelt");
        if (attr == null) {
            return "";
        }
        return attr.getValue();
    }

    public void setToBelt(String toBelt) {
        setAttr("toBelt", toBelt);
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
        return getFromBelt() + " → " + getToBelt() + " (" + getDate().toString() + ")";
    }
}

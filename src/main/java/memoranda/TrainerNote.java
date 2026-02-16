package memoranda;

import memoranda.date.CalendarDate;
import nu.xom.Attribute;
import nu.xom.Element;

/**
 * TrainerNote represents a note written by a trainer about a trainee (student).
 */
public class TrainerNote {

    private Element _element;

    public TrainerNote(Element element) {
        _element = element;
    }

    public TrainerNote(String trainerId, String traineeId, String noteText) {
        _element = new Element("trainerNote");
        setTrainerId(trainerId);
        setTraineeId(traineeId);
        setNoteText(noteText);
        setTimestamp(CalendarDate.today().toString());
    }

    public String getTrainerId() {
        Attribute attr = _element.getAttribute("trainerId");
        if (attr == null) {
            return "";
        }
        return attr.getValue();
    }

    public void setTrainerId(String trainerId) {
        setAttr("trainerId", trainerId);
    }

    public String getTraineeId() {
        Attribute attr = _element.getAttribute("traineeId");
        if (attr == null) {
            return "";
        }
        return attr.getValue();
    }

    public void setTraineeId(String traineeId) {
        setAttr("traineeId", traineeId);
    }

    public String getNoteText() {
        Attribute attr = _element.getAttribute("noteText");
        if (attr == null) {
            return "";
        }
        return attr.getValue();
    }

    public void setNoteText(String noteText) {
        setAttr("noteText", noteText);
    }

    public String getTimestamp() {
        Attribute attr = _element.getAttribute("timestamp");
        if (attr == null) {
            return "";
        }
        return attr.getValue();
    }

    public void setTimestamp(String timestamp) {
        setAttr("timestamp", timestamp);
    }

    public Element getContent() {
        return _element;
    }

    private void setAttr(String attrName, String value) {
        Attribute attr = _element.getAttribute(attrName);
        if (attr == null) {
            _element.addAttribute(new Attribute(attrName, value));
        } else {
            attr.setValue(value);
        }
    }

    public String toString() {
        return getTimestamp() + " - " + getNoteText();
    }
}

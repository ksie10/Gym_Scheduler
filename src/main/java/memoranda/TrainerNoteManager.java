package memoranda;

import java.util.Vector;

import memoranda.util.CurrentStorage;
import nu.xom.Attribute;
import nu.xom.Document;
import nu.xom.Element;
import nu.xom.Elements;

/**
 * TrainerNoteManager handles storage and retrieval of trainer notes.
 */
public class TrainerNoteManager {

    public static Document _doc = null;
    static Element _root = null;

    static {
        init();
    }

    public static void init() {
    // If tests (or other code) already seeded the document, don't let storage overwrite it.
    if (_doc != null) {
        _root = _doc.getRootElement();
        return;
    }

    CurrentStorage.get().openTrainerNoteManager();

    if (_doc == null) {
        _root = new Element("trainer-notes");
        _doc = new Document(_root);
    } else {
        _root = _doc.getRootElement();
    }
}
    /**
     * public static void init() {
        CurrentStorage.get().openTrainerNoteManager();
        if (_doc == null) {
            _root = new Element("trainer-notes");
            _doc = new Document(_root);
        } else {
            _root = _doc.getRootElement();
        }
    }
    */
    /**
     * Get all notes for a specific trainee (student).
     */
    public static Vector getNotesForTrainee(String traineeId) {
        Elements notes = _root.getChildElements("trainerNote");
        Vector result = new Vector();
        
        for (int i = 0; i < notes.size(); i++) {
            Element noteElement = (Element) notes.get(i);
            String noteTraineeId = noteElement.getAttribute("traineeId").getValue();
            
            if (noteTraineeId.equals(traineeId)) {
                TrainerNote note = new TrainerNote(noteElement);
                result.add(note);
            }
        }
        
        return result;
    }

    /**
     * Get all notes written by a specific trainer.
     */
    public static Vector getNotesFromTrainer(String trainerId) {
        Elements notes = _root.getChildElements("trainerNote");
        Vector result = new Vector();
        
        for (int i = 0; i < notes.size(); i++) {
            Element noteElement = (Element) notes.get(i);
            String noteTrainerId = noteElement.getAttribute("trainerId").getValue();
            
            if (noteTrainerId.equals(trainerId)) {
                TrainerNote note = new TrainerNote(noteElement);
                result.add(note);
            }
        }
        
        return result;
    }

    /**
     * Create a new trainer note.
     */
    public static TrainerNote createNote(String trainerId, String traineeId, String noteText) {
        TrainerNote note = new TrainerNote(trainerId, traineeId, noteText);
        _root.appendChild(note.getContent());
        CurrentStorage.get().storeTrainerNoteManager();
        return note;
    }

    /**
     * Get all notes in the system.
     */
    public static Vector getAllNotes() {
        Elements notes = _root.getChildElements("trainerNote");
        Vector result = new Vector();
        
        for (int i = 0; i < notes.size(); i++) {
            Element noteElement = (Element) notes.get(i);
            TrainerNote note = new TrainerNote(noteElement);
            result.add(note);
        }
        
        return result;
    }

    /**
     * Delete a note from the system.
     */
    public static void deleteNote(TrainerNote note) {
        if (note == null) {
            return;
        }
        
        Elements notes = _root.getChildElements("trainerNote");
        for (int i = 0; i < notes.size(); i++) {
            Element noteElement = (Element) notes.get(i);
            if (noteElement == note.getContent()) {
                _root.removeChild(noteElement);
                CurrentStorage.get().storeTrainerNoteManager();
                return;
            }
        }
    }

    /**
     * Update an existing note's text.
     */
    public static void updateNote(TrainerNote note) {
        if (note == null) {
            return;
        }
        CurrentStorage.get().storeTrainerNoteManager();
    }

    /**
     * Count how many notes a trainee has.
     */
    public static int getNoteCountForTrainee(String traineeId) {
        Vector notes = getNotesForTrainee(traineeId);
        return notes.size();
    }
}

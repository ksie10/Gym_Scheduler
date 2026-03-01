package memoranda.ui;

import memoranda.Student;
import memoranda.StudentManager;
import memoranda.trainer.Trainer;
import memoranda.trainer.TrainerManager;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableCellEditor;
import java.awt.*;
import java.util.*;
import java.util.List;

/**
 * US157: Owner Rank Management Panel
 * - Students tab: edit current belt rank (persists via StudentManager.updateStudent)
 * - Trainers tab: edit training rank (in-memory via Trainer object)
 */
public class OwnerRankManagementPanel extends JPanel {

    private final JTabbedPane tabs = new JTabbedPane();

    private final OwnerStudentRankTableModel studentModel = new OwnerStudentRankTableModel();
    private final JTable studentTable = new JTable(studentModel);

    private final OwnerTrainerRankTableModel trainerModel = new OwnerTrainerRankTableModel();
    private final JTable trainerTable = new JTable(trainerModel);

    private final JButton refreshBtn = new JButton("Refresh");
    private final JButton saveStudentsBtn = new JButton("Save Student Ranks");
    private final JButton saveTrainersBtn = new JButton("Save Trainer Ranks");

    public OwnerRankManagementPanel() {
        super(new BorderLayout());
        buildUi();
        refreshAll();
    }

    private void buildUi() {
        // Top bar
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(refreshBtn);

        refreshBtn.addActionListener(e -> refreshAll());

        add(top, BorderLayout.NORTH);

        // Students tab
        JPanel studentsTab = new JPanel(new BorderLayout());
        studentsTab.add(new JScrollPane(studentTable), BorderLayout.CENTER);

        JPanel studentBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        studentBottom.add(saveStudentsBtn);
        studentsTab.add(studentBottom, BorderLayout.SOUTH);

        // Trainers tab
        JPanel trainersTab = new JPanel(new BorderLayout());
        trainersTab.add(new JScrollPane(trainerTable), BorderLayout.CENTER);

        JPanel trainerBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        trainerBottom.add(saveTrainersBtn);
        trainersTab.add(trainerBottom, BorderLayout.SOUTH);

        tabs.addTab("Students", studentsTab);
        tabs.addTab("Trainers", trainersTab);

        add(tabs, BorderLayout.CENTER);

        // Configure dropdown editors
        configureStudentRankEditor();
        configureTrainerRankEditor();

        // Save actions
        saveStudentsBtn.addActionListener(e -> saveStudents());
        saveTrainersBtn.addActionListener(e -> saveTrainers());
    }

    /** Reload both tables from managers. */
    public final void refreshAll() {
        studentModel.reload();
        trainerModel.reload();
        configureStudentRankEditor(); // ensure options include any newly seen rank strings
        configureTrainerRankEditor();
    }

    private void configureStudentRankEditor() {
        JComboBox<String> combo = new JComboBox<>();
        for (String r : studentModel.getAllowedBeltRanks()) combo.addItem(r);
        studentTable.getColumnModel().getColumn(1).setCellEditor(new DefaultCellEditor(combo));
    }

    private void configureTrainerRankEditor() {
        JComboBox<String> combo = new JComboBox<>();
        for (String r : trainerModel.getAllowedTrainingRanks()) combo.addItem(r);
        trainerTable.getColumnModel().getColumn(1).setCellEditor(new DefaultCellEditor(combo));
    }

    private void stopEditingIfNeeded(JTable table) {
        TableCellEditor ed = table.getCellEditor();
        if (ed != null) ed.stopCellEditing();
    }

    private void saveStudents() {
        stopEditingIfNeeded(studentTable);

        int updated = 0;
        List<Student> students = studentModel.getStudents();
        for (Student s : students) {
            String newRank = studentModel.getEditedRank(s.getID());
            if (newRank != null && !newRank.equals(s.getCurrentBeltRank())) {
                s.setCurrentBeltRank(newRank);
                StudentManager.updateStudent(s); // persists via CurrentStorage :contentReference[oaicite:3]{index=3}
                updated++;
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "Saved " + updated + " student rank update(s).",
                "Rank Management",
                JOptionPane.INFORMATION_MESSAGE
        );

        refreshAll();
    }

    private void saveTrainers() {
        stopEditingIfNeeded(trainerTable);

        int updated = 0;
        List<Trainer> trainers = trainerModel.getTrainers();
        for (Trainer t : trainers) {
            String newRank = trainerModel.getEditedTrainingRank(t.getName());
            if (newRank != null && !newRank.equals(t.getTrainingRank())) {
                t.setTrainingRank(newRank); // in-memory update :contentReference[oaicite:4]{index=4}
                updated++;
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "Saved " + updated + " trainer rank update(s). (Note: trainer data is currently in-memory.)",
                "Rank Management",
                JOptionPane.INFORMATION_MESSAGE
        );

        refreshAll();
    }

    // -------------------------
    // Student table model
    // -------------------------
    private static class OwnerStudentRankTableModel extends AbstractTableModel {
        private final String[] cols = {"Student", "Belt Rank"};

        private List<Student> students = new ArrayList<>();
        private final Map<String, String> editedRankById = new HashMap<>();

        // Cached allowed belt ranks; we also add any existing values we see in data.
        private final LinkedHashSet<String> allowedBeltRanks = new LinkedHashSet<>();

        public void reload() {
            students = new ArrayList<>();

            Vector all = StudentManager.getAllStudents(); // returns Vector of StudentImpl :contentReference[oaicite:5]{index=5}
            for (Object o : all) {
                if (o instanceof Student) students.add((Student) o);
            }

            // Rebuild allowed list
            allowedBeltRanks.clear();
            allowedBeltRanks.addAll(loadBeltRanksFromEnumOrFallback());

            // Include existing ranks found in data (even if “non-canonical”)
            for (Student s : students) {
                String r = safe(s.getCurrentBeltRank());
                if (!r.isEmpty()) allowedBeltRanks.add(r);
            }

            // Reset edited values to what’s currently in the model
            editedRankById.clear();
            for (Student s : students) {
                editedRankById.put(s.getID(), safe(s.getCurrentBeltRank()));
            }

            fireTableDataChanged();
        }

        public List<Student> getStudents() {
            return students;
        }

        public List<String> getAllowedBeltRanks() {
            return new ArrayList<>(allowedBeltRanks);
        }

        public String getEditedRank(String studentId) {
            return editedRankById.get(studentId);
        }

        @Override public int getRowCount() { return students.size(); }
        @Override public int getColumnCount() { return cols.length; }
        @Override public String getColumnName(int c) { return cols[c]; }

        @Override
        public Object getValueAt(int row, int col) {
            Student s = students.get(row);
            if (col == 0) return safe(s.getName());
            return safe(editedRankById.get(s.getID()));
        }

        @Override
        public boolean isCellEditable(int row, int col) {
            return col == 1; // belt rank editable
        }

        @Override
        public void setValueAt(Object aValue, int row, int col) {
            if (col != 1) return;
            Student s = students.get(row);
            String v = safe(String.valueOf(aValue));
            editedRankById.put(s.getID(), v);
            fireTableCellUpdated(row, col);
        }

        private static String safe(String s) { return s == null ? "" : s.trim(); }

        /** Attempts to load BeltRank enum values; otherwise returns a safe fallback list. */
        private static List<String> loadBeltRanksFromEnumOrFallback() {
            try {
                Class<?> c = Class.forName("memoranda.belt.BeltRank");
                Object[] values = (Object[]) c.getMethod("values").invoke(null);
                List<String> ranks = new ArrayList<>();
                for (Object v : values) {
                    // Prefer toString() because many enums override it to “White”, etc.
                    ranks.add(String.valueOf(v));
                }
                // if toString gives weird duplicates, still okay; LinkedHashSet will dedupe later
                return ranks;
            } catch (Exception ignored) {
                // Fallback list (won’t break builds if enum signature differs)
                return Arrays.asList(
                        "White", "Yellow", "Orange", "Purple", "Blue", "Green", "Brown", "Black"
                );
            }
        }
    }

    // -------------------------
    // Trainer table model
    // -------------------------
    private static class OwnerTrainerRankTableModel extends AbstractTableModel {
        private final String[] cols = {"Trainer", "Training Rank"};

        private List<Trainer> trainers = new ArrayList<>();
        private final Map<String, String> editedTrainingRankByName = new HashMap<>();

        private final LinkedHashSet<String> allowedTrainingRanks = new LinkedHashSet<>(
                Arrays.asList("WHITE", "YELLOW", "GREEN", "BLUE", "BROWN", "BLACK")
        );

        public void reload() {
            trainers = new ArrayList<>(TrainerManager.getTrainers()); // in-memory list :contentReference[oaicite:6]{index=6}

            // Include existing ranks found in data
            for (Trainer t : trainers) {
                String r = safe(t.getTrainingRank());
                if (!r.isEmpty()) allowedTrainingRanks.add(r);
            }

            editedTrainingRankByName.clear();
            for (Trainer t : trainers) {
                editedTrainingRankByName.put(t.getName(), safe(t.getTrainingRank()));
            }

            fireTableDataChanged();
        }

        public List<Trainer> getTrainers() {
            return trainers;
        }

        public List<String> getAllowedTrainingRanks() {
            return new ArrayList<>(allowedTrainingRanks);
        }

        public String getEditedTrainingRank(String trainerName) {
            return editedTrainingRankByName.get(trainerName);
        }

        @Override public int getRowCount() { return trainers.size(); }
        @Override public int getColumnCount() { return cols.length; }
        @Override public String getColumnName(int c) { return cols[c]; }

        @Override
        public Object getValueAt(int row, int col) {
            Trainer t = trainers.get(row);
            if (col == 0) return safe(t.getName());
            return safe(editedTrainingRankByName.get(t.getName()));
        }

        @Override
        public boolean isCellEditable(int row, int col) {
            return col == 1;
        }

        @Override
        public void setValueAt(Object aValue, int row, int col) {
            if (col != 1) return;
            Trainer t = trainers.get(row);
            String v = safe(String.valueOf(aValue));
            editedTrainingRankByName.put(t.getName(), v);
            fireTableCellUpdated(row, col);
        }

        private static String safe(String s) { return s == null ? "" : s.trim(); }
    }
}


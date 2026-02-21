package memoranda.ui;

import java.util.Vector;

import javax.swing.table.AbstractTableModel;

import memoranda.Student;
import memoranda.StudentManager;
import memoranda.util.Local;

public class StudentTableModel extends AbstractTableModel {

    public static final int STUDENT = 100;
    public static final int STUDENT_ID = 101;

    String[] columnNames = {
            Local.getString("Name"),
            Local.getString("Email"),
            "Belt Rank",
            "Classes at Belt",
            "Total Classes",
            "Eligible"
    };

    Vector students = new Vector();

    public StudentTableModel() {
        super();
        refreshData();
    }

    public void refreshData() {
        students = StudentManager.getAllStudents();
        fireTableDataChanged();
    }

    public int getColumnCount() {
        return columnNames.length;
    }

    public int getRowCount() {
        try {
            return students.size();
        } catch (NullPointerException e) {
            return 0;
        }
    }

    public Object getValueAt(int row, int col) {
        Student student = (Student) students.get(row);
        
        if (col == 0) {
            return student.getName();
        }
        if (col == 1) {
            return student.getEmail();
        }
        if (col == 2) {
            return student.getCurrentBeltRank();
        }
        if (col == 3) {
            return student.getClassesAtCurrentBelt();
        }
        if (col == 4) {
            return student.getTotalClassesAttended();
        }
        if (col == 5) {
            if (student.isEligibleForAdvancement()) {
                return "Yes";
            } else {
                return "No";
            }
        }
        if (col == STUDENT_ID) {
            return student.getID();
        }
        if (col == STUDENT) {
            return student;
        }
        
        return null;
    }

    public String getColumnName(int col) {
        return columnNames[col];
    }

    public Class getColumnClass(int col) {
        if (col == 3 || col == 4) {
            return Integer.class;
        }
        return String.class;
    }

    public boolean isCellEditable(int row, int col) {
        return false;
    }

    public void filterByName(String searchText) {
    Vector allStudents = StudentManager.getAllStudents();
    if (searchText == null || searchText.trim().isEmpty()) {
        students = allStudents;
    } else {
        String searchLower = searchText.toLowerCase();
        students = new Vector();
        for (int i = 0; i < allStudents.size(); i++) {
            Student s = (Student) allStudents.get(i);
            if (s.getName().toLowerCase().contains(searchLower)) {
                students.add(s);
            }
        }
    }
    fireTableDataChanged();
    }

    public void filterByNameAndBelt(String searchText, String beltRank) {
        Vector allStudents = StudentManager.getAllStudents();
        students = new Vector();
        for (int i = 0; i < allStudents.size(); i++) {
            Student s = (Student) allStudents.get(i);
            boolean nameMatch = true;
            boolean beltMatch = true;

            if (searchText != null && !searchText.trim().isEmpty()) {
                nameMatch = s.getName().toLowerCase().contains(searchText.toLowerCase());
            }
            if (beltRank != null && !beltRank.equals("All")) {
                beltMatch = s.getCurrentBeltRank().equalsIgnoreCase(beltRank);
            }

            if (nameMatch && beltMatch) {
                students.add(s);
            }
        }
        fireTableDataChanged();
    }
}

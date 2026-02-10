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
}

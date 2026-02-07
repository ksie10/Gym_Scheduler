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
        switch (col) {
            case 0:
                return student.getName();
            case 1:
                return student.getEmail();
            case 2:
                return student.getCurrentBeltRank();
            case 3:
                return new Integer(student.getClassesAtCurrentBelt());
            case 4:
                return new Integer(student.getTotalClassesAttended());
            case 5:
                return student.isEligibleForAdvancement() ? "Yes" : "No";
            case STUDENT_ID:
                return student.getID();
            case STUDENT:
                return student;
        }
        return null;
    }

    public String getColumnName(int col) {
        return columnNames[col];
    }

    public Class getColumnClass(int col) {
        switch (col) {
            case 3:
            case 4:
                return Integer.class;
            default:
                return String.class;
        }
    }

    public boolean isCellEditable(int row, int col) {
        return false;
    }
}

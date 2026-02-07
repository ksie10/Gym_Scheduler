package memoranda.ui;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;

import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

import memoranda.Student;

public class StudentTable extends JTable {

    public static final int STUDENT = 100;
    public static final int STUDENT_ID = 101;

    private StudentTableModel tableModel;

    public StudentTable() {
        super();
        tableModel = new StudentTableModel();
        setModel(tableModel);
        initTable();
    }

    void initTable() {
        setShowGrid(false);
        getColumnModel().getColumn(0).setPreferredWidth(150);
        getColumnModel().getColumn(1).setPreferredWidth(180);
        getColumnModel().getColumn(2).setPreferredWidth(100);
        getColumnModel().getColumn(3).setPreferredWidth(120);
        getColumnModel().getColumn(4).setPreferredWidth(100);
        getColumnModel().getColumn(5).setPreferredWidth(80);
    }

    public void refresh() {
        tableModel.refreshData();
        updateUI();
    }

    public TableCellRenderer getCellRenderer(int row, int column) {
        return new javax.swing.table.DefaultTableCellRenderer() {

            public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column) {

                Component comp = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                Student student = (Student) getModel().getValueAt(row, STUDENT);

                if (student.isEligibleForAdvancement()) {
                    if (!isSelected) {
                        comp.setBackground(new Color(200, 255, 200));
                    }
                    comp.setFont(comp.getFont().deriveFont(Font.BOLD));
                } else {
                    if (!isSelected) {
                        comp.setBackground(Color.WHITE);
                    }
                    comp.setFont(comp.getFont().deriveFont(Font.PLAIN));
                }

                return comp;
            }
        };
    }
}

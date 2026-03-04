package memoranda.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JToolBar;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import memoranda.*;
import memoranda.date.CalendarDate;
import memoranda.trainer.Trainer;
import memoranda.util.CurrentStorage;
import memoranda.util.Local;

// US57 additions
import memoranda.scheduling.ClassLevel;
import memoranda.scheduling.Scheduler;

public class StudentPanel extends JPanel {
    BorderLayout borderLayout1 = new BorderLayout();
    JToolBar studentsToolBar = new JToolBar();
    JButton newStudentB = new JButton();
    JButton editStudentB = new JButton();
    JButton removeStudentB = new JButton();
    JButton refreshB = new JButton();

    // US57: enroll UI
    JButton enrollPublicClassB = new JButton();

    JButton trainerNotesB = new JButton();
    JScrollPane scrollPane = new JScrollPane();
    StudentTable studentsTable = new StudentTable();
    JPopupMenu studentPPMenu = new JPopupMenu();
    JMenuItem ppEditStudent = new JMenuItem();
    JMenuItem ppRemoveStudent = new JMenuItem();
    JMenuItem ppNewStudent = new JMenuItem();
    JMenuItem ppRecordAttendance = new JMenuItem();
    JMenuItem ppTrainerNotes = new JMenuItem();

    javax.swing.JTextField searchField = new javax.swing.JTextField(15); //US#133
    javax.swing.JComboBox beltFilterCombo = new javax.swing.JComboBox(new String[] {
            "All", "White", "Yellow", "Orange", "Purple", "Blue", "Blue Stripe",
            "Green", "Green Stripe", "Brown 1", "Brown 2", "Brown 3",
            "Black 1", "Black 2", "Black 3"
    }); //US#133
    // US57: enroll popup item
    JMenuItem ppEnrollPublicClass = new JMenuItem();

    // US137 Task 149: add scheduler from Scheduler.java
    private Scheduler scheduler;

    // US137 Task 149 (updates): adds Scheduler.java class logic
    public StudentPanel(Scheduler scheduler) {
        this.scheduler = scheduler;
        try {
            jbInit();
        } catch (Exception ex) {
            new ExceptionDialog(ex);
        }
    }

    void jbInit() throws Exception {
        studentsToolBar.setFloatable(false);

        newStudentB.setIcon(
                new ImageIcon(memoranda.ui.AppFrame.class.getResource("/ui/icons/event_new.png")));
        newStudentB.setEnabled(true);
        newStudentB.setMaximumSize(new Dimension(24, 24));
        newStudentB.setMinimumSize(new Dimension(24, 24));
        newStudentB.setToolTipText("New student");
        newStudentB.setRequestFocusEnabled(false);
        newStudentB.setPreferredSize(new Dimension(24, 24));
        newStudentB.setFocusable(false);
        newStudentB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(ActionEvent e) {
                newStudentB_actionPerformed(e);
            }
        });
        newStudentB.setBorderPainted(false);

        editStudentB.setBorderPainted(false);
        editStudentB.setFocusable(false);
        editStudentB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(ActionEvent e) {
                editStudentB_actionPerformed(e);
            }
        });
        editStudentB.setPreferredSize(new Dimension(24, 24));
        editStudentB.setRequestFocusEnabled(false);
        editStudentB.setToolTipText("Edit student");
        editStudentB.setMinimumSize(new Dimension(24, 24));
        editStudentB.setMaximumSize(new Dimension(24, 24));
        editStudentB.setEnabled(false);
        editStudentB.setIcon(
                new ImageIcon(memoranda.ui.AppFrame.class.getResource("/ui/icons/event_edit.png")));

        removeStudentB.setBorderPainted(false);
        removeStudentB.setFocusable(false);
        removeStudentB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(ActionEvent e) {
                removeStudentB_actionPerformed(e);
            }
        });
        removeStudentB.setPreferredSize(new Dimension(24, 24));
        removeStudentB.setRequestFocusEnabled(false);
        removeStudentB.setToolTipText("Remove student");
        removeStudentB.setMinimumSize(new Dimension(24, 24));
        removeStudentB.setMaximumSize(new Dimension(24, 24));
        removeStudentB.setEnabled(false);
        removeStudentB.setIcon(
                new ImageIcon(memoranda.ui.AppFrame.class.getResource("/ui/icons/event_remove.png")));

        refreshB.setBorderPainted(false);
        refreshB.setFocusable(false);
        refreshB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(ActionEvent e) {
                refreshB_actionPerformed(e);
            }
        });
        refreshB.setPreferredSize(new Dimension(24, 24));
        refreshB.setRequestFocusEnabled(false);
        refreshB.setToolTipText("Refresh student list");
        refreshB.setMinimumSize(new Dimension(24, 24));
        refreshB.setMaximumSize(new Dimension(24, 24));
        refreshB.setText("↻");

        // US57: enroll button configuration
        enrollPublicClassB.setBorderPainted(false);
        enrollPublicClassB.setFocusable(false);
        enrollPublicClassB.setPreferredSize(new Dimension(24, 24));
        enrollPublicClassB.setRequestFocusEnabled(false);
        enrollPublicClassB.setToolTipText("Enroll in public class...");
        enrollPublicClassB.setMinimumSize(new Dimension(24, 24));
        enrollPublicClassB.setMaximumSize(new Dimension(24, 24));
        enrollPublicClassB.setEnabled(false);
        // Reuse an existing icon to keep it simple (you can swap later)
        enrollPublicClassB.setIcon(
                new ImageIcon(memoranda.ui.AppFrame.class.getResource("/ui/icons/event_new.png")));
        enrollPublicClassB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(ActionEvent e) {
                enrollPublicClass_actionPerformed(e);
            }
        });
        trainerNotesB.setBorderPainted(false);
        trainerNotesB.setFocusable(false);
        trainerNotesB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(ActionEvent e) {
                trainerNotesB_actionPerformed(e);
            }
        });
        trainerNotesB.setPreferredSize(new Dimension(24, 24));
        trainerNotesB.setRequestFocusEnabled(false);
        trainerNotesB.setToolTipText("View trainer notes");
        trainerNotesB.setMinimumSize(new Dimension(24, 24));
        trainerNotesB.setMaximumSize(new Dimension(24, 24));
        trainerNotesB.setText("📝");
        trainerNotesB.setEnabled(false);

        this.setLayout(borderLayout1);
        scrollPane.getViewport().setBackground(Color.white);
        studentsTable.setMaximumSize(new Dimension(32767, 32767));
        studentsTable.setRowHeight(24);

        ppEditStudent.setFont(new java.awt.Font("Dialog", 1, 11));
        ppEditStudent.setText("Edit student...");
        ppEditStudent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ppEditStudent_actionPerformed(e);
            }
        });
        ppEditStudent.setEnabled(false);
        ppEditStudent.setIcon(
                new ImageIcon(memoranda.ui.AppFrame.class.getResource("/ui/icons/event_edit.png")));

        ppRemoveStudent.setFont(new java.awt.Font("Dialog", 1, 11));
        ppRemoveStudent.setText("Remove student");
        ppRemoveStudent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ppRemoveStudent_actionPerformed(e);
            }
        });
        ppRemoveStudent.setIcon(
                new ImageIcon(memoranda.ui.AppFrame.class.getResource("/ui/icons/event_remove.png")));
        ppRemoveStudent.setEnabled(false);

        ppNewStudent.setFont(new java.awt.Font("Dialog", 1, 11));
        ppNewStudent.setText("New student...");
        ppNewStudent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ppNewStudent_actionPerformed(e);
            }
        });
        ppNewStudent.setIcon(
                new ImageIcon(memoranda.ui.AppFrame.class.getResource("/ui/icons/event_new.png")));

        ppRecordAttendance.setFont(new java.awt.Font("Dialog", 1, 11));
        ppRecordAttendance.setText("Record attendance...");
        ppRecordAttendance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ppRecordAttendance_actionPerformed(e);
            }
        });
        ppRecordAttendance.setEnabled(false);

        // US57: enroll popup configuration
        ppEnrollPublicClass.setFont(new java.awt.Font("Dialog", 1, 11));
        ppEnrollPublicClass.setText("Enroll in public class...");
        ppEnrollPublicClass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(ActionEvent e) {
                enrollPublicClass_actionPerformed(e);
            }
        });
        ppEnrollPublicClass.setEnabled(false);
        ppTrainerNotes.setFont(new java.awt.Font("Dialog", 1, 11));
        ppTrainerNotes.setText("Trainer notes...");
        ppTrainerNotes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ppTrainerNotes_actionPerformed(e);
            }
        });
        ppTrainerNotes.setEnabled(false);

        scrollPane.getViewport().add(studentsTable, null);
        this.add(scrollPane, BorderLayout.CENTER);
        studentsToolBar.add(newStudentB, null);
        studentsToolBar.add(editStudentB, null);
        studentsToolBar.add(removeStudentB, null);
        studentsToolBar.addSeparator(new Dimension(8, 24));
        studentsToolBar.add(trainerNotesB, null);
        studentsToolBar.addSeparator(new Dimension(8, 24));
        studentsToolBar.add(refreshB, null);

        // US57: add enroll button to toolbar (after refresh)
        studentsToolBar.add(enrollPublicClassB, null);

        studentsToolBar.addSeparator(new Dimension(8, 24));
        studentsToolBar.add(new javax.swing.JLabel("Search: "));
        studentsToolBar.add(searchField);
        searchField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                ((StudentTableModel) studentsTable.getModel()).filterByNameAndBelt(
                        searchField.getText(), (String) beltFilterCombo.getSelectedItem());
            }
        });

        studentsToolBar.addSeparator(new Dimension(8, 24));
        studentsToolBar.add(new javax.swing.JLabel("Belt: "));
        studentsToolBar.add(beltFilterCombo);
        beltFilterCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ((StudentTableModel) studentsTable.getModel()).filterByNameAndBelt(
                        searchField.getText(), (String) beltFilterCombo.getSelectedItem());
            }
        });

        this.add(studentsToolBar, BorderLayout.NORTH);

        studentPPMenu.add(ppNewStudent);
        studentPPMenu.add(ppEditStudent);
        studentPPMenu.add(ppRemoveStudent);
        studentPPMenu.addSeparator();
        studentPPMenu.add(ppRecordAttendance);
        // US57: add enroll item at end
        studentPPMenu.addSeparator();
        studentPPMenu.add(ppEnrollPublicClass);
        studentPPMenu.add(ppTrainerNotes);

        PopupListener ppListener = new PopupListener();
        scrollPane.addMouseListener(ppListener);
        studentsTable.addMouseListener(ppListener);

        studentsTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                int selectedRow = studentsTable.getSelectedRow();
                boolean hasSelection = selectedRow > -1;
                editStudentB.setEnabled(hasSelection);
                ppEditStudent.setEnabled(hasSelection);
                removeStudentB.setEnabled(hasSelection);
                ppRemoveStudent.setEnabled(hasSelection);
                ppRecordAttendance.setEnabled(hasSelection);

                // US57 enablement
                enrollPublicClassB.setEnabled(hasSelection);
                ppEnrollPublicClass.setEnabled(hasSelection);
                trainerNotesB.setEnabled(hasSelection);
                ppTrainerNotes.setEnabled(hasSelection);
            }
        });

        studentsTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    editStudentB_actionPerformed(null);
                }
            }
        });
    }

    void newStudentB_actionPerformed(ActionEvent e) {
        String name = JOptionPane.showInputDialog(this, "Student Name:", "New Student", JOptionPane.PLAIN_MESSAGE);
        if (name == null || name.trim().isEmpty()) {
            return;
        }

        String email = JOptionPane.showInputDialog(this, "Email:", "New Student", JOptionPane.PLAIN_MESSAGE);
        if (email == null) {
            email = "";
        }

        String phone = JOptionPane.showInputDialog(this, "Phone:", "New Student", JOptionPane.PLAIN_MESSAGE);
        if (phone == null) {
            phone = "";
        }

        StudentManager.createStudent(name, email, phone, "White", CalendarDate.today());
        studentsTable.refresh();
    }

    void editStudentB_actionPerformed(ActionEvent e) {
        int row = studentsTable.getSelectedRow();
        if (row == -1) {
            return;
        }

        Student student = (Student) studentsTable.getModel().getValueAt(row, StudentTable.STUDENT);
        String name = JOptionPane.showInputDialog(this, "Student Name:", student.getName());

        if (name == null || name.trim().isEmpty()) {
            return;
        }

        student.setName(name);

        String email = JOptionPane.showInputDialog(this, "Email:", student.getEmail());
        if (email != null) {
            student.setEmail(email);
        }

        String phone = JOptionPane.showInputDialog(this, "Phone:", student.getPhone());
        if (phone != null) {
            student.setPhone(phone);
        }

        StudentManager.updateStudent(student);
        studentsTable.refresh();
    }

    void removeStudentB_actionPerformed(ActionEvent e) {
        int row = studentsTable.getSelectedRow();
        if (row == -1) {
            return;
        }

        Student student = (Student) studentsTable.getModel().getValueAt(row, StudentTable.STUDENT);
        String message = "Remove student '" + student.getName() + "'?";
        int result = JOptionPane.showConfirmDialog(
                this,
                message,
                "Remove Student",
                JOptionPane.YES_NO_OPTION);

        if (result == JOptionPane.YES_OPTION) {
            StudentManager.removeStudent(student.getID());
            studentsTable.refresh();
        }
    }

    void refreshB_actionPerformed(ActionEvent e) {
        EligibilityService.updateAllStudentEligibility();
        studentsTable.refresh();
    }

    void ppNewStudent_actionPerformed(ActionEvent e) {
        newStudentB_actionPerformed(e);
    }

    void ppEditStudent_actionPerformed(ActionEvent e) {
        editStudentB_actionPerformed(e);
    }

    void ppRemoveStudent_actionPerformed(ActionEvent e) {
        removeStudentB_actionPerformed(e);
    }

    void ppRecordAttendance_actionPerformed(ActionEvent e) {
        int row = studentsTable.getSelectedRow();
        if (row == -1) {
            return;
        }

        Student student = (Student) studentsTable.getModel().getValueAt(row, StudentTable.STUDENT);
        String classType = JOptionPane.showInputDialog(this, "Class Type:", "Record Attendance", JOptionPane.PLAIN_MESSAGE);

        if (classType == null || classType.trim().isEmpty()) {
            return;
        }

        EligibilityService.recordAttendance(student, classType, CalendarDate.today());
        studentsTable.refresh();

        String message = "Attendance recorded for " + student.getName();
        JOptionPane.showMessageDialog(this, message);
    }

    // US57: Enrollment action (Option A: independent of owner scheduling UI)
    // Edited to resolve build fail
    void enrollPublicClass_actionPerformed(ActionEvent e) {
        int row = studentsTable.getSelectedRow();
        if (row == -1) {
            return;
        }

        Student student = (Student) studentsTable.getModel().getValueAt(row, StudentTable.STUDENT);

        Object[] options = {"BEGINNER", "ADVANCED"};
        Object choice = JOptionPane.showInputDialog(
                this,
                "Select class level:",
                "Enroll in Public Class",
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == null) {
            return;
        }

        ClassLevel level = ClassLevel.valueOf(choice.toString());

        // US137 Task 150: date/time for a specific class
        Date dateTime = scheduler.getScheduledPublicClasses().entrySet().stream()
                .filter(entry -> entry.getValue() == level).map(Map.Entry::getKey)
                .findFirst().orElse(null);

        // US137 Task 149: Error message when no public class is available for the student
        if (dateTime == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "No scheduled public class available for this class level.",
                    "Enrollment Denied",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        boolean enrolled = scheduler.enrollStudentInPublicClass(student, dateTime, level);

        if (!enrolled) {
            JOptionPane.showMessageDialog(
                    this,
                    "Enrollment denied. A public class of this type is not available.",
                    "Enrollment Denied",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        // US137 Task 150: Initialize trainer and class values to display in Events
        Trainer assignedTrainer = scheduler.getScheduledTrainer(dateTime);
        String trainerName = assignedTrainer.getName();
        String trainerBeltRank = assignedTrainer.getBeltRank();
        String requiredRank = scheduler.getRequiredRank(dateTime);
        Date end = scheduler.getEndTime(dateTime);
        int studentCount = scheduler.getEnrolledStudents(dateTime).size();

        // US137 Task 150: Converts start time to
        // individual hour and minute values
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(dateTime);
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        // US137 Task 150: Displays public class UI updates for students in Events
        CalendarDate calendarDate = scheduler.getCalendarDate(dateTime);
        EventsManager.updateEvent(calendarDate, hour, minute, "Public Class: " + " | Class Level- "
                + level + " | Start Time- " + dateTime + " | End Time- " + end + " | Trainer- "
                + trainerName + " | Trainer Belt Rank- " + trainerBeltRank + " | Trainer Rank- " + requiredRank
                + " | Students- " + studentCount);

        // US137 Task 150: Stores and initializes the scheduled class to display in Events
        CurrentStorage.get().storeEventsManager();
        EventsScheduler.init();

        JOptionPane.showMessageDialog(
                this,
                "Student enrolled successfully.",
                "Enrolled",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    void trainerNotesB_actionPerformed(ActionEvent e) {
        int row = studentsTable.getSelectedRow();
        if (row == -1) {
            return;
        }

        Student student = (Student) studentsTable.getModel().getValueAt(row, StudentTable.STUDENT);
        showTrainerNotesDialog(student);
    }

    void ppTrainerNotes_actionPerformed(ActionEvent e) {
        trainerNotesB_actionPerformed(e);
    }

    void showTrainerNotesDialog(Student student) {
        String trainerId = "default-trainer";
        String traineeId = student.getID();

        java.util.Vector notes = TrainerNoteManager.getNotesForTrainee(traineeId);

        StringBuilder message = new StringBuilder();
        message.append("Trainer Notes for: ").append(student.getName()).append("\n\n");

        if (notes.size() == 0) {
            message.append("No notes yet.\n\n");
        } else {
            for (int i = 0; i < notes.size(); i++) {
                TrainerNote note = (TrainerNote) notes.get(i);
                message.append(note.getTimestamp()).append(":\n");
                message.append(note.getNoteText()).append("\n\n");
            }
        }

        message.append("Add a new note? (Click Yes)");

        int choice = JOptionPane.showConfirmDialog(
                this,
                message.toString(),
                "Trainer Notes - " + student.getName(),
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            String newNote = JOptionPane.showInputDialog(
                    this,
                    "Enter trainer note:",
                    "New Note",
                    JOptionPane.PLAIN_MESSAGE);

            if (newNote != null && !newNote.trim().isEmpty()) {
                TrainerNoteManager.createNote(trainerId, traineeId, newNote);
                JOptionPane.showMessageDialog(
                        this,
                        "Note added for " + student.getName());
            }
        }
    }

    class PopupListener extends MouseAdapter {
        public void mousePressed(MouseEvent e) {
            maybeShowPopup(e);
        }

        public void mouseReleased(MouseEvent e) {
            maybeShowPopup(e);
        }

        private void maybeShowPopup(MouseEvent e) {
            if (e.isPopupTrigger()) {
                studentPPMenu.show(e.getComponent(), e.getX(), e.getY());
            }
        }
    }

    public void refresh() {
        studentsTable.refresh();
    }
}
package memoranda.ui;

import memoranda.EventsManager;
import memoranda.EventsScheduler;
import memoranda.Student;
import memoranda.date.CalendarDate;
import memoranda.scheduling.ClassLevel;
import memoranda.scheduling.Scheduler;
import memoranda.trainer.Trainer;
import memoranda.util.CurrentStorage;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Calendar;
import java.util.Date;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;

/**
 * US19 Task 93
 * Creates UI for public class scheduling.
 * Allows for date/time and rank management
 * in scheduling.
 * NOTE: To change date/time, highlight the portion you want to change
 */
public class PublicClassScheduleDialog extends JDialog{
    // Owner inputs
    private JSpinner startDateTime;
    private JSpinner endDateTime;
    private JComboBox<String> trainingRank;

    // System Outputs
    private JLabel errorLabel;

    // Buttons
    private JButton confirmButton;
    private JButton cancelButton;

    public boolean CANCELLED = false;

    private Scheduler scheduler;

    public PublicClassScheduleDialog(Frame parent, Scheduler scheduler) {
        super(parent, "Schedule Public Class", true);
        this.scheduler = scheduler;
        buildUI();
        pack();
        setLocationRelativeTo(parent);
    }

    private void buildUI() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(30, 100, 30, 100);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Start Date/Time
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(new JLabel("Start Date and Time:"), gbc);
        startDateTime = new JSpinner(new SpinnerDateModel());
        gbc.gridx = 1;
        mainPanel.add(startDateTime, gbc);

        // End Date/Time
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(new JLabel("End Date and Time:"), gbc);
        endDateTime = new JSpinner(new SpinnerDateModel());
        gbc.gridx = 1;
        mainPanel.add(endDateTime, gbc);

        // Training Rank
        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(new JLabel("Training Rank:"), gbc);
        trainingRank = new JComboBox<>(new String[]{"Beginner", "Advanced"});
        gbc.gridx = 1;
        mainPanel.add(trainingRank, gbc);

        // Error label
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        errorLabel = new JLabel();
        errorLabel.setForeground(Color.RED);
        mainPanel.add(errorLabel, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        confirmButton = new JButton("Confirm");
        cancelButton = new JButton("Cancel");
        buttonPanel.add(confirmButton);
        buttonPanel.add(cancelButton);

        confirmButton.addActionListener(e -> confirm());
        cancelButton.addActionListener(e -> cancel());

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(mainPanel, BorderLayout.CENTER);
        getContentPane().add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * US19 Task 94/95/96/97
     * Validates whether owner input is successful
     *
     * NOTE: This currently accepts a valid date/time and training
     * rank based on trainer availability. This does not handle appointments and
     * time conflicts, since only the start of the class is handled and not time
     * durations. This also includes the class successfully being scheduled but
     * not appearing outside the dialog ("GO")
     */
    private void confirm() {
        Date start = getStartDateTime();
        Date end = getEndDateTime();
        String requiredRank = getTrainingRank();
        ClassLevel classLevel;

        if ("Beginner".equals(requiredRank)) {
            classLevel = memoranda.scheduling.ClassLevel.BEGINNER;
        } else if ("Advanced".equals(requiredRank)) {
            classLevel = memoranda.scheduling.ClassLevel.ADVANCED;
        } else {
            throw new RuntimeException("Invalid class level selected");
        }

        Date now = new Date();
        if (start.before(now)) {
            errorLabel.setText("Invalid start date/time. Please select an available date/time.");
            return;
        }

        if (!end.after(start)) {
            errorLabel.setText("End time must be after start time.");
            return;
        }

        /**
         * US19 Task 97
         * Error checking when there is no room or trainer
         */
        try {
            scheduler.publicClassScheduling(start, end, requiredRank, classLevel);

            // US138 Task 151: Initialize trainer values to display in Events
            Trainer assignedTrainer = scheduler.getScheduledTrainer(start);
            String trainerName = assignedTrainer.getName();
            String trainerBeltRank = assignedTrainer.getBeltRank();

            // US138 Task 151: Converts start time to
            // individual hour and minute values
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(start);
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            // US138 Task 151: Displays public class UI in Events
            CalendarDate calendarDate = new CalendarDate(start);
            EventsManager.createEvent(calendarDate, hour, minute, "Public Class: " + " | Class Level- "
                    + classLevel + " | Start Time- " + start + " | End Time- " + end + " | Trainer- "
                    + trainerName + " | Trainer Belt Rank- " + trainerBeltRank + " | Trainer Rank- " + requiredRank + " | Students- 0");

            // US138 Task 151: Stores and initializes the scheduled class to display in Events
            CurrentStorage.get().storeEventsManager();
            EventsScheduler.init();

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Class has been scheduled for " + start + " with a trainer of rank "
                            + requiredRank + ".","Class Scheduled", javax.swing.JOptionPane.INFORMATION_MESSAGE
            );

            dispose();
        } catch (RuntimeException exception) {
            errorLabel.setText(exception.getMessage());
        }
    }

    private void cancel() {
        CANCELLED = true;
        dispose();
    }

    public Date getStartDateTime() {
        return (Date) startDateTime.getValue();
    }

    public Date getEndDateTime() {
        return (Date) endDateTime.getValue();
    }

    public String getTrainingRank() {
        return (String) trainingRank.getSelectedItem();
    }
}
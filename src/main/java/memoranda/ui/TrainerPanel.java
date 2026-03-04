
package memoranda.ui;

import memoranda.trainer.Trainer;
import memoranda.trainer.TrainerManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.DayOfWeek;
import java.time.LocalTime;

public class TrainerPanel extends JPanel {
    private DefaultListModel<String> trainerListModel;
    private JList<String> trainerList;
    private JTextField nameField;

    private JComboBox<String> beltRankCombo;
    private JComboBox<String> trainingRankCombo;

    private JComboBox<Trainer> scheduleTrainerCombo;
    private JComboBox<DayOfWeek> dayCombo;
    private JComboBox<String> startHourCombo;
    private JComboBox<String> endHourCombo;
    private JTable scheduleTable;
    private DefaultTableModel scheduleTableModel;
<<<<<<< HEAD
    
   private static final String[] BELT_RANKS = {
        "White Belt",
        "Yellow Belt", 
        "Orange Belt",
        "Purple Belt",
        "Blue Belt",
        "Blue Belt (Stripe)",        
        "Green Belt",
        "Green Belt (Stripe)",       
        "Brown1 Belt",  
        "Brown2 Belt",  
        "Brown3 Belt",  
        "Black1 Belt",     
        "Black2 Belt",     
        "Black3 Belt",      
        "Master"
};
    
    private static final String[] TRAINING_RANKS = {
        "Beginner",
        "Advanced",
        "Beginner and Advanced"
};
    
=======

    private static final String[] BELT_RANKS = {
            "White Belt",
            "Yellow Belt",
            "Orange Belt",
            "Purple Belt",
            "Blue Belt",
            "Blue Belt (Stripe)",
            "Green Belt",
            "Green Belt (Stripe)",
            "Brown1 Belt",
            "Brown2 Belt",
            "Brown3 Belt",
            "Black1 Belt",
            "Black2 Belt",
            "Black3 Belt",
            "Master"
    };

    private static final String[] TRAINING_RANKS = {
            "Beginner",
            "Advanced",
            "Beginner and Advanced"
    };

>>>>>>> origin/US138-class-events
    public TrainerPanel() {
        setLayout(new BorderLayout());

        // LEFT SIDE - Adding trainers
        JPanel leftPanel = createTrainerListPanel();

        // RIGHT SIDE - Setting weekly hours
        JPanel rightPanel = createWeeklySchedulePanel();

        // Splitting the screen
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        splitPane.setDividerLocation(350);
        add(splitPane, BorderLayout.CENTER);
    }

    // LEFT PANEL - Adding trainers with DROPDOWNS
    private JPanel createTrainerListPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        trainerListModel = new DefaultListModel<>();
        trainerList = new JList<>(trainerListModel);
        nameField = new JTextField();

        // Belt rank dropdown
        beltRankCombo = new JComboBox<>(BELT_RANKS);
        beltRankCombo.setSelectedItem("Black1 Belt"); // Default for trainers
<<<<<<< HEAD
        
        // Training rank dropdown
        trainingRankCombo = new JComboBox<>(TRAINING_RANKS);
        trainingRankCombo.setSelectedItem("Beginner"); // Default
        
=======

        // Training rank dropdown
        trainingRankCombo = new JComboBox<>(TRAINING_RANKS);
        trainingRankCombo.setSelectedItem("Beginner"); // Default

>>>>>>> origin/US138-class-events
        JButton addTrainerButton = new JButton("Add Trainer");

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Add New Trainer"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        formPanel.add(nameField, gbc);

        // Belt rank row
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        formPanel.add(new JLabel("Belt Rank:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        formPanel.add(beltRankCombo, gbc);

        // Training rank row
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;
        formPanel.add(new JLabel("Training Rank:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        formPanel.add(trainingRankCombo, gbc);

        // Button row
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(addTrainerButton, gbc);

        panel.add(new JScrollPane(trainerList), BorderLayout.CENTER);
        panel.add(formPanel, BorderLayout.SOUTH);

        addTrainerButton.addActionListener(e -> addTrainer());

        return panel;
    }

    private JPanel createWeeklySchedulePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("My Weekly Schedule"));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Trainer:"));
        scheduleTrainerCombo = new JComboBox<>();
        refreshScheduleTrainerCombo();
        scheduleTrainerCombo.addActionListener(e -> refreshScheduleTable());
        topPanel.add(scheduleTrainerCombo);
        panel.add(topPanel, BorderLayout.NORTH);

        scheduleTableModel = new DefaultTableModel(
                new Object[]{"Day", "Working Hours"}, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        scheduleTable = new JTable(scheduleTableModel);
        scheduleTable.setRowHeight(25);
        JScrollPane tableScroll = new JScrollPane(scheduleTable);
        panel.add(tableScroll, BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Day:"), gbc);
        gbc.gridx = 1;
        dayCombo = new JComboBox<>(DayOfWeek.values());
        formPanel.add(dayCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Start Time:"), gbc);
        gbc.gridx = 1;
        startHourCombo = new JComboBox<>(generateHours());
        startHourCombo.setSelectedItem("09:00");
        formPanel.add(startHourCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("End Time:"), gbc);
        gbc.gridx = 1;
        endHourCombo = new JComboBox<>(generateHours());
        endHourCombo.setSelectedItem("17:00");
        formPanel.add(endHourCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        JButton setHoursButton = new JButton("Set Hours");
        setHoursButton.addActionListener(e -> setWorkingHours());
        formPanel.add(setHoursButton, gbc);

        gbc.gridy = 4;
        JButton clearButton = new JButton("Clear Selected Day");
        clearButton.addActionListener(e -> clearWorkingHours());
        formPanel.add(clearButton, gbc);

        panel.add(formPanel, BorderLayout.SOUTH);

        return panel;
    }

    private String[] generateHours() {
        String[] hours = new String[24];
        for (int i = 0; i < 24; i++) {
            hours[i] = String.format("%02d:00", i);
        }
        return hours;
    }

    private void refreshScheduleTrainerCombo() {
        scheduleTrainerCombo.removeAllItems();
        for (Trainer t : TrainerManager.getTrainers()) {
            scheduleTrainerCombo.addItem(t);
        }
    }

    private void refreshScheduleTable() {
        scheduleTableModel.setRowCount(0);
        Trainer trainer = (Trainer) scheduleTrainerCombo.getSelectedItem();
        if (trainer == null) return;

        for (DayOfWeek day : DayOfWeek.values()) {
            String hours = trainer.getHoursForDay(day);
            scheduleTableModel.addRow(new Object[]{day, hours});
        }
    }

    private void setWorkingHours() {
        Trainer trainer = (Trainer) scheduleTrainerCombo.getSelectedItem();
        if (trainer == null) {
            JOptionPane.showMessageDialog(this, "Please select a trainer.");
            return;
        }

        DayOfWeek day = (DayOfWeek) dayCombo.getSelectedItem();
        String startStr = (String) startHourCombo.getSelectedItem();
        String endStr = (String) endHourCombo.getSelectedItem();

        LocalTime start = LocalTime.parse(startStr);
        LocalTime end = LocalTime.parse(endStr);

        if (!end.isAfter(start)) {
            JOptionPane.showMessageDialog(this, "End time must be after start time.");
            return;
        }

        trainer.setWorkHours(day, start, end);
        refreshScheduleTable();
        JOptionPane.showMessageDialog(this,
                "Hours set for " + day + ": " + start + " - " + end);
    }

    private void clearWorkingHours() {
        int selectedRow = scheduleTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a day to clear.");
            return;
        }

        Trainer trainer = (Trainer) scheduleTrainerCombo.getSelectedItem();
        if (trainer == null) return;

        DayOfWeek day = (DayOfWeek) scheduleTableModel.getValueAt(selectedRow, 0);
        trainer.clearWorkHours(day);
        refreshScheduleTable();
        JOptionPane.showMessageDialog(this, "Hours cleared for " + day);
    }

    /**
<<<<<<< HEAD
    * US#147 Task#154: Validates if trainer's belt rank qualifies for selected training rank.
    */
=======
     * US#147 Task#154: Validates if trainer's belt rank qualifies for selected training rank.
     */
>>>>>>> origin/US138-class-events
    private boolean isQualifiedForTrainingRank(String beltRank, String trainingRank) {
        if (trainingRank.equals("Beginner")) {
            return true;
        }
<<<<<<< HEAD
        
        String[] advancedEligibleRanks = {
            "Green Belt",
            "Green Belt (Stripe)",
            "Brown1 Belt",
            "Brown2 Belt",
            "Brown3 Belt",
            "Black1 Belt",
            "Black2 Belt",
            "Black3 Belt",
            "Master"
        };
    
=======

        String[] advancedEligibleRanks = {
                "Green Belt",
                "Green Belt (Stripe)",
                "Brown1 Belt",
                "Brown2 Belt",
                "Brown3 Belt",
                "Black1 Belt",
                "Black2 Belt",
                "Black3 Belt",
                "Master"
        };

>>>>>>> origin/US138-class-events
        for (String eligibleRank : advancedEligibleRanks) {
            if (beltRank.equals(eligibleRank)) {
                return true;
            }
        }
<<<<<<< HEAD
        
        return false;
    }
        
=======

        return false;
    }

>>>>>>> origin/US138-class-events
    private void addTrainer() {
        String name = nameField.getText().trim();
        String beltRank = (String) beltRankCombo.getSelectedItem();
        String trainingRank = (String) trainingRankCombo.getSelectedItem();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a name");
            return;
        }
<<<<<<< HEAD
        
        // US#147 Task#154: Validate belt rank qualification
        if (!isQualifiedForTrainingRank(beltRank, trainingRank)) {
            JOptionPane.showMessageDialog(
                this, 
                "Belt rank '" + beltRank + "' is not qualified to teach " + trainingRank + " classes.\n\n" +
                "Advanced classes require Green Belt or higher.",
                "Invalid Qualification",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        
=======

        // US#147 Task#154: Validate belt rank qualification
        if (!isQualifiedForTrainingRank(beltRank, trainingRank)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Belt rank '" + beltRank + "' is not qualified to teach " + trainingRank + " classes.\n\n" +
                            "Advanced classes require Green Belt or higher.",
                    "Invalid Qualification",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

>>>>>>> origin/US138-class-events
        Trainer trainer = new Trainer(name, beltRank, trainingRank);
        TrainerManager.addTrainer(trainer);
        trainerListModel.addElement(name + " - " + beltRank + " - " + trainingRank);

        // Clear and reset
        nameField.setText("");
        beltRankCombo.setSelectedItem("Black1 Belt");
        trainingRankCombo.setSelectedItem("Beginner");
<<<<<<< HEAD
        
=======

>>>>>>> origin/US138-class-events
        refreshScheduleTrainerCombo();

        try {
            WorkPanel workPanel = (WorkPanel) SwingUtilities.getAncestorOfClass(WorkPanel.class, this);
            if (workPanel != null && workPanel.trainerAppointmentsPanel != null) {
                workPanel.trainerAppointmentsPanel.refreshTrainerList();
            }
        } catch (Exception ex) {
            System.err.println("Could not refresh trainer appointments panel: " + ex.getMessage());
        }

        JOptionPane.showMessageDialog(this, "Trainer added successfully!");
    }
}
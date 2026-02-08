package memoranda.ui;

import memoranda.trainer.Trainer;
import memoranda.trainer.TrainerManager;
import memoranda.appointment.AppointmentSlot;
import memoranda.appointment.AppointmentManager;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class TrainerAppointmentsPanel extends JPanel {

    private JComboBox<Trainer> trainerComboBox;
    private JTable appointmentTable;
    private DefaultTableModel tableModel;
    private JComboBox<Integer> dayCombo;
    private JComboBox<String> monthCombo;
    private JComboBox<Integer> yearCombo;
    private JComboBox<String> startTimeCombo;
    private JComboBox<String> endTimeCombo;
    private JButton addButton;

    public TrainerAppointmentsPanel() {
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Select Trainer:"));
        trainerComboBox = new JComboBox<>();
        for (Trainer t : TrainerManager.getTrainers()) {
            trainerComboBox.addItem(t);
        }
        trainerComboBox.addActionListener(e -> refreshTable());
        topPanel.add(trainerComboBox);

        JCheckBox showAllDatesCheckbox = new JCheckBox("Show all appointments", true);
        showAllDatesCheckbox.addActionListener(e -> refreshTable());
        topPanel.add(showAllDatesCheckbox);
    
    add(topPanel, BorderLayout.NORTH);
        add(topPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new Object[]{"Start", "End", "Booked"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        appointmentTable = new JTable(tableModel);
        appointmentTable.setFillsViewportHeight(true);
        appointmentTable.getTableHeader().setReorderingAllowed(false);

        JScrollPane tableScroll = new JScrollPane(appointmentTable);
        tableScroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                "Existing Appointments",
                TitledBorder.CENTER, TitledBorder.TOP));
        add(tableScroll, BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                "Add New Appointment", TitledBorder.CENTER, TitledBorder.TOP));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 7, 7, 7);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        formPanel.add(new JLabel("Date:"), gbc);
        gbc.gridx = 1;
        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        dayCombo = new JComboBox<>();
        for (int i = 1; i <= 31; i++) dayCombo.addItem(i);
        datePanel.add(dayCombo);
        monthCombo = new JComboBox<>(new String[]{
                "Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"});
        datePanel.add(monthCombo);
        yearCombo = new JComboBox<>();
        int currentYear = LocalDate.now().getYear();
        for (int i = currentYear; i <= currentYear + 5; i++) yearCombo.addItem(i);
        datePanel.add(yearCombo);
        formPanel.add(datePanel, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formPanel.add(new JLabel("Start Time:"), gbc);
        gbc.gridx = 1;
        startTimeCombo = new JComboBox<>(generateTimeSlots());
        formPanel.add(startTimeCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formPanel.add(new JLabel("End Time:"), gbc);
        gbc.gridx = 1;
        endTimeCombo = new JComboBox<>(generateTimeSlots());
        endTimeCombo.setSelectedIndex(1);
        formPanel.add(endTimeCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        addButton = new JButton("Add Appointment");
        formPanel.add(addButton, gbc);

        add(formPanel, BorderLayout.EAST);

        addButton.addActionListener(e -> addAppointment());

        dayCombo.addActionListener(e -> refreshTable());
        monthCombo.addActionListener(e -> refreshTable());
        yearCombo.addActionListener(e -> refreshTable());

        refreshTable();
    }
        public void refreshTrainerList() {
                trainerComboBox.removeAllItems();
                for (Trainer t : TrainerManager.getTrainers()) {
                    trainerComboBox.addItem(t);
                }
            }
        private String[] generateTimeSlots() {
        String[] slots = new String[13]; // 9 AM to 9 PM = 13 hours
        int hour = 9;
        for (int i = 0; i < slots.length; i++) {
            slots[i] = String.format("%02d:00", hour);
            hour++; // increment by 1 hour instead of 30 minutes
        }
        return slots;
    }

    private LocalDate getSelectedDate() {
        int day = (int) dayCombo.getSelectedItem();
        int month = monthCombo.getSelectedIndex() + 1;
        int year = (int) yearCombo.getSelectedItem();
        return LocalDate.of(year, month, day);
    }

    public void refreshTable() {
    tableModel.setRowCount(0);

    Trainer trainer = (Trainer) trainerComboBox.getSelectedItem();
    if (trainer == null) return;

    startTimeCombo.removeAllItems();
    endTimeCombo.removeAllItems();
    for (String t : generateTimeSlots()) {
        startTimeCombo.addItem(t);
        endTimeCombo.addItem(t);
    }

    LocalDate selectedDate = getSelectedDate();
    JCheckBox showAllCheckbox = null;
    for (Component c : ((JPanel)getComponent(0)).getComponents()) {
        if (c instanceof JCheckBox) {
            showAllCheckbox = (JCheckBox) c;
            break;
        }
    }
    boolean showAll = (showAllCheckbox != null && showAllCheckbox.isSelected());

    List<AppointmentSlot> slots = AppointmentManager.getSlots();
    for (AppointmentSlot slot : slots) {
        if (!slot.getTrainer().equals(trainer)) continue;
        if (showAll || slot.getStartTime().toLocalDate().equals(selectedDate)) {
            tableModel.addRow(new Object[]{
                    slot.getStartTime().toLocalDate() + " " + slot.getStartTime().toLocalTime(),
                    slot.getEndTime().toLocalTime(),
                    slot.isBooked() ? slot.getBookedBy() : "Available"
            });
        }
        
        if (slot.getStartTime().toLocalDate().equals(selectedDate)) {
            String usedStart = slot.getStartTime().toLocalTime().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm"));
            String usedEnd = slot.getEndTime().toLocalTime().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm"));
            startTimeCombo.removeItem(usedStart);
            endTimeCombo.removeItem(usedStart);
            endTimeCombo.removeItem(usedEnd);
        }
    }

    if (startTimeCombo.getItemCount() > 0) startTimeCombo.setSelectedIndex(0);
    if (endTimeCombo.getItemCount() > 1) endTimeCombo.setSelectedIndex(1);
}
 private void addAppointment() {
    System.out.println("Add appointment button clicked!");
    
    Trainer trainer = (Trainer) trainerComboBox.getSelectedItem();
    System.out.println("1. Got trainer: " + trainer);
    if (trainer == null) {
        System.out.println("Trainer is null, returning");
        return;
    }

    LocalDate date;
    try {
        date = getSelectedDate();
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, 
            "Invalid date selected. Please check the day/month combination.");
        return;
    }

    String startStr = (String) startTimeCombo.getSelectedItem();
    String endStr = (String) endTimeCombo.getSelectedItem();
    
    if (startStr == null || endStr == null) {
        JOptionPane.showMessageDialog(this, "Please select a valid start and end time.");
        return;
    }

    LocalDateTime start = LocalDateTime.of(date, LocalTime.parse(startStr));
    LocalDateTime end = LocalDateTime.of(date, LocalTime.parse(endStr));

    if (start.isBefore(LocalDateTime.now())) {
        JOptionPane.showMessageDialog(this, "Start time cannot be in the past.");
        return;
    }
    
    if (!end.isAfter(start)) {
        JOptionPane.showMessageDialog(this, "End time must be after start time.");
        return;
    }

    for (AppointmentSlot slot : AppointmentManager.getSlots()) {
        if (slot.getTrainer().equals(trainer) &&
            start.isBefore(slot.getEndTime()) &&
            end.isAfter(slot.getStartTime())) {
            System.out.println("Found overlap, showing dialog");
            JOptionPane.showMessageDialog(this, "This appointment overlaps with an existing one.");
            return;
        }
    }

    AppointmentSlot newSlot = new AppointmentSlot(trainer, start, end);
    AppointmentManager.addSlot(newSlot);
    dayCombo.setSelectedItem(start.getDayOfMonth());
    monthCombo.setSelectedIndex(start.getMonthValue() - 1);
    yearCombo.setSelectedItem(start.getYear());

    refreshTable();
    
    JOptionPane.showMessageDialog(this, "Appointment added successfully!");
}
}
package memoranda.ui;

import memoranda.EventsManager;
import memoranda.EventsScheduler;
import memoranda.date.CalendarDate;
import memoranda.trainer.Trainer;
import memoranda.trainer.TrainerManager;
import memoranda.appointment.AppointmentSlot;
import memoranda.appointment.AppointmentManager;
import memoranda.util.CurrentStorage;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Calendar;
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
    
    // Customer booking button
    private JButton bookButton;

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

        // Table with appointment slots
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
        
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(tableScroll, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bookButton = new JButton("Book Selected Appointment");
        bookButton.setFont(new Font("Dialog", Font.BOLD, 12));
        bookButton.addActionListener(e -> bookAppointment());
        buttonPanel.add(bookButton);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(centerPanel, BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                "Add New Appointment Slot (Trainer Only)", 
                TitledBorder.CENTER, TitledBorder.TOP));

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
        addButton = new JButton("Add Appointment Slot");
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
        String[] slots = new String[13]; // 9 AM to 9 PM 
        int hour = 9;
        for (int i = 0; i < slots.length; i++) {
            slots[i] = String.format("%02d:00", hour);
            hour++;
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
    
    private void bookAppointment() {
        int selectedRow = appointmentTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, 
                "Please select an appointment slot to book.",
                "No Selection", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String startInfo = (String) tableModel.getValueAt(selectedRow, 0);
        String bookedStatus = (String) tableModel.getValueAt(selectedRow, 2);
        
        // Checking if already booked
        if (!bookedStatus.equals("Available")) {
            JOptionPane.showMessageDialog(this, 
                "This appointment is already booked by: " + bookedStatus,
                "Already Booked", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Ask for customer name
        String customerName = JOptionPane.showInputDialog(this, 
            "Enter your name to book this appointment:",
            "Book Appointment",
            JOptionPane.QUESTION_MESSAGE);
        
        if (customerName == null || customerName.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Booking cancelled. Name is required.",
                "Cancelled", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        Trainer trainer = (Trainer) trainerComboBox.getSelectedItem();
        if (trainer == null) return;
        
        List<AppointmentSlot> slots = AppointmentManager.getSlots();
        for (AppointmentSlot slot : slots) {
            if (!slot.getTrainer().equals(trainer)) continue;
            
            String slotStartInfo = slot.getStartTime().toLocalDate() + " " + 
                                   slot.getStartTime().toLocalTime();
            
            if (slotStartInfo.equals(startInfo) && !slot.isBooked()) {
                slot.book(customerName.trim());
                refreshTable();
                JOptionPane.showMessageDialog(this, 
                    "Appointment booked successfully for " + customerName + "!",
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                return;
            }
        }
        
        JOptionPane.showMessageDialog(this, 
            "Failed to book appointment. Please try again.",
            "Error", 
            JOptionPane.ERROR_MESSAGE);
    }
    
    private void addAppointment() {
        Trainer trainer = (Trainer) trainerComboBox.getSelectedItem();
        if (trainer == null) {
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

        // US138 Task 152: Initialize trainer values to display in Events
        Trainer assignedTrainer = trainer;
        String trainerName = assignedTrainer.getName();
        String trainerBeltRank = assignedTrainer.getBeltRank();

        // US138 Task 152: Converts start time to
        // individual hour and minute values
        Calendar calendar = Calendar.getInstance();
        calendar.set(start.getYear(), start.getMonthValue() - 1, start.getDayOfMonth(),
                start.getHour(), start.getMinute(), start.getSecond());
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        // US138 Task 152: Displays private class appointment UI in Events
        CalendarDate calendarDate = new CalendarDate(calendar);
        EventsManager.createEvent(calendarDate, hour, minute, "Private Class: " + " | Start Time- " + start
                + " | End Time- " + end + " | Trainer- " + trainerName + " | Trainer Belt Rank- " + trainerBeltRank);

        // US138 Task 152: Stores and initializes the scheduled class to display in Events
        CurrentStorage.get().storeEventsManager();
        EventsScheduler.init();
        
        JOptionPane.showMessageDialog(this, "Appointment slot created successfully!");
    }
}
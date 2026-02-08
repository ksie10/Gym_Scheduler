package memoranda.ui;

import memoranda.trainer.Trainer;
import memoranda.trainer.TrainerManager;

import javax.swing.*;
import java.awt.*;

public class TrainerPanel extends JPanel {
    private DefaultListModel<String> trainerListModel;
    private JList<String> trainerList;
    private JTextField nameField, beltRankField, trainingRankField;
    
    public TrainerPanel() {
        setLayout(new BorderLayout());
        trainerListModel = new DefaultListModel<>();
        trainerList = new JList<>(trainerListModel);
        
        nameField = new JTextField();
        beltRankField = new JTextField();
        trainingRankField = new JTextField();
        
        JButton addTrainerButton = new JButton("Add Trainer");
        
        JPanel formPanel = new JPanel(new GridLayout(4, 2));
        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Belt Rank:"));
        formPanel.add(beltRankField);
        formPanel.add(new JLabel("Training Rank:"));
        formPanel.add(trainingRankField);
        formPanel.add(addTrainerButton);

        add(new JScrollPane(trainerList), BorderLayout.CENTER);
        add(formPanel, BorderLayout.SOUTH);
        addTrainerButton.addActionListener(e -> addTrainer());
    }

    private void addTrainer() {
        String name = nameField.getText().trim();
        String belt = beltRankField.getText().trim();
        String training = trainingRankField.getText().trim();
        
        if(name.isEmpty() || belt.isEmpty() || training.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }
        
        Trainer trainer = new Trainer(name, belt, training);
        TrainerManager.addTrainer(trainer);
        trainerListModel.addElement(name + " - " + belt + " - " + training);
        
        // Clear fields
        nameField.setText("");
        beltRankField.setText("");
        trainingRankField.setText("");
        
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
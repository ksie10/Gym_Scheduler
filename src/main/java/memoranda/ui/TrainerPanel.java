package memoranda.ui;

import memoranda.trainer.Trainer;
import memoranda.trainer.TrainerManager;

import javax.swing.*;
import java.awt.*;

public class TrainerPanel extends JPanel {
    private DefaultListModel<String> trainerListModel;
    private JList<String> trainerList;
    private JTextField nameField;
    
    private JComboBox<String> beltRankCombo;
    private JComboBox<String> trainingRankCombo;
    
    private static final String[] BELT_RANKS = {
        "White Belt",
        "Yellow Belt", 
        "Orange Belt",
        "Green Belt",
        "Blue Belt",
        "Purple Belt",
        "Brown Belt",
        "Red Belt",
        "Black Belt",
    };
    
    private static final String[] TRAINING_RANKS = {
        "Assistant Instructor",
        "Instructor",
        "Senior Instructor",
        "Master Instructor",
        "Head Instructor"
    };
    
    public TrainerPanel() {
        setLayout(new BorderLayout());
        trainerListModel = new DefaultListModel<>();
        trainerList = new JList<>(trainerListModel);
        
        nameField = new JTextField();
        
        // Belt rank dropdown
        beltRankCombo = new JComboBox<>(BELT_RANKS);
        beltRankCombo.setSelectedItem("Black Belt (1st Dan)"); 
        
        // Training rank dropdown
        trainingRankCombo = new JComboBox<>(TRAINING_RANKS);
        trainingRankCombo.setSelectedItem("Instructor"); 
        
        JButton addTrainerButton = new JButton("Add Trainer");
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Add New Trainer"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.weightx = 0.3;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        formPanel.add(nameField, gbc);
        
        // Belt rank row
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.weightx = 0.3;
        formPanel.add(new JLabel("Belt Rank:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        formPanel.add(beltRankCombo, gbc);
        
        // Training rank row
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.weightx = 0.3;
        formPanel.add(new JLabel("Training Rank:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        formPanel.add(trainingRankCombo, gbc);
        
        // Button row
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(addTrainerButton, gbc);

        add(new JScrollPane(trainerList), BorderLayout.CENTER);
        add(formPanel, BorderLayout.SOUTH);
        addTrainerButton.addActionListener(e -> addTrainer());
    }

    private void addTrainer() {
        String name = nameField.getText().trim();
        String beltRank = (String) beltRankCombo.getSelectedItem();
        String trainingRank = (String) trainingRankCombo.getSelectedItem();
        
        if(name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a name");
            return;
        }
        
        Trainer trainer = new Trainer(name, beltRank, trainingRank);
        TrainerManager.addTrainer(trainer);
        trainerListModel.addElement(name + " - " + beltRank + " - " + trainingRank);
        
        // Clear and reset
        nameField.setText("");
        beltRankCombo.setSelectedItem("Black Belt (1st Dan)");
        trainingRankCombo.setSelectedItem("Instructor");
        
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
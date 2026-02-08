package memoranda.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;

/**
 * US19 Task 19
 * Creates UI for public class scheduling.
 * Allows for data/time and rank management
 * in scheduling.
 */
public class PublicClassScheduleDialog extends JDialog{
    // Owner inputs
    private JSpinner date;
    private JSpinner time;
    private JComboBox<String> rank;

    // System Outputs
    private JLabel roomLabel;
    private JLabel trainerLabel;
    private JLabel errorLabel;

    // Buttons
    private JButton confirmButton;
    private JButton cancelButton;

    public boolean CANCELLED = false;

    public PublicClassScheduleDialog(Frame parent) {
        super(parent, "Schedule Public Class", true);
        buildUI();
        pack();
        setLocationRelativeTo(parent);
    }

    private void buildUI() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Date
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(new JLabel("Date:"), gbc);
        date = new JSpinner(new SpinnerDateModel());
        gbc.gridx = 1;
        mainPanel.add(date, gbc);

        // Time
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(new JLabel("Time:"), gbc);
        time = new JSpinner(new SpinnerDateModel());
        gbc.gridx = 1;
        mainPanel.add(time, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(new JLabel("Trainer Rank:"), gbc);
        rank = new JComboBox<>(new String[]{"Beginner", "Advanced"});
        gbc.gridx = 1;
        mainPanel.add(rank, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        mainPanel.add(new JLabel("Room:"), gbc);
        roomLabel = new JLabel("-");
        gbc.gridx = 1;
        mainPanel.add(roomLabel, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        mainPanel.add(new JLabel("Trainer:"), gbc);
        trainerLabel = new JLabel("-");
        gbc.gridx = 1;
        mainPanel.add(trainerLabel, gbc);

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

    // Will be implemented in future tasks for US19
    private void confirm() {

        dispose();
    }

    private void cancel() {
        CANCELLED = true;
        dispose();
    }

    public java.util.Date getDate() {
        return (java.util.Date) date.getValue();
    }

    public java.util.Date getTime() {
        return (java.util.Date) time.getValue();
    }

    public String getRank() {
        return (String) rank.getSelectedItem();
    }
}
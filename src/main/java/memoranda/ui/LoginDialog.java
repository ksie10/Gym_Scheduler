package memoranda.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 * Basic Login dialog (Task 26)
 * - Captures username + password
 * - Does NOT verify credentials yet (Task 30 will do that)
 */
public class LoginDialog extends JDialog {

    private final JTextField usernameField = new JTextField(18);
    private final JPasswordField passwordField = new JPasswordField(18);

    private boolean succeeded = false;

    public LoginDialog(Frame parent) {
        super(parent, "Login", true); // modal
        buildUi();
    }

    private void buildUi() {
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 8, 6, 8);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0; c.gridy = 0;
        form.add(new JLabel("Username:"), c);

        c.gridx = 1; c.gridy = 0;
        usernameField.setMinimumSize(new Dimension(200, usernameField.getPreferredSize().height));
        form.add(usernameField, c);

        c.gridx = 0; c.gridy = 1;
        form.add(new JLabel("Password:"), c);

        c.gridx = 1; c.gridy = 1;
        passwordField.setMinimumSize(new Dimension(200, passwordField.getPreferredSize().height));
        form.add(passwordField, c);

        JButton loginBtn = new JButton("Login");
        loginBtn.addActionListener(this::onLogin);

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> {
            succeeded = false;
            dispose();
        });

        JPanel buttons = new JPanel();
        buttons.add(loginBtn);
        buttons.add(cancelBtn);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(form, BorderLayout.CENTER);
        getContentPane().add(buttons, BorderLayout.SOUTH);

        getRootPane().setDefaultButton(loginBtn);

        setResizable(false);
        pack();
        setLocationRelativeTo(getParent());
    }

 private void onLogin(ActionEvent e) {
    String u = getUsername();
    String p = getPassword();

    // Validation
    if (!AuthService.isInputValid(u, p)) {
        JOptionPane.showMessageDialog(this,
                "Please enter both username and password.",
                "Login",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Verification
    if (!AuthService.verify(u, p)) {
        JOptionPane.showMessageDialog(this,
                "Invalid username or password.",
                "Login failed",
                JOptionPane.ERROR_MESSAGE);
        passwordField.setText("");
        return;
    }

    succeeded = true;
    AuthService.setCurrentUser(u);
    dispose();
}


    public boolean isSucceeded() {
        return succeeded;
    }

    public String getUsername() {
        return usernameField.getText() == null ? "" : usernameField.getText().trim();
    }

    public String getPassword() {
        char[] pw = passwordField.getPassword();
        return pw == null ? "" : new String(pw);
    }
}


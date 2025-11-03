import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginPage extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;

    private static final Font LABEL_FONT = new Font("SansSerif", Font.PLAIN, 18);
    private static final Font FIELD_FONT = new Font("SansSerif", Font.PLAIN, 16);
    private static final Font BUTTON_FONT = new Font("SansSerif", Font.PLAIN, 17);
    Color buttonColor = new Color(79, 79, 79);

    public LoginPage() {
        setTitle("Login");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Set up the layout
        JPanel panel = new JPanel();
        GridBagLayout layout = new GridBagLayout();
        panel.setLayout(layout);
        panel.setBackground(new Color(207, 207, 207));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        // Title label
        JLabel titleLabel = new JLabel("Restaurant Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(titleLabel, gbc);

        // Username label and text field
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(LABEL_FONT);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(usernameLabel, gbc);

        usernameField = new JTextField(20);
        usernameField.setFont(FIELD_FONT);
        usernameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(usernameField, gbc);

        // Password label and text field
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(LABEL_FONT);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(passwordLabel, gbc);

        passwordField = new JPasswordField(20);
        passwordField.setFont(FIELD_FONT);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(passwordField, gbc);

        // Login button
        JButton loginButton = new JButton("Login");
        loginButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        loginButton.setFont(BUTTON_FONT);
        loginButton.setBackground(buttonColor);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(loginButton, gbc);

        // Action listener for the login button
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Retrieve the username and password entered by the user
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                // Validate the login credentials
                if (validateLogin(username, password)) {
                    // If the username starts with "A", open the Admin GUI
                    if (username.startsWith("A")) {
                        new AdminGUI(username).setVisible(true);
                    }
                    // If the username starts with "S", open the Staff GUI
                    else if (username.startsWith("S")) {
                        new StaffGUI(username).setVisible(true);
                    }
                    // If the username doesn't start with "A" or "S", show an error message
                    else {
                        JOptionPane.showMessageDialog(null, "Invalid User ID prefix");
                    }
                    // Close the login window after successful login
                    dispose();
                }
                // If login credentials are invalid, show an error message
                else {
                    JOptionPane.showMessageDialog(null, "Invalid credentials");
                }
            }
        });
        // Add the panel containing the login components to the frame
        add(panel);
    }

    // Method to validate the login credentials
    private boolean validateLogin(String username, String password) {
        // Check if the username is 5 characters long and starts with "A" or "S"
        if (username.length() != 5 || (!username.startsWith("A") && !username.startsWith("S"))) {
            return false; // Return false if the username format is incorrect
        }

        // Attempt to connect to the database to validate the credentials
        try (Connection connection = DatabaseConnection.getConnection()) {
            if (connection == null) {
                return false;
            }

            // SQL query to select a user with the provided username and password
            String query = "SELECT * FROM Users WHERE Username = ? AND Password = ?";
            try (PreparedStatement stmt = connection.prepareStatement(query)) {
                // Set the parameters for the SQL query
                stmt.setString(1, username);
                stmt.setString(2, password);

                // Execute the query and check if any matching user is found
                try (ResultSet rs = stmt.executeQuery()) {
                    return rs.next();
                }
            }
            // Handle any SQL exceptions that may occur
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database connection error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return false;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginPage().setVisible(true));
    }
}

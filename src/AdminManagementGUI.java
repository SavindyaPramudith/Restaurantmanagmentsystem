import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.Vector;

public class AdminManagementGUI extends JPanel {
    private JTextField adminUsernameField;
    private JTextField adminPasswordField;
    private JButton addButton, updateButton, deleteButton, clearButton;
    private JTable adminTable;
    private DefaultTableModel tableModel;
    private String loggedInAdminUsername; // Store the logged-in admin's username

    // Define font sizes
    private static final Font LABEL_FONT = new Font("SansSerif", Font.PLAIN, 18);
    private static final Font FIELD_FONT = new Font("SansSerif", Font.PLAIN, 16);
    private static final Font BUTTON_FONT = new Font("SansSerif", Font.PLAIN, 17);
    Color buttonColor = new Color(79, 79, 79);

    public AdminManagementGUI(String loggedInAdminUsername) {

        this.loggedInAdminUsername = loggedInAdminUsername;  // Initialize the logged-in admin's username

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.BOTH;

        // Admin Panel for admin Management
        JPanel adminPanel = new JPanel(new GridBagLayout());
        adminPanel.setBackground(new Color(207, 207, 207));
        adminPanel.setPreferredSize(new Dimension(800, 300));
        adminPanel.setLayout(new GridBagLayout());
        GridBagConstraints adminGbc = new GridBagConstraints();
        adminGbc.insets = new Insets(15, 10, 15, 10);
        adminGbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(LABEL_FONT);
        adminGbc.gridx = 0;
        adminGbc.gridy = 0;
        adminPanel.add(usernameLabel, adminGbc);

        adminUsernameField = new JTextField(20);
        adminUsernameField.setFont(FIELD_FONT);
        adminUsernameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        adminGbc.gridx = 1;
        adminPanel.add(adminUsernameField, adminGbc);


        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(LABEL_FONT);
        adminGbc.gridx = 0;
        adminGbc.gridy = 1;
        adminPanel.add(passwordLabel, adminGbc);

        adminPasswordField = new JTextField(20);
        adminPasswordField.setFont(FIELD_FONT);
        adminPasswordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        adminGbc.gridx = 1;
        adminPanel.add(adminPasswordField, adminGbc);

        // Button Panel (inside Admin Panel)
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        GridBagConstraints buttonGbc = new GridBagConstraints();
        buttonGbc.insets = new Insets(5, 5, 5, 5);


        addButton = new JButton("Add Admin");
        addButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        addButton.setFont(BUTTON_FONT);
        addButton.setBackground(buttonColor);
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);

        updateButton = new JButton("Update Admin");
        updateButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        updateButton.setFont(BUTTON_FONT);
        updateButton.setBackground(buttonColor);
        updateButton.setForeground(Color.WHITE);
        updateButton.setFocusPainted(false);

        deleteButton = new JButton("Delete Admin");
        deleteButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        deleteButton.setFont(BUTTON_FONT);
        deleteButton.setBackground(buttonColor);
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);

        clearButton = new JButton("Clear Fields");
        clearButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        clearButton.setFont(BUTTON_FONT);
        clearButton.setBackground(buttonColor);
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);

        buttonGbc.gridx = 0;
        buttonGbc.gridy = 0;
        buttonPanel.add(addButton, buttonGbc);

        buttonGbc.gridx = 1;
        buttonPanel.add(updateButton, buttonGbc);

        buttonGbc.gridx = 2;
        buttonPanel.add(deleteButton, buttonGbc);

        buttonGbc.gridx = 3;
        buttonPanel.add(clearButton, buttonGbc);

        adminGbc.gridx = 0;
        adminGbc.gridy = 2;
        adminGbc.gridwidth = 2; // Spans across both columns
        adminPanel.add(buttonPanel, adminGbc);

        // Add Admin Panel to main layout
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(adminPanel, gbc);

        // Table Panel
        JPanel tablePanel = new JPanel(new GridBagLayout());
//        tablePanel.setBackground(new Color(207, 207, 207));

        String[] columnNames = {"Username", "Password"};
        tableModel = new DefaultTableModel(columnNames, 0);
        adminTable = new JTable(tableModel);

        // Customize table header
        adminTable.getTableHeader().setFont(new Font("SansSerif", Font.PLAIN, 14));
        adminTable.getTableHeader().setBackground(new Color(120, 120, 120));
        adminTable.getTableHeader().setForeground(Color.WHITE);
        adminTable.getTableHeader().setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        adminTable.setPreferredScrollableViewportSize(new Dimension(400, 150)); // Minimized width and height

        // Set font and row height
        adminTable.setFont(new Font("Arial", Font.PLAIN, 12));
        adminTable.setRowHeight(25);

        JScrollPane tableScrollPane = new JScrollPane(adminTable);
        tableScrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        tableScrollPane.setViewportBorder(BorderFactory.createLineBorder(Color.GRAY));

        GridBagConstraints tableGbc = new GridBagConstraints();
        tableGbc.insets = new Insets(10, 0, 10, 0);
        tableGbc.gridx = 0;
        tableGbc.gridy = 0;
        tableGbc.anchor = GridBagConstraints.CENTER;
        tablePanel.add(tableScrollPane, tableGbc);

        // Add Table Panel to main layout
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(tablePanel, gbc);



        // Add MouseListener to handle row clicks
        adminTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int row = adminTable.rowAtPoint(e.getPoint());
                if (row >= 0) {
                    String selectedUsername = adminTable.getValueAt(row, 0).toString();
                    adminUsernameField.setText(selectedUsername);
                    adminPasswordField.setText(adminTable.getValueAt(row, 1).toString());

                    adminUsernameField.setEditable(false);
                    // Lock fields if the selected username is not the logged-in admin
                    boolean isEditable = loggedInAdminUsername.equals(selectedUsername);
                    adminPasswordField.setEditable(isEditable);
                }

            }
        });

        // Add Admin Action
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addAdmin();
            }
        });

        // Update Admin Action
        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateAdmin();
            }
        });

        // Delete Admin Action
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteAdmin();
            }
        });

        // Clear Fields Action
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

        // Load Admins into Table
        loadAdmins();
    }


    private void loadAdmins() {
        // Load staff from the database into the table
        tableModel.setRowCount(0); // Clear existing rows

        String sql = "SELECT * FROM users WHERE username LIKE 'A%'";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getString("username"));
                row.add(rs.getString("password"));
                tableModel.addRow(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addAdmin() {
        // Enable the username field for input
        adminUsernameField.setEditable(true);

        String username = adminUsernameField.getText();
        String password = adminPasswordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username and Password cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validate username format (should start with "A" and be exactly 5 characters long)
        if (!username.matches("A\\d{4}")) {
            JOptionPane.showMessageDialog(null, "Username must start with 'A' and be in the format 'A0001'", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validate password length (at least 5 characters) and must contain at least one number
        if (password.length() < 5 || !password.matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(null, "Password must be at least 5 characters long and contain at least one number", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if the itemID exists in the database
        String checkSql = "SELECT COUNT(*) FROM users WHERE username = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement checkStmt = connection.prepareStatement(checkSql)) {

            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                int count = rs.getInt(1);
                if (count > 0) {
                    JOptionPane.showMessageDialog(null, "Admin username already exist. Please enter a valid username.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement countStmt = conn.prepareStatement("SELECT COUNT(*) FROM users WHERE role = 'Admin'");
             PreparedStatement insertStmt = conn.prepareStatement("INSERT INTO users (username, password, role) VALUES (?, ?, 'Admin')")) {

            ResultSet rs = countStmt.executeQuery();
            if (rs.next()) {
                int adminCount = rs.getInt(1);
                if (adminCount >= 3) {
                    JOptionPane.showMessageDialog(this, "Maximum number of admins reached. Remove an admin before adding a new one.", "Error", JOptionPane.ERROR_MESSAGE);
                    clearFields();
                    return;
                }
            }

            insertStmt.setString(1, username);
            insertStmt.setString(2, password);
            insertStmt.executeUpdate();

            JOptionPane.showMessageDialog(this, "Admin added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        loadAdmins(); // Refresh table
        clearFields();
    }

    private void updateAdmin() {
        int selectedRow = adminTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an admin to update.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String username = adminTable.getValueAt(selectedRow, 0).toString();
        String password = adminPasswordField.getText();

        if (!loggedInAdminUsername.equals(username)) {
            JOptionPane.showMessageDialog(this, "You can only update your own password.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validate input
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username and Password cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validate username format (should start with "S" and be exactly 5 characters long)
        if (!username.matches("A\\d{4}")) {
            JOptionPane.showMessageDialog(null, "Username must start with 'A' and be in the format 'A0001'", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validate password length (at least 5 characters) and must contain at least one number
        if (password.length() < 5 || !password.matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(null, "Password must be at least 5 characters long and contain at least one number", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if the logged-in admin is attempting to update their own password
        if (!username.equals(loggedInAdminUsername)) {
            JOptionPane.showMessageDialog(this, "You can only update your own password.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement updateStmt = conn.prepareStatement("UPDATE users SET password = ? WHERE username = ? ")) {

            updateStmt.setString(1, password);
            updateStmt.setString(2, username);
            updateStmt.executeUpdate();

            int rowsAffected = updateStmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null, "Admin updated successfully");
            } else {
                JOptionPane.showMessageDialog(null, "Failed to update Admin", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        loadAdmins(); // Refresh table
        clearFields();
    }

    private void deleteAdmin() {
        int selectedRow = adminTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an admin to delete.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String username = tableModel.getValueAt(selectedRow, 0).toString();

        int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete the Admin with username " + username + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement pstmt = connection.prepareStatement("DELETE FROM users WHERE username = ?")) {

                // Set the username in the PreparedStatement
                pstmt.setString(1, username);

                int rowsAffected = pstmt.executeUpdate();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(null, "Admin member deleted successfully.");
                    loadAdmins(); // Refresh the table after deleting
                    clearFields(); // Clear the input fields
                } else {
                    JOptionPane.showMessageDialog(null, "Username not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearFields() {
        adminUsernameField.setEditable(true);
        adminPasswordField.setEditable(true);
        adminUsernameField.setText("");
        adminPasswordField.setText("");
        adminTable.clearSelection();
    }

}

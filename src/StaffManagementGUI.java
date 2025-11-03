import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.Vector;

public class StaffManagementGUI extends JPanel {

    private JTextField staffNameField;
    private JComboBox<String> staffRoleComboBox;
    private JTextField staffPasswordField;
    private JTextField searchField;
    private JTable staffTable;
    private DefaultTableModel tableModel;

    // Define font sizes
    private static final Font LABEL_FONT = new Font("SansSerif", Font.PLAIN, 18);
    private static final Font FIELD_FONT = new Font("SansSerif", Font.PLAIN, 16);
    private static final Font BUTTON_FONT = new Font("SansSerif", Font.PLAIN, 17);
    Color buttonColor = new Color(79, 79, 79);

    public StaffManagementGUI() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.BOTH;

        // Panel for staff management
        JPanel staffPanel = new JPanel();
        staffPanel.setBackground(new Color(207, 207, 207));
        staffPanel.setLayout(new GridBagLayout());
        GridBagConstraints staffGbc = new GridBagConstraints();
        staffGbc.insets = new Insets(7, 7, 7, 7);
        staffGbc.fill = GridBagConstraints.HORIZONTAL;

        // staff username
        JLabel staffUsernameLabel = new JLabel("Staff Username:");
        staffUsernameLabel.setFont(LABEL_FONT);
        staffGbc.gridx = 0;
        staffGbc.gridy = 0;
        staffGbc.anchor = GridBagConstraints.EAST;
        staffPanel.add(staffUsernameLabel, staffGbc);

        staffNameField = new JTextField(20);
        staffNameField.setFont(FIELD_FONT);
        staffNameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        staffGbc.gridx = 1;
        staffGbc.anchor = GridBagConstraints.WEST;
        staffPanel.add(staffNameField, staffGbc);

        // staff Role
        JLabel staffRoleLabel = new JLabel("Staff Role:");
        staffRoleLabel.setFont(LABEL_FONT);
        staffGbc.gridx = 0;
        staffGbc.gridy = 1;
        staffGbc.anchor = GridBagConstraints.EAST;
        staffPanel.add(staffRoleLabel, staffGbc);

        staffRoleComboBox = new JComboBox<>(new String[]{
                "Chef", "Waiter", "Bartender", "Barista", "Cleaner"
        });
        staffRoleComboBox.setFont(FIELD_FONT);
        staffRoleComboBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(0, 0, 0, 0)
        ));
        staffGbc.gridx = 1;
        staffGbc.anchor = GridBagConstraints.WEST;
        staffPanel.add(staffRoleComboBox, staffGbc);

        // staff Password
        JLabel staffPasswordLabel = new JLabel("Staff Password:");
        staffPasswordLabel.setFont(LABEL_FONT);
        staffGbc.gridx = 0;
        staffGbc.gridy = 2;
        staffGbc.anchor = GridBagConstraints.EAST;
        staffPanel.add(staffPasswordLabel, staffGbc);

        staffPasswordField = new JTextField(20);
        staffPasswordField.setFont(FIELD_FONT);
        staffPasswordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        staffGbc.gridx = 1;
        staffGbc.anchor = GridBagConstraints.WEST;
        staffPanel.add(staffPasswordField, staffGbc);

        // Buttons
        JButton addButton = new JButton("Add Staff");
        addButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        addButton.setFont(BUTTON_FONT);
        addButton.setBackground(buttonColor);
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        staffGbc.gridx = 0;
        staffGbc.gridy = 3;
        staffGbc.anchor = GridBagConstraints.CENTER;
        staffPanel.add(addButton, staffGbc);

        JButton updateButton = new JButton("Update Staff");
        updateButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        updateButton.setFont(BUTTON_FONT);
        updateButton.setBackground(buttonColor);
        updateButton.setForeground(Color.WHITE);
        updateButton.setFocusPainted(false);
        staffGbc.gridx = 1;
        staffGbc.anchor = GridBagConstraints.CENTER;
        staffPanel.add(updateButton, staffGbc);

        JButton removeButton = new JButton("Remove Staff");
        removeButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        removeButton.setFont(BUTTON_FONT);
        removeButton.setBackground(buttonColor);
        removeButton.setForeground(Color.WHITE);
        removeButton.setFocusPainted(false);
        staffGbc.gridx = 2;
        staffGbc.anchor = GridBagConstraints.CENTER;
        staffPanel.add(removeButton, staffGbc);

        JButton clearButton = new JButton("Clear Fields");
        clearButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        clearButton.setFont(BUTTON_FONT);
        clearButton.setBackground(buttonColor);
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        staffGbc.gridx = 3;
        staffGbc.anchor = GridBagConstraints.CENTER;
        staffPanel.add(clearButton, staffGbc);

        // Search Field
        searchField = new ItemManagementGUI.PlaceholderTextField("Search by Staff Username");
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        searchField.setColumns(20);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(searchField, gbc);

        // Search Button
        JButton searchButton = new JButton("Search");
        searchButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        searchButton.setBackground(buttonColor);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(searchButton, gbc);

        //Clear Button
        JButton searchClearButton = new JButton("Clear");
        searchClearButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        searchClearButton.setBackground(buttonColor);
        searchClearButton.setForeground(Color.WHITE);
        searchClearButton.setFocusPainted(false);
        gbc.gridx = 2;
        gbc.anchor = GridBagConstraints.WEST;
        add(searchClearButton, gbc);

        // Table for displaying Staff
        String[] columnNames = {"Staff Username", "Role", "Password"};
        tableModel = new DefaultTableModel(columnNames, 0);
        staffTable = new JTable(tableModel);

        // Customize table header
        staffTable.getTableHeader().setFont(new Font("SansSerif", Font.PLAIN, 14));
        staffTable.getTableHeader().setBackground(new Color(120, 120, 120));
        staffTable.getTableHeader().setForeground(Color.WHITE);
        staffTable.getTableHeader().setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));

        // Set font and row height
        staffTable.setFont(new Font("Arial", Font.PLAIN, 12));
        staffTable.setRowHeight(25);

        // Add the table to a scroll pane to allow scrolling
        JScrollPane scrollPane = new JScrollPane(staffTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        scrollPane.setViewportBorder(BorderFactory.createLineBorder(Color.GRAY));

        // Layout for item management panel and table
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 0.3;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        add(staffPanel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 0.7;
        gbc.fill = GridBagConstraints.BOTH;
        add(scrollPane, gbc);

        // Add MouseListener to handle row clicks
        staffTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int row = staffTable.rowAtPoint(e.getPoint());
                if (row >= 0) {
                    // Populate fields with selected row's data
                    staffNameField.setText(staffTable.getValueAt(row, 0).toString());
                    staffRoleComboBox.setSelectedItem(staffTable.getValueAt(row, 1).toString());
                    staffPasswordField.setText(staffTable.getValueAt(row, 2).toString());

                    // Lock the username field (make it non-editable)
                    staffNameField.setEditable(false);
                }
            }
        });

        // Add action listeners for buttons
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addStaff();
            }
        });


        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateStaff();
            }
        });

        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteStaff();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

        searchField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchStaff();
            }
        });

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchStaff();
            }
        });

        searchClearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearSearch();
            }
        });

        loadStaff();
    }

    private void addStaff() {

        // Enable the username field for input
        staffNameField.setEditable(true);

        // Retrieve input data
        String staffUsername = staffNameField.getText();
        String staffRole = (String) staffRoleComboBox.getSelectedItem();
        String staffPassword = staffPasswordField.getText();

        // Validate input
        if (staffUsername.isEmpty() || staffRole.isEmpty() || staffPassword.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill all required fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validate username format (should start with "S" and be exactly 5 characters long)
        if (!staffUsername.matches("S\\d{4}")) {
            JOptionPane.showMessageDialog(null, "Username must start with 'S' and be in the format 'S0001'", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validate password length (at least 5 characters) and must contain at least one number
        if (staffPassword.length() < 5 || !staffPassword.matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(null, "Password must be at least 5 characters long and contain at least one number", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if the itemID exists in the database
        String checkSql = "SELECT COUNT(*) FROM users WHERE username = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement checkStmt = connection.prepareStatement(checkSql)) {

            checkStmt.setString(1, staffUsername);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                int count = rs.getInt(1);
                if (count > 0) {
                    JOptionPane.showMessageDialog(null, "Staff username already exist. Please enter a valid username.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Add staff to database
        String sql = "INSERT INTO users (username, role, password) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, staffUsername);
            stmt.setString(2, staffRole);
            stmt.setString(3, staffPassword);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null, "Staff added successfully");
            } else {
                JOptionPane.showMessageDialog(null, "Failed to add Staff", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        // Optionally, refresh the table after adding
        loadStaff();
        clearFields();
    }

    private void updateStaff() {
        int selectedRow = staffTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an staff to update.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Retrieve input data
        String staffUsername = staffNameField.getText(); // Username field should be locked
        String staffRole = (String) staffRoleComboBox.getSelectedItem();
        String staffPassword = staffPasswordField.getText();

        // Validate input
        if (staffUsername.isEmpty() || staffRole.isEmpty() || staffPassword.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill all required fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validate username format (should start with "S" and be exactly 5 characters long)
        if (!staffUsername.matches("S\\d{4}")) {
            JOptionPane.showMessageDialog(null, "Username must start with 'S' and be in the format 'S0001'", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validate password length (at least 5 characters) and must contain at least one number
        if (staffPassword.length() < 5 || !staffPassword.matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(null, "Password must be at least 5 characters long and contain at least one number", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Update staff in the database
        String updateSql = "UPDATE users SET role = ?, password = ? WHERE username = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(updateSql)) {

            stmt.setString(1, staffRole);
            stmt.setString(2, staffPassword);
            stmt.setString(3, staffUsername);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null, "Staff updated successfully");
            } else {
                JOptionPane.showMessageDialog(null, "Failed to update Staff", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        // Refresh the table after updating
        loadStaff();
        clearFields();
    }

    private void deleteStaff() {
        String staffUsername = staffNameField.getText();

        if (staffUsername.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please select a staff member to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete the staff member with username " + staffUsername + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement pstmt = connection.prepareStatement("DELETE FROM users WHERE username = ?")) {

                // Set the username in the PreparedStatement
                pstmt.setString(1, staffUsername);

                int rowsAffected = pstmt.executeUpdate();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(null, "Staff member deleted successfully.");
                    loadStaff(); // Refresh the table after deleting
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
        staffNameField.setEditable(true);
        staffNameField.setText("");
        staffRoleComboBox.setSelectedIndex(0);
        staffPasswordField.setText("");
    }


    private void loadStaff() {
        // Load staff from the database into the table
        tableModel.setRowCount(0); // Clear existing rows

        String sql = "SELECT * FROM users WHERE username LIKE 'S%'";

        try (Connection connection = DatabaseConnection.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getString("username"));
                row.add(rs.getString("role"));
                row.add(rs.getString("password"));
                tableModel.addRow(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void searchStaff() {
        String searchUsername = searchField.getText().trim();  // Get the search text and remove any leading/trailing spaces

        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel); // Create a TableRowSorter for the table
        staffTable.setRowSorter(sorter); // Apply the sorter to the staff table

        if (searchUsername.length() > 0) {
            // Filter by the first column (assumed to be "username" column)
            sorter.setRowFilter(RowFilter.regexFilter("^" + searchUsername + ".*", 0));
        } else {
            // If the search field is empty, remove any filters
            sorter.setRowFilter(null);
        }
    }

    private void clearSearch() {
        searchField.setText("");
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        staffTable.setRowSorter(sorter);
        sorter.setRowFilter(null);
    }


}


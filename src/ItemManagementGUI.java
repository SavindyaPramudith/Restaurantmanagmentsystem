import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.Vector;

public class ItemManagementGUI extends JPanel {

    // GUI components
    private JTextField itemIDField;
    private JTextField itemNameField;
    private JTextField itemPriceField;
    private JTextField itemQuantityField;
    private JComboBox<String> itemTypeComboBox;
    private JComboBox<String> itemStatusComboBox;
    private JTextField searchField;
    private JTable itemTable;
    private DefaultTableModel tableModel;

    // Font and color settings
    private static final Font LABEL_FONT = new Font("SansSerif", Font.PLAIN, 18);
    private static final Font FIELD_FONT = new Font("SansSerif", Font.PLAIN, 16);
    private static final Font BUTTON_FONT = new Font("SansSerif", Font.PLAIN, 17);
    Color buttonColor = new Color(79, 79, 79);

    public ItemManagementGUI() {
        // Set layout for the main panel
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Add padding around components
        gbc.fill = GridBagConstraints.BOTH; // Allow components to grow both horizontally and vertically

        // Create panel for item management fields
        JPanel itemPanel = new JPanel();
        itemPanel.setBackground(new Color(207, 207, 207));
        itemPanel.setLayout(new GridBagLayout()); // Use GridBagLayout for item panel
        GridBagConstraints itemGbc = new GridBagConstraints();
        itemGbc.insets = new Insets(7, 7, 7, 7);
        itemGbc.fill = GridBagConstraints.HORIZONTAL;

        // Add Item ID label and field
        JLabel itemIDLabel = new JLabel("Item ID:");
        itemIDLabel.setFont(LABEL_FONT);
        itemGbc.gridx = 0;
        itemGbc.gridy = 0;
        itemGbc.anchor = GridBagConstraints.EAST; // Align label to the east
        itemPanel.add(itemIDLabel, itemGbc);

        itemIDField = new JTextField(20);
        itemIDField.setFont(FIELD_FONT);
        itemIDField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        )); // Set border for the text field
        itemGbc.gridx = 1;
        itemGbc.anchor = GridBagConstraints.WEST;
        itemPanel.add(itemIDField, itemGbc);

        // Add Item Name label and field
        JLabel itemNameLabel = new JLabel("Item Name:");
        itemNameLabel.setFont(LABEL_FONT);
        itemGbc.gridx = 0;
        itemGbc.gridy = 1;
        itemGbc.anchor = GridBagConstraints.EAST;
        itemPanel.add(itemNameLabel, itemGbc);

        itemNameField = new JTextField(20);
        itemNameField.setFont(FIELD_FONT);
        itemNameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        itemGbc.gridx = 1;
        itemGbc.anchor = GridBagConstraints.WEST;
        itemPanel.add(itemNameField, itemGbc);

        // Add Item Type label and combo box
        JLabel itemTypeLabel = new JLabel("Item Type:");
        itemTypeLabel.setFont(LABEL_FONT);
        itemGbc.gridx = 0;
        itemGbc.gridy = 2;
        itemGbc.anchor = GridBagConstraints.EAST;
        itemPanel.add(itemTypeLabel, itemGbc);

        itemTypeComboBox = new JComboBox<>(new String[]{
                "Appetizers",
                "Main Courses",
                "Seafood",
                "Meat Dishes",
                "Vegetarian Options",
                "Salads",
                "Soups",
                "Desserts",
                "Beverages"
        });
        itemTypeComboBox.setFont(FIELD_FONT);
        itemTypeComboBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(0, 0, 0, 0)
        ));
        itemGbc.gridx = 1;
        itemGbc.anchor = GridBagConstraints.WEST;
        itemPanel.add(itemTypeComboBox, itemGbc);

        // Add Item Price label and field
        JLabel itemPriceLabel = new JLabel("Item Price:");
        itemPriceLabel.setFont(LABEL_FONT);
        itemGbc.gridx = 0;
        itemGbc.gridy = 3;
        itemGbc.anchor = GridBagConstraints.EAST;
        itemPanel.add(itemPriceLabel, itemGbc);

        itemPriceField = new JTextField(20);
        itemPriceField.setFont(FIELD_FONT);
        itemPriceField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        itemGbc.gridx = 1;
        itemGbc.anchor = GridBagConstraints.WEST;
        itemPanel.add(itemPriceField, itemGbc);

        // Add Item Quantity label and field
        JLabel itemQuantityLabel = new JLabel("Item Quantity:");
        itemQuantityLabel.setFont(LABEL_FONT);
        itemGbc.gridx = 0;
        itemGbc.gridy = 4;
        itemGbc.anchor = GridBagConstraints.EAST;
        itemPanel.add(itemQuantityLabel, itemGbc);

        itemQuantityField = new JTextField(20);
        itemQuantityField.setFont(FIELD_FONT);
        itemQuantityField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        itemGbc.gridx = 1;
        itemGbc.anchor = GridBagConstraints.WEST;
        itemPanel.add(itemQuantityField, itemGbc);

//        // Add Item Status label and combo box
//        JLabel itemStatusLabel = new JLabel("Item Status:");
//        itemStatusLabel.setFont(LABEL_FONT);
//        itemGbc.gridx = 0;
//        itemGbc.gridy = 5;
//        itemGbc.anchor = GridBagConstraints.EAST;
//        itemPanel.add(itemStatusLabel, itemGbc);
//
//        itemStatusComboBox = new JComboBox<>(new String[]{"Available", "Out of Stock"});
//        itemStatusComboBox.setFont(FIELD_FONT);
//        itemStatusComboBox.setBorder(BorderFactory.createCompoundBorder(
//                BorderFactory.createLineBorder(Color.BLACK, 1),
//                BorderFactory.createEmptyBorder(0, 0, 0, 0)
//        ));
//        itemGbc.gridx = 1;
//        itemGbc.anchor = GridBagConstraints.WEST;
//        itemPanel.add(itemStatusComboBox, itemGbc);

        // Add action buttons (Add, Update, Delete, Clear)
        JButton addButton = new JButton("Add Item");
        addButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 1),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        addButton.setFont(BUTTON_FONT);
        addButton.setBackground(buttonColor);
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        itemGbc.gridx = 0;
        itemGbc.gridy = 6;
        itemGbc.anchor = GridBagConstraints.CENTER;
        itemPanel.add(addButton, itemGbc);

        JButton updateButton = new JButton("Update Item");
        updateButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        updateButton.setFont(BUTTON_FONT);
        updateButton.setBackground(buttonColor);
        updateButton.setForeground(Color.WHITE);
        updateButton.setFocusPainted(false);
        itemGbc.gridx = 1;
        itemGbc.anchor = GridBagConstraints.CENTER;
        itemPanel.add(updateButton, itemGbc);

        JButton deleteButton = new JButton("Delete Item");
        deleteButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        deleteButton.setFont(BUTTON_FONT);
        deleteButton.setBackground(buttonColor);
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);
        itemGbc.gridx = 2;
        itemGbc.anchor = GridBagConstraints.CENTER;
        itemPanel.add(deleteButton, itemGbc);

        JButton clearButton = new JButton("Clear Fields");
        clearButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        clearButton.setFont(BUTTON_FONT);
        clearButton.setBackground(buttonColor);
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        itemGbc.gridx = 3;
        itemGbc.anchor = GridBagConstraints.CENTER;
        itemPanel.add(clearButton, itemGbc);

        // Add search field and buttons
        searchField = new PlaceholderTextField("Search by Item ID");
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

        // Table for displaying items
        String[] columnNames = {"Item ID", "Name", "Type", "Price", "Quantity", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0);
        itemTable = new JTable(tableModel);

        // Customize table header
        itemTable.getTableHeader().setFont(new Font("SansSerif", Font.PLAIN, 14));
        itemTable.getTableHeader().setBackground(new Color(120, 120, 120));
        itemTable.getTableHeader().setForeground(Color.WHITE);
        itemTable.getTableHeader().setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));

        // Add the table to a scroll pane to allow scrolling
        JScrollPane scrollPane = new JScrollPane(itemTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        scrollPane.setViewportBorder(BorderFactory.createLineBorder(Color.GRAY));

        // Set font and row height
        itemTable.setFont(new Font("Arial", Font.PLAIN, 12));
        itemTable.setRowHeight(25);

        // Layout for item management panel and table
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 0.3;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        add(itemPanel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 0.7;
        gbc.fill = GridBagConstraints.BOTH;
        add(scrollPane, gbc);

        // Add MouseListener to handle row clicks
        itemTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int row = itemTable.rowAtPoint(e.getPoint());
                if (row >= 0) {
                    itemIDField.setText(itemTable.getValueAt(row, 0).toString());
                    itemNameField.setText(itemTable.getValueAt(row, 1).toString());
                    itemTypeComboBox.setSelectedItem(itemTable.getValueAt(row, 2).toString());
                    itemPriceField.setText(itemTable.getValueAt(row, 3).toString());
                    itemQuantityField.setText(itemTable.getValueAt(row, 4).toString());

                    // Lock the ID field (make it non-editable)
                    itemIDField.setEditable(false);
                }
            }
        });

        // Add action listeners for buttons
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addItem();
            }
        });

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateItem();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteItem();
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
                searchItems();
            }
        });

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchItems();
            }
        });

        searchClearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearSearch();
            }
        });

        loadItems();
    }

    // Add item to the database and table
    private void addItem() {

        // Enable the ID field for input
        itemIDField.setEditable(true);

        // Retrieve input data from fields
        String itemID = itemIDField.getText().trim();
        String itemName = itemNameField.getText().trim();
        String itemType = (String) itemTypeComboBox.getSelectedItem();
        String itemPriceStr = itemPriceField.getText().trim();
        String itemQuantityStr = itemQuantityField.getText().trim();

        // Validate input fields to ensure none are empty
        if (itemID.isEmpty() || itemName.isEmpty() || itemPriceStr.isEmpty() || itemQuantityStr.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill all required fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validate itemID format (should start with 'I' followed by 4 digits)
        if (!itemID.matches("I\\d{4}")) {
            JOptionPane.showMessageDialog(null, "Item ID must start with 'I' followed by 4 digits (e.g., I0001)", "Invalid Item ID", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double itemPrice;
        int itemQuantity;

        // Validate and parse price and quantity fields
        try {
            itemPrice = Double.parseDouble(itemPriceStr);
            itemQuantity = Integer.parseInt(itemQuantityStr);

            // Ensure price and quantity are positive
            if (itemPrice <= 0 || itemQuantity <= 0) {
                JOptionPane.showMessageDialog(null, "Price and Quantity must be positive numbers", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                return;
            }

        } catch (NumberFormatException e) {
            // Handle invalid number format for price or quantity
            JOptionPane.showMessageDialog(null, "Please enter valid numbers for Price and Quantity", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Determine the status based on quantity
        String itemStatus = (itemQuantity == 0) ? "Out of Stock" : "Available";

        // Check if the itemID already exists in the database
        String checkSql = "SELECT COUNT(*) FROM items WHERE itemID = ?";

        // Create a PreparedStatement to execute the checkSql
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement checkStmt = connection.prepareStatement(checkSql)) {

            // Set the itemID parameter in the SQL statement
            checkStmt.setString(1, itemID);

            // Execute the query and obtain the result set
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                // Retrieve the count of records with the specified itemID
                int count = rs.getInt(1);

                // Check if there are any records with the same itemID
                if (count > 0) {
                    // If itemID exists, show an error message and exit the method
                    JOptionPane.showMessageDialog(null, "Item ID already exist. Please enter a valid Item ID.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        } catch (SQLException e) {
            // Handle database errors
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }


        // Add the new item to the database
        String sql = "INSERT INTO items (itemID, ItemName, ItemType, Price, Quantity, Status) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, itemID);
            stmt.setString(2, itemName);
            stmt.setString(3, itemType);
            stmt.setDouble(4, itemPrice);
            stmt.setInt(5, itemQuantity);
            stmt.setString(6, itemStatus);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null, "Item added successfully");
            } else {
                JOptionPane.showMessageDialog(null, "Failed to add item", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        // Refresh the table to display the newly added item
        loadItems();
        // Clear input fields after adding item
        clearFields();
    }



    private void updateItem() {
        // // Retrieve input data from the form fields
        String itemID = itemIDField.getText();
        String itemName = itemNameField.getText();
        String itemType = (String) itemTypeComboBox.getSelectedItem();
        String itemPriceStr = itemPriceField.getText();
        String itemQuantityStr = itemQuantityField.getText();

        // Validate input fields, Ensure all fields are filled out
        if (itemID.isEmpty() || itemName.isEmpty() || itemPriceStr.isEmpty() || itemQuantityStr.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill all required fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double itemPrice;
        int itemQuantity;

        try {
            // Parse the itemPrice and itemQuantity fields into appropriate data types
            itemPrice = Double.parseDouble(itemPriceStr);
            itemQuantity = Integer.parseInt(itemQuantityStr);
        } catch (NumberFormatException e) {
            // Show an error message if the price or quantity fields contain invalid data
            JOptionPane.showMessageDialog(null, "Invalid price or quantity format", "Error", JOptionPane.ERROR_MESSAGE);
            return; // Exit the method if parsing fails
        }

        // Determine the status based on quantity
        String itemStatus = (itemQuantity == 0) ? "Out of Stock" : "Available";

        // Update item in the database
        String sql = "UPDATE items SET ItemName = ?, ItemType = ?, Price = ?, Quantity = ?, Status = ? WHERE itemID = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            // Set the parameters for the SQL query with the retrieved data
            stmt.setString(1, itemName);
            stmt.setString(2, itemType);
            stmt.setDouble(3, itemPrice);
            stmt.setInt(4, itemQuantity);
            stmt.setString(5, itemStatus);
            stmt.setString(6, itemID);

            // Execute the update operation
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                // Show a success message if the item was updated
                JOptionPane.showMessageDialog(null, "Item updated successfully");
            } else {
                JOptionPane.showMessageDialog(null, "Failed to update item", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException e) {
            // Handle SQL exceptions and show an error message
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        // Refresh the table after updating the item and clear the input fields
        loadItems();
        clearFields();
    }


    private void deleteItem() {
        // Retrieve the itemID from the form field
        String itemID = itemIDField.getText();

        // Validate that an itemID is selected
        if (itemID.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please select an item to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return; // Exit the method if no itemID is provided
        }

        // Confirm the deletion action with the user
        int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete the item with ID " + itemID + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            // If the user confirms, proceed with deletion
            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement pstmt = connection.prepareStatement("DELETE FROM items WHERE itemID = ?")) {

                // Set the itemID parameter in the SQL delete query
                pstmt.setString(1, itemID);
                int rowsAffected = pstmt.executeUpdate();

                if (rowsAffected > 0) {
                    // Show a success message if the item was deleted
                    JOptionPane.showMessageDialog(null, "Item deleted successfully.");
                    loadItems(); // Refresh the table after deleting
                    clearFields(); // Clear the input fields
                } else {
                    JOptionPane.showMessageDialog(null, "Item ID not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }


    private void clearFields() {
        // Enable the itemID field for input (for adding new items)
        itemIDField.setEditable(true);
        // Clear the input fields
        itemIDField.setText("");
        itemNameField.setText("");
        itemPriceField.setText("");
        itemQuantityField.setText("");
        // Reset the combo box to their default values
        itemTypeComboBox.setSelectedIndex(0);
    }


    private void searchItems() {
        // Retrieve the search term entered by the user and remove any leading/trailing whitespace
        String searchID = searchField.getText().trim();

        // Create a TableRowSorter to manage the sorting and filtering of the table's rows
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        itemTable.setRowSorter(sorter);

        // If the search term is not empty, apply a filter to the sorter to match the Item ID
        if (searchID.length() > 0) {
            sorter.setRowFilter(RowFilter.regexFilter(searchID, 0)); // Filter by Item ID
        } else {
            // If the search term is empty, remove any existing filters to show all items
            sorter.setRowFilter(null);
        }
    }


    private void clearSearch() {
        searchField.setText("");
        // Create a new TableRowSorter to reset the table's sorting and filtering
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        itemTable.setRowSorter(sorter);
        // Remove any existing filters to show all items in the table
        sorter.setRowFilter(null);
    }


    public void loadItems() {
        // Load items from the database into the table
        tableModel.setRowCount(0); // Clear existing rows

        // Connect to the database and retrieve all items from the 'items' table
        try (Connection connection = DatabaseConnection.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM items")) {

            // Iterate through the result set and add each item to the table model
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getString("itemID"));
                row.add(rs.getString("ItemName"));
                row.add(rs.getString("ItemType"));
                row.add(rs.getDouble("Price"));
                row.add(rs.getInt("Quantity"));
                row.add(rs.getString("Status"));
                tableModel.addRow(row);
            }

        } catch (SQLException e) {
            // Handle SQL exceptions and show an error message
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // JTextField class to display placeholder text in text fields
    public static class PlaceholderTextField extends JTextField {
        private String placeholder;

        // Constructor to set the placeholder text
        public PlaceholderTextField(String placeholder) {
            this.placeholder = placeholder;
            setText(placeholder); // Set the initial text to the placeholder
            setForeground(Color.GRAY); // Set the placeholder text colour to gray

            // Add a focus listener to handle the placeholder behaviour
            addFocusListener(new java.awt.event.FocusAdapter() {
                @Override
                public void focusGained(java.awt.event.FocusEvent e) {
                    // Clear the placeholder text when the field gains focus, and change text colour to black
                    if (getText().equals(placeholder)) {
                        setText("");
                        setForeground(Color.BLACK);
                    }
                }

                @Override
                public void focusLost(java.awt.event.FocusEvent e) {
                    // Restore the placeholder text if the field is empty when focus is lost, and change text colour to gray
                    if (getText().isEmpty()) {
                        setText(placeholder);
                        setForeground(Color.GRAY);
                    }
                }
            });
        }
    }
}

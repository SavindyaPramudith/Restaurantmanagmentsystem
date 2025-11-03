import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.sql.*;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;


public class PaymentProcessingGUI extends JPanel {

    private JTextField itemIdField;
    private JTextField quantityField;
    private JTextField amountField;
    private JLabel nameLabel;
    private JLabel priceLabel;
    private JLabel typeLabel;
    private JLabel quantityAvailableLabel;
    private JLabel totalLabel;
    private JLabel balanceLabel;
    private JTable cartTable;
    private Cart.CartTableModel cartTableModel;

    private double itemPrice;
    private int availableQuantity;

    private DecimalFormat df = new DecimalFormat("#.00");

    private List<Cart.CartItem> cart = new ArrayList<>();

    private static final Font LABEL_FONT = new Font("SansSerif", Font.PLAIN, 18);
    private static final Font FIELD_FONT = new Font("SansSerif", Font.PLAIN, 14);
    private static final Font BUTTON_FONT = new Font("SansSerif", Font.PLAIN, 17);
    Color buttonColor = new Color(79, 79, 79);

    // Constructor to initialize the PaymentProcessingGUI components
    public PaymentProcessingGUI() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints(); // Set layout manager
        gbc.insets = new Insets(10, 10, 10, 10); // Set padding
        gbc.fill = GridBagConstraints.BOTH;

        // Panel for Payments section
        JPanel paymentPanel = new JPanel();
        paymentPanel.setBackground(new Color(207, 207, 207));
        // Use GridBagLayout for flexible component arrangement within the panel
        paymentPanel.setLayout(new GridBagLayout());
        GridBagConstraints paymentGbc = new GridBagConstraints();
        paymentGbc.insets = new Insets(5, 5, 5, 5);
        // Set the fill behavior to stretch components horizontally within their grid cell
        paymentGbc.fill = GridBagConstraints.HORIZONTAL;


        // Item ID Label and Text Field
        JLabel itemIdLabel = new JLabel("Item ID:");
        itemIdLabel.setFont(LABEL_FONT);
        // Position the label in the first column and first row of the grid
        paymentGbc.gridx = 0;
        paymentGbc.gridy = 0;
        // Align the label to the right within its grid cell
        paymentGbc.anchor = GridBagConstraints.EAST;
        // Add the "Item ID" label to the payment panel
        paymentPanel.add(itemIdLabel, paymentGbc);

        itemIdField = new JTextField(20);
        itemIdField.setFont(FIELD_FONT);
        // Create a compound border for the text field with a black outer border and padding inside
        itemIdField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        // Position the text field in the second column of the first row
        paymentGbc.gridx = 1;
        paymentGbc.anchor = GridBagConstraints.WEST;
        paymentPanel.add(itemIdField, paymentGbc);

        // Search Button for fetching item details
        JButton searchButton = new JButton("Search");
        searchButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        searchButton.setBackground(buttonColor);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        // Position the button in the third column of the first row
        paymentGbc.gridx = 2;
        paymentGbc.anchor = GridBagConstraints.WEST;
        paymentPanel.add(searchButton, paymentGbc);

        // Item Name Label
        JLabel nameTitleLabel = new JLabel("Name:");
        nameTitleLabel.setFont(LABEL_FONT);
        paymentGbc.gridx = 0;
        paymentGbc.gridy = 1;
        paymentGbc.anchor = GridBagConstraints.EAST;
        paymentPanel.add(nameTitleLabel, paymentGbc);

        nameLabel = new JLabel(); // Display fetched item name
        paymentGbc.gridx = 1;
        paymentGbc.anchor = GridBagConstraints.WEST;
        paymentPanel.add(nameLabel, paymentGbc);

        // Item Price Label
        JLabel priceTitleLabel = new JLabel("Price:");
        priceTitleLabel.setFont(LABEL_FONT);
        paymentGbc.gridx = 0;
        paymentGbc.gridy = 2;
        paymentGbc.anchor = GridBagConstraints.EAST;
        paymentPanel.add(priceTitleLabel, paymentGbc);

        priceLabel = new JLabel(); // Display fetched item price
        paymentGbc.gridx = 1;
        paymentGbc.anchor = GridBagConstraints.WEST;
        paymentPanel.add(priceLabel, paymentGbc);

        // Item Type Label
        JLabel typeTitleLabel = new JLabel("Type:");
        typeTitleLabel.setFont(LABEL_FONT);
        paymentGbc.gridx = 0;
        paymentGbc.gridy = 3;
        paymentGbc.anchor = GridBagConstraints.EAST;
        paymentPanel.add(typeTitleLabel, paymentGbc);

        typeLabel = new JLabel();
        paymentGbc.gridx = 1;
        paymentGbc.anchor = GridBagConstraints.WEST;
        paymentPanel.add(typeLabel, paymentGbc);

        // Available Quantity Label
        JLabel quantityAvailableTitleLabel = new JLabel("Available Quantity:");
        quantityAvailableTitleLabel.setFont(LABEL_FONT);
        paymentGbc.gridx = 0;
        paymentGbc.gridy = 4;
        paymentGbc.anchor = GridBagConstraints.EAST;
        paymentPanel.add(quantityAvailableTitleLabel, paymentGbc);

        quantityAvailableLabel = new JLabel();
        paymentGbc.gridx = 1;
        paymentGbc.anchor = GridBagConstraints.WEST;
        paymentPanel.add(quantityAvailableLabel, paymentGbc);

        // Quantity Label and Text Field
        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setFont(LABEL_FONT);
        paymentGbc.gridx = 0;
        paymentGbc.gridy = 5;
        paymentGbc.anchor = GridBagConstraints.EAST;
        paymentPanel.add(quantityLabel, paymentGbc);

        quantityField = new JTextField(20);
        quantityField.setFont(FIELD_FONT);
        quantityField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        paymentGbc.gridx = 1;
        paymentGbc.anchor = GridBagConstraints.WEST;
        paymentPanel.add(quantityField, paymentGbc);

        // Button to add items to the cart
        JButton addToCartButton = new JButton("Add to Cart");
        addToCartButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        addToCartButton.setBackground(buttonColor);
        addToCartButton.setForeground(Color.WHITE);
        addToCartButton.setFocusPainted(false);
        paymentGbc.gridx = 2;
        paymentGbc.gridy = 5;
        paymentGbc.anchor = GridBagConstraints.CENTER;
        paymentPanel.add(addToCartButton, paymentGbc);

        // Button to remove item from the cart
        JButton clearCartButton = new JButton("Remove item from Cart");
        clearCartButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        clearCartButton.setBackground(buttonColor);
        clearCartButton.setForeground(Color.WHITE);
        clearCartButton.setFocusPainted(false);
        paymentGbc.gridx = 2;
        paymentGbc.gridy = 6;
        paymentGbc.anchor = GridBagConstraints.CENTER;
        paymentPanel.add(clearCartButton, paymentGbc);

        // New Panel for Payment Details (Total, Amount, Pay Button, Balance)
        JPanel paymentDetailsPanel = new JPanel(new GridBagLayout());
        GridBagConstraints paymentDetailsGbc = new GridBagConstraints();
        paymentDetailsGbc.insets = new Insets(5, 5, 5, 5);
        paymentDetailsGbc.fill = GridBagConstraints.HORIZONTAL;

        // Total
        totalLabel = new JLabel("Total: ");
        totalLabel.setFont(LABEL_FONT);
        paymentDetailsGbc.gridx = 0;
        paymentDetailsGbc.gridy = 0;
        paymentDetailsGbc.gridwidth = 2;
        paymentDetailsGbc.anchor = GridBagConstraints.WEST;
        paymentDetailsPanel.add(totalLabel, paymentDetailsGbc);

        // Amount Paid Label and Text Field
        JLabel amountLabel = new JLabel("Amount Paid:");
        amountLabel.setFont(LABEL_FONT);
        paymentDetailsGbc.gridx = 0;
        paymentDetailsGbc.gridy = 1;
        paymentDetailsGbc.gridwidth = 1;
        paymentDetailsGbc.anchor = GridBagConstraints.EAST;
        paymentDetailsPanel.add(amountLabel, paymentDetailsGbc);

        amountField = new JTextField(20);
        amountField.setFont(FIELD_FONT);
        amountField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        paymentDetailsGbc.gridx = 1;
        paymentDetailsGbc.gridy = 1;
        paymentDetailsGbc.gridwidth = 1;
        paymentDetailsGbc.anchor = GridBagConstraints.WEST;
        paymentDetailsPanel.add(amountField, paymentDetailsGbc);

        // Payment Button
        JButton paymentButton = new JButton("Pay");
        paymentButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        paymentButton.setBackground(buttonColor);
        paymentButton.setForeground(Color.WHITE);
        paymentButton.setFocusPainted(false);
        paymentDetailsGbc.gridx = 1;
        paymentDetailsGbc.gridy = 2;
        paymentDetailsGbc.gridwidth = 1;
        paymentDetailsGbc.anchor = GridBagConstraints.CENTER;
        paymentDetailsPanel.add(paymentButton, paymentDetailsGbc);

        // Label for displaying the balance after payment
        balanceLabel = new JLabel("Balance: ");
        balanceLabel.setFont(LABEL_FONT);
        paymentDetailsGbc.gridx = 0;
        paymentDetailsGbc.gridy = 3;
        paymentDetailsGbc.gridwidth = 2;
        paymentDetailsGbc.anchor = GridBagConstraints.WEST;
        paymentDetailsPanel.add(balanceLabel, paymentDetailsGbc);

        // Layout configuration for adding the payment panel
        gbc.gridx = 0; // Position the panel in the first column
        gbc.gridy = 2; // Position the panel in the third row
        gbc.gridwidth = 1;
        gbc.weightx = 0.3; // Allocate 30% of the width to the payment panel
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH; // Fill both horizontally and vertically
        add(paymentPanel, gbc); // Add the payment panel to the main layout


        // Initialize the cart only once to avoid reinitialization
        if (cart == null) {
            cart = new ArrayList<>();
        }

        //  Cart Table
        cartTableModel = new Cart.CartTableModel(); // Initialize the table model for the cart
        cartTable = new JTable(cartTableModel); // Create the table for displaying cart items
        JScrollPane cartScrollPane = new JScrollPane(cartTable); // Add a scroll pane for the cart table
        gbc.gridx = 1; // Position the scroll pane in the second column
        gbc.gridy = 2; // Position the scroll pane in the third row
        gbc.weightx = 0.7; // Allocate 70% of the width to the cart scroll pane
        gbc.fill = GridBagConstraints.BOTH;  // Fill both horizontally and vertically
        add(cartScrollPane, gbc); // Add the cart scroll pane to the main layout

        // Layout configuration for adding the payment details panel
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2; // Span the panel across two columns
        gbc.fill = GridBagConstraints.HORIZONTAL; // Fill horizontally only
        add(paymentDetailsPanel, gbc); // Add the payment details panel to the main layout


        // Action listener for searching items
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchItem();
            }
        });


        // Action listener for adding items to the cart
        addToCartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addToCart();  // Method to add item to the cart
            }
        });

        // Action listener for processing the payment
        paymentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String amountText = amountField.getText().trim(); // Get the amount entered by the user
                String totalText = totalLabel.getText().replace("Total: ", "").trim(); // Extract numeric part of total label

                if (amountText.isEmpty()) {
                    // Show error message if no amount is entered
                    JOptionPane.showMessageDialog(PaymentProcessingGUI.this, "Please enter the amount paid", "Error", JOptionPane.ERROR_MESSAGE);
                    return; // Stop further processing and allow the user to enter the amount
                }

                double total;
                double amountPaid;

                try {
                    // Parse total and amount values from the text fields
                    total = Double.parseDouble(totalText);
                    amountPaid = Double.parseDouble(amountText);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(PaymentProcessingGUI.this, "Invalid format for total or amount", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                // Check if the amount paid is less than the total amount
                if (amountPaid < total) {
                    JOptionPane.showMessageDialog(PaymentProcessingGUI.this, "Insufficient amount paid. Please enter a correct amount.", "Error", JOptionPane.ERROR_MESSAGE);
                    amountField.requestFocus(); // Focus on the amount field for correction
                    return;
                }

                processPayment(); // Proceed with payment processing
                printBill(); // Only print the bill after successful payment processing
            }
        });

        // Action listener for clearing an item from the cart
        clearCartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = cartTable.getSelectedRow(); // Get the selected row in the cart table

                if (selectedRow >= 0) {
                    // Remove the item from the cart list
                    String itemid = String.valueOf(cartTable.getValueAt(selectedRow,0));
                    Integer qty = (Integer) cartTable.getValueAt(selectedRow,3);
                    cart.remove(selectedRow);

                    // Update the cart table model to reflect the changes
                    cartTableModel.updateCart(cart);

                    // Reset the total label after removing an item
                    calculateTotal();
                    updateplusitemqty(itemid,qty);

                    JOptionPane.showMessageDialog(PaymentProcessingGUI.this, "Item removed from cart", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(PaymentProcessingGUI.this, "Please select an item to remove", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }



    private void searchItem() {
        String itemId = itemIdField.getText();
        // Check if the Item ID field is empty
        if (itemId.isEmpty()) {
            // Show an error message if no Item ID is entered
            JOptionPane.showMessageDialog(this, "Please enter Item ID", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // SQL query to retrieve item details based on the provided Item ID
        String sql = "SELECT ItemName, ItemType, Price, Quantity FROM items WHERE ItemID = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            // Set the Item ID parameter in the SQL query
            stmt.setString(1, itemId);
            ResultSet rs = stmt.executeQuery();

            // If the item is found, update the labels with the item details
            if (rs.next()) {
                nameLabel.setText(rs.getString("ItemName"));
                priceLabel.setText(String.valueOf(rs.getDouble("Price")));
                typeLabel.setText(rs.getString("ItemType"));
                availableQuantity = rs.getInt("Quantity");
                quantityAvailableLabel.setText(String.valueOf(availableQuantity));
                itemPrice = rs.getDouble("Price");
            } else {
                // Show an error message if the item is not found and clear the labels
                JOptionPane.showMessageDialog(this, "Item not found", "Error", JOptionPane.ERROR_MESSAGE);
                nameLabel.setText("");
                priceLabel.setText("");
                typeLabel.setText("");
                quantityAvailableLabel.setText("");
                itemPrice = 0;
                availableQuantity = 0;
            }

        } catch (SQLException ex) {
            // Handle any SQL errors that occur during the item search
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error retrieving item details", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addToCart() {
        String itemId = itemIdField.getText();
        String name = nameLabel.getText();
        String quantityText = quantityField.getText();

        // Validate that the Item ID, name, and quantity fields are not empty
        if (itemId.isEmpty() || name.isEmpty() || quantityText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please search for an item and enter quantity", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int quantity;
        try {
            // Attempt to parse the quantity entered by the user
            quantity = Integer.parseInt(quantityText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid quantity", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if the requested quantity exceeds the available quantity
        if (quantity > availableQuantity) {
            JOptionPane.showMessageDialog(this, "Insufficient quantity available", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Add the item to the cart
        cart.add(new Cart.CartItem(itemId, name, itemPrice, quantity));
        cartTableModel.updateCart(cart); // Update the cart table with the new item
        updateminusItemqty(itemId,quantity);
        calculateTotal();
        clearFields();
    }

    private void updateminusItemqty(String itemId, int quantity) {
        try (Connection connection = DatabaseConnection.getConnection()) {

            String sql = "UPDATE items SET Quantity = Quantity - ? WHERE ItemID = ?";
            try (PreparedStatement stmt = connection.prepareStatement(sql)) {
                stmt.setInt(1, quantity);
                stmt.setString(2, itemId);
                stmt.executeUpdate();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error updating item quantities", "Error", JOptionPane.ERROR_MESSAGE);
        }

    }

    private void updateplusitemqty(String itemid, Integer qty) {
        try (Connection connection = DatabaseConnection.getConnection()) {

            String sql = "UPDATE items SET Quantity = Quantity + ? WHERE ItemID = ?";
            try (PreparedStatement stmt = connection.prepareStatement(sql)) {
                stmt.setInt(1, qty);
                stmt.setString(2, itemid);
                stmt.executeUpdate();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error updating item quantities", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void updateCartTable() {
        // Update the cart table model with the current cart items
        cartTableModel.updateCart(cart);
        // Notify the table that the data has changed to refresh the display
        cartTableModel.fireTableDataChanged();
    }

    public void calculateTotal() {
        double total = 0;
        // Iterate through the cart items to calculate the total cost
        for (Cart.CartItem item : cart) {
            total += item.getPrice() * item.getQuantity();
        }
        totalLabel.setText("Total: " + df.format(total));
    }

    private void processPayment() {
        String amountText = amountField.getText();

        // Validate that the amount paid field is not empty
        if (amountText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter the amount paid", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Calculate the total cost of items in the cart
        double total = 0;
        for (Cart.CartItem item : cart) {
            total += item.getPrice() * item.getQuantity();
        }

        double amountPaid;
        try {
            // Parse the amount paid by the user
            amountPaid = Double.parseDouble(amountText);
        } catch (NumberFormatException e) {
            // Show an error message if the amount paid is not a valid number
            JOptionPane.showMessageDialog(this, "Please enter a valid amount", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if the amount paid is less than the total cost
        if (amountPaid < total) {
            JOptionPane.showMessageDialog(this, "Insufficient amount paid", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Calculate the balance to be returned to the customer
        double balance = amountPaid - total;
        balanceLabel.setText("Balance: " + df.format(balance));

        // Update item quantities in the database
//        updateItemQuantities();

        // Insert payment details into the purchase history
        addPurchaseHistory();

        JOptionPane.showMessageDialog(this, "Payment successful! Balance: " + df.format(balance), "Success", JOptionPane.INFORMATION_MESSAGE);

    }


    private void clearFields() {
        // Clear the input fields after adding an item to the cart or processing payment
        itemIdField.setText("");
        quantityField.setText("");
        nameLabel.setText("");
        priceLabel.setText("");
        typeLabel.setText("");
        quantityAvailableLabel.setText("");
    }

    private void clearPayment() {
        // Clear the cart and reset the payment-related fields after processing payment
        cart.clear();
        cartTableModel.updateCart(cart);
        totalLabel.setText("Total: ");
        amountField.setText("");
        balanceLabel.setText("Balance: ");
    }

    private void addPurchaseHistory() {
        // Insert the details of each item in the cart into the purchase history table
        String sql = "INSERT INTO PurchaseHistory (ItemName, Quantity, Price, Total) VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection()) {
            for (Cart.CartItem item : cart) {
                try (PreparedStatement stmt = connection.prepareStatement(sql)) {
                    stmt.setString(1, item.getName());
                    stmt.setInt(2, item.getQuantity());
                    stmt.setDouble(3, item.getPrice());
                    stmt.setDouble(4, item.getPrice() * item.getQuantity());
                    stmt.executeUpdate();
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving purchase history", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void printBill() {
        // Create a StringBuilder to store the bill details
        StringBuilder bill = new StringBuilder();
        bill.append("Bill Receipt\n");
        bill.append("===================================\n");

        // Append details of each item in the cart to the bill
        for (Cart.CartItem item : cart) {
            bill.append("Item: ").append(item.getName()).append("\n");
            bill.append("Quantity: ").append(item.getQuantity()).append("\n");
            bill.append("Price: ").append(df.format(item.getPrice())).append("\n");
            bill.append("Total: ").append(df.format(item.getPrice() * item.getQuantity())).append("\n");
            bill.append("-----------------------------------\n");
        }
        bill.append("===================================\n");

        // Extract numeric values from the total, amount, and balance labels
        String totalAmount = totalLabel.getText().replace("Total: ", "").trim();
        String amountPaid = amountField.getText().trim();
        String balance = balanceLabel.getText().replace("Balance: ", "").trim();

        // Append the total, amount paid, and balance to the bill
        bill.append("Total Amount: ").append(totalAmount).append("\n");
        bill.append("Amount Paid: ").append(amountPaid).append("\n");
        bill.append("Balance: ").append(balance).append("\n");

        // Display the bill in a dialog
        JOptionPane.showMessageDialog(this, bill.toString(), "Bill Receipt", JOptionPane.INFORMATION_MESSAGE);

        // Ask the user if they want to download the bill
        int choice = JOptionPane.showConfirmDialog(this, "Do you want to download the bill?", "Download Bill", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            downloadBill(bill.toString());
        }
        clearPayment();
    }

    private void downloadBill(String bill) {
        // Write the bill details to a text file
        try (FileWriter writer = new FileWriter("BillReceipt.txt")) {
            writer.write(bill);
            JOptionPane.showMessageDialog(this, "Bill downloaded successfully!", "Download Successful", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            // Show an error message if there's an issue downloading the bill
            JOptionPane.showMessageDialog(this, "Error downloading bill: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }



}
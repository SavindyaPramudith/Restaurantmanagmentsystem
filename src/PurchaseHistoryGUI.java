import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PurchaseHistoryGUI extends JPanel {

    // Table to display the purchase history
    private JTable purchaseTable;

    // Constructor to set up the PurchaseHistoryGUI panel
    public PurchaseHistoryGUI() {
        // Set the layout for the panel to BorderLayout
        setLayout(new BorderLayout());

        // Create a table with columns for Purchase History
        String[] columns = {"Purchase ID", "Item Name", "Quantity", "Price", "Total", "Date"};
        // Create a table model with the specified columns and no initial rows
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        purchaseTable = new JTable(model);

        // Customize table header
        purchaseTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        purchaseTable.getTableHeader().setBackground(new Color(120, 120, 120));
        purchaseTable.getTableHeader().setForeground(Color.WHITE);
        purchaseTable.getTableHeader().setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));

        // Set custom column widths
        TableColumnModel columnModel = purchaseTable.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(100); // Purchase ID
        columnModel.getColumn(1).setPreferredWidth(200); // Item Name
        columnModel.getColumn(2).setPreferredWidth(80);  // Quantity
        columnModel.getColumn(3).setPreferredWidth(100); // Price
        columnModel.getColumn(4).setPreferredWidth(100); // Total
        columnModel.getColumn(5).setPreferredWidth(150); // Date

        // Set font and row height
        purchaseTable.setFont(new Font("Arial", Font.PLAIN, 12));
        purchaseTable.setRowHeight(30);

        // Add the table to a scroll pane to allow scrolling
        JScrollPane scrollPane = new JScrollPane(purchaseTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        scrollPane.setViewportBorder(BorderFactory.createLineBorder(Color.GRAY));

        // Set the background color of the table
        purchaseTable.setBackground(new Color(224, 224, 224));

        // Add the scroll pane containing the table to the center of the panel
        add(scrollPane, BorderLayout.CENTER);

        // Load purchase history from the database
        loadPurchaseHistory();
    }

    // Method to load purchase history from the database and populate the table
    private void loadPurchaseHistory() {
        try (Connection connection = DatabaseConnection.getConnection()) {
            // SQL query to select all records from the PurchaseHistory table
            String query = "SELECT * FROM PurchaseHistory";
            try (PreparedStatement stmt = connection.prepareStatement(query);
                 ResultSet rs = stmt.executeQuery()) {

                // Get the table model to update the rows
                DefaultTableModel model = (DefaultTableModel) purchaseTable.getModel();
                model.setRowCount(0); // Clear any existing data in the table

                // Iterate through the result set and add each record to the table model
                while (rs.next()) {
                    int purchaseId = rs.getInt("PurchaseID");
                    String itemName = rs.getString("ItemName");
                    int quantity = rs.getInt("Quantity");
                    double price = rs.getDouble("Price");
                    double total = rs.getDouble("Total");
                    String date = rs.getString("Date");

                    // Add a new row to the table with the data from the current record
                    model.addRow(new Object[]{purchaseId, itemName, quantity, price, total, date});
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading purchase history: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import java.text.DecimalFormat;

public class Cart {
    // DecimalFormat to format prices and totals to two decimal places
    private static final DecimalFormat df = new DecimalFormat("#.00");

    // CartItem class to store item details in the cart
    public static class CartItem {
        private final String itemId;
        private final String name;
        private final double price;
        private final int quantity;

        public CartItem(String itemId, String name, double price, int quantity) {
            this.itemId = itemId;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        public String getItemId() {
            return itemId;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        public int getQuantity() {
            return quantity;
        }
    }

    // CartTableModel class to handle the JTable for the cart
    public static class CartTableModel extends AbstractTableModel {
        // Column names for the table
        private final String[] columnNames = {"Item ID", "Name", "Price", "Quantity", "Total"};
        // List to store CartItem objects representing the items in the cart
        private List<CartItem> cart = new ArrayList<>();

        // Method to update the cart with a new list of CartItem objects
        public void updateCart(List<CartItem> newCart) {
            this.cart = newCart; // Replace the old cart with the new one
            fireTableDataChanged(); //Notify the table that the data has changed
        }

        @Override
        public int getRowCount() {
            return cart.size();
        } // Return the number of items in the cart

        @Override
        public int getColumnCount() {
            return columnNames.length;
        }

        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            CartItem item = cart.get(rowIndex);
            // Return the appropriate value based on the column index
            switch (columnIndex) {
                case 0:
                    return item.getItemId();
                case 1:
                    return item.getName();
                case 2:
                    return df.format(item.getPrice());
                case 3:
                    return item.getQuantity();
                case 4:
                    return df.format(item.getPrice() * item.getQuantity());
                default:
                    return null;
            }
        }

        @Override
        public String getColumnName(int column) {
            return columnNames[column]; // Return the name of the specified column
        }
    }
}

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.TableColumnModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * This class represents the Admin GUI for the restaurant management system.
 */

public class AdminGUI extends JFrame {
    // Panels used for different management tasks
    private PaymentProcessingGUI paymentProcessingPanel;
    private ItemManagementGUI itemManagementPanel;
    private StaffManagementGUI staffManagementPanel;
    private PurchaseHistoryGUI purchaseHistoryPanel;
    private AdminManagementGUI adminManagementPanel;
    private JPanel contentPanel;
    private JPanel foodPanel;
    private CardLayout cardLayout;
    private String username;


    //Constructor to initialize the AdminGUI.
    public AdminGUI(String username) {
        this.username = username;

        setTitle("Admin Dashboard"); // Set the title of the window
        setSize(1300, 800); // Set the window size
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Set the close operation
        setLocationRelativeTo(null); // Center the window on the screen

        setLayout(new BorderLayout());

        // Create and add the header panel
        HeaderPanel headerPanel = new HeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // Create the main content panel with CardLayout to switch between different panels
        contentPanel = new JPanel();
        cardLayout = new CardLayout();
        contentPanel.setLayout(cardLayout); // To switch between different panels
        add(contentPanel, BorderLayout.CENTER);

        // Initialize the panels for various management tasks
        itemManagementPanel = new ItemManagementGUI();
        adminManagementPanel = new AdminManagementGUI(username);
        staffManagementPanel = new StaffManagementGUI();
        purchaseHistoryPanel = new PurchaseHistoryGUI();
        paymentProcessingPanel = new PaymentProcessingGUI();

        // Create and set up the food type panels
        foodPanel = new JPanel();
        foodPanel.setLayout(new GridLayout(3, 3, 10, 10)); // 3 rows x 3 columns grid layout
        addFoodTypePanels(); // Add panels for each food type
        contentPanel.add(foodPanel, "Food"); // Add the food panel to the content panel

        setVisible(true); // Make the window visible
    }

    // This class represents the header panel with navigation buttons.
    private class HeaderPanel extends JPanel implements ActionListener {


        public HeaderPanel() {
            setLayout(new BorderLayout());
            setBackground(new Color(173, 173, 173));  // Set the background color

            // Title label - Centered at the top
            JLabel titleLabel = new JLabel("ADMIN DASHBOARD - " + username, JLabel.CENTER);
            titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
            titleLabel.setForeground(new Color(25, 25, 25));
            titleLabel.setAlignmentX(CENTER_ALIGNMENT); // Center align the label
            add(titleLabel, BorderLayout.NORTH); // Add the title label to the header

            // Navigation panel under the title label
            JPanel navPanel = new JPanel();
            navPanel.setBackground(new Color(173, 173, 173));
            navPanel.setLayout(new FlowLayout(FlowLayout.CENTER)); // Center the buttons

            // Create navigation buttons
            String[] navItems = {"Manage Items","Manage Admin", "Manage Staff", "Purchase History", "Process Payments"};
            for (String item : navItems) {
                JButton navButton = createNavButton(item);
                navPanel.add(navButton);
            }
            add(navPanel, BorderLayout.CENTER); // Add the navigation panel to the header

            // Home button - Aligned to the left
            JPanel homePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            homePanel.setBackground(new Color(173, 173, 173));
            JButton homeButton = createNavButton("Home");
            homeButton.setBackground(new Color(58, 58, 58));
            homeButton.addActionListener(e -> showPanel(foodPanel)); // Show the food panel when clicked
            homePanel.add(homeButton);
            add(homePanel, BorderLayout.WEST); // Add the home button panel to the header

            // Logout button - Aligned to the right
            JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            logoutPanel.setBackground(new Color(173, 173, 173));
            JButton logoutButton = createNavButton("Logout");
            logoutButton.setBackground(new Color(192, 57, 43)); // Red color for logout
            logoutPanel.add(logoutButton);
            add(logoutPanel, BorderLayout.EAST); // Add the logout button panel to the header
        }


        //Creates a navigation button with specified text.
            private JButton createNavButton(String text) {
                JButton button = new JButton(text);
                button.setFont(new Font("SansSerif", Font.PLAIN, 18));
                button.setForeground(Color.WHITE);
                button.setBackground(new Color(58, 58, 58));
                button.setFocusPainted(false); // Remove focus border
                button.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.WHITE, 1),
                        BorderFactory.createEmptyBorder(5, 15, 5, 15)
                ));
                button.setActionCommand(text); // Set the action command for the button
                button.addMouseListener(new java.awt.event.MouseAdapter() { // Add hover effect
                    @Override
                    public void mouseEntered(java.awt.event.MouseEvent e) {
                        button.setBackground(new Color(79, 79, 79)); // Change background on hover
                        button.setForeground(Color.WHITE);
                    }

                    @Override
                    public void mouseExited(java.awt.event.MouseEvent e) {
                        if ("Logout".equals(text)) {
                            button.setBackground(new Color(192, 57, 43));
                        } else {
                            button.setBackground(new Color(58, 58, 58)); // Reset background color
                        }
                        button.setForeground(Color.WHITE);
                    }
                });
                button.addActionListener(this);// Add action listener for button clicks
                return button;
            }

        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand(); // Get the command from the clicked button

            try {
                switch (command) {
                    case "Manage Items":
                        showItemManagementPanel();
                        break;

                    case "Manage Admin":
                        showPanel(adminManagementPanel);
                        break;

                    case "Manage Staff":
                        showPanel(staffManagementPanel);
                        break;

                    case "Purchase History":
                        showPanel(purchaseHistoryPanel);
                        break;

                    case "Process Payments":
                        showPaymentProcessingPanel(); // Call the method to show the existing PaymentProcessingGUI
                        break;

                    case "Home":
                        showPanel(foodPanel);
                        refreshFoodPanel();
                        break;

                    case "Logout":
                        logout();
                        break;

                    default:
                        JOptionPane.showMessageDialog(this, "Unknown section: " + command);
                        break;
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }


        private void showPaymentProcessingPanel() {
            // Refresh the cart table and recalculate the total before showing the panel
            paymentProcessingPanel.updateCartTable(); // Ensure the cart table is refreshed
            paymentProcessingPanel.calculateTotal();  // Ensure the total is recalculated

            // Switch to the PaymentProcessingGUI panel
            showPanel(paymentProcessingPanel); // Reuse the existing PaymentProcessingGUI instance
        }

        private void showItemManagementPanel(){
            itemManagementPanel.loadItems(); // Load items from the database
            showPanel(itemManagementPanel);
        }

        private void refreshFoodPanel() {
            foodPanel.removeAll(); // Remove existing panels
            addFoodTypePanels(); // Re-add the food type panels with updated data
            foodPanel.revalidate();
            foodPanel.repaint();
        }
        private void showPanel(JPanel panel) {
            contentPanel.removeAll();
            contentPanel.add(panel);
            contentPanel.revalidate();
            contentPanel.repaint();
        }

        private void logout() {
            // Close the current StaffGUI window
            dispose();

            // Open the LoginPage window
            LoginPage LoginPage = new LoginPage();
            LoginPage.setVisible(true);
        }

    }

    // This method adds food type panels to the foodPanel
    private void addFoodTypePanels() {
        String[] foodTypes = {"Appetizers", "Main Courses", "Seafood", "Meat Dishes", "Vegetarian Options", "Salads", "Soups", "Desserts", "Beverages"};
        for (String foodType : foodTypes) {
            JPanel panel = createFoodTypePanel(foodType);
            foodPanel.add(panel);
        }
    }

    // Method to create a panel for displaying food items of a specific type
    private JPanel createFoodTypePanel(String foodType) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Create a titled border with the food type as the title
        TitledBorder titledBorder = BorderFactory.createTitledBorder(foodType);
        titledBorder.setTitleFont(new Font("SansSerif", Font.BOLD, 14));
        panel.setBorder(titledBorder);
        panel.setBackground(new Color(207, 207, 207));

        // Define column names for the table
        String[] columnNames = {"Item Name", "Quantity"};
        // Create a table to display food items with the specified column names and data
        JTable table = new JTable(getFoodItems(foodType), columnNames);

        // Customize table header
        table.getTableHeader().setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.getTableHeader().setBackground(new Color(120, 120, 120));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));

        TableColumnModel columnModel = table.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(180);
        columnModel.getColumn(1).setPreferredWidth(70);

        // Add the table to a scroll pane to allow scrolling
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        scrollPane.setViewportBorder(BorderFactory.createLineBorder(Color.GRAY));

        // Set font and row height
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setRowHeight(30);

        // Add the scroll pane to the center of the panel
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel; // Return the fully configured panel

    }

    // Method to retrieve food items from the database based on food type
    private Object[][] getFoodItems(String foodType) {
        List<Object[]> items = new ArrayList<>();
        String query = "SELECT ItemName, Quantity FROM items WHERE ItemType = ?";

        // Establish a database connection and prepare the SQL statement
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, foodType); // Set the food type parameter in the query
            ResultSet rs = stmt.executeQuery(); // Execute the query and obtain the result set

            // Iterate through the result set and add each item to the list
            while (rs.next()) {
                String itemName = rs.getString("ItemName");
                int quantity = rs.getInt("Quantity");
                items.add(new Object[]{itemName, quantity});
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            // Display an error message dialog if an exception occurs
            JOptionPane.showMessageDialog(this, "Error retrieving food items: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        // Convert the list of items to a two-dimensional array and return it
        return items.toArray(new Object[0][]);
    }




}

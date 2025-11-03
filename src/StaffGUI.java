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

public class StaffGUI extends JFrame {

    private PaymentProcessingGUI paymentProcessingPanel;
    private ItemManagementGUI itemManagementPanel;
    private PurchaseHistoryGUI purchaseHistoryPanel;
    private JPanel contentPanel;
    private JPanel foodPanel;
    private String username;

    public StaffGUI(String username) {
        this.username = username;

        setTitle("Staff Dashboard");
        setSize(1300, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        HeaderPanel headerPanel = new HeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // Initialize panels once
        itemManagementPanel = new ItemManagementGUI();
        purchaseHistoryPanel = new PurchaseHistoryGUI();
        paymentProcessingPanel = new PaymentProcessingGUI();

        contentPanel = new JPanel();
        contentPanel.setLayout(new CardLayout()); // To switch between different panels
        add(contentPanel, BorderLayout.CENTER);

        // Create and set up the food type panels
        foodPanel = new JPanel();
        foodPanel.setLayout(new GridLayout(3, 3, 10, 10)); // 3 rows x 3 columns grid
        addFoodTypePanels();
        contentPanel.add(foodPanel, "Food");

        setVisible(true);
    }

    private class HeaderPanel extends JPanel implements ActionListener {
        public HeaderPanel() {
            setLayout(new BorderLayout());
            setBackground(new Color(173, 173, 173));

            // Title label - Centered at the top
            JLabel titleLabel = new JLabel(" STAFF DASHBOARD - " + username, JLabel.CENTER);
            titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
            titleLabel.setForeground(new Color(25, 25, 25));
            titleLabel.setAlignmentX(CENTER_ALIGNMENT); // Center align the label
            add(titleLabel, BorderLayout.NORTH);

            /// Navigation panel under the title label
            JPanel navPanel = new JPanel();
            navPanel.setBackground(new Color(173, 173, 173));
            navPanel.setLayout(new FlowLayout(FlowLayout.CENTER)); // Center the buttons

            String[] navItems = {"Manage Items", "Purchase History", "Process Payments"};
            for (String item : navItems) {
                JButton navButton = createNavButton(item);
                navPanel.add(navButton);
            }
            add(navPanel, BorderLayout.CENTER);

            // Home button - Aligned to the left
            JPanel homePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            homePanel.setBackground(new Color(173, 173, 173));
            JButton homeButton = createNavButton("Home");
            homeButton.setBackground(new Color(58, 58, 58));
            homeButton.addActionListener(e -> showPanel(foodPanel));
            homePanel.add(homeButton);
            add(homePanel, BorderLayout.WEST);

            // Logout button - Aligned to the right
            JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            logoutPanel.setBackground(new Color(173, 173, 173));
            JButton logoutButton = createNavButton("Logout");
            logoutButton.setBackground(new Color(192, 57, 43)); // Red color for logout
            logoutPanel.add(logoutButton);
            add(logoutPanel, BorderLayout.EAST);
        }

        private JButton createNavButton(String text) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.PLAIN, 18));
            button.setForeground(Color.WHITE);
            button.setBackground(new Color(58, 58, 58));
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.WHITE, 1),
                    BorderFactory.createEmptyBorder(5, 15, 5, 15)
            ));
            button.setActionCommand(text);
            button.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    button.setBackground(new Color(79, 79, 79));
                    button.setForeground(Color.WHITE);
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    if ("Logout".equals(text)) {
                        button.setBackground(new Color(192, 57, 43));
                    } else {
                        button.setBackground(new Color(58, 58, 58));
                    }
                    button.setForeground(Color.WHITE);
                }
            });
            button.addActionListener(this);
            return button;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            try {
                switch (command) {
                    case "Manage Items":
                        showItemManagementPanel();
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
            itemManagementPanel.loadItems();
            showPanel(itemManagementPanel);
        }

        private void showPanel(JPanel panel) {
            contentPanel.removeAll();
            contentPanel.add(panel);
            contentPanel.revalidate();
            contentPanel.repaint();
        }

        private void refreshFoodPanel() {
            foodPanel.removeAll();
            addFoodTypePanels(); // Re-add the food type panels with updated data
            foodPanel.revalidate();
            foodPanel.repaint();
        }

        private void logout() {
            // Close the current StaffGUI window
            dispose();

            // Open the LoginPage window
            LoginPage LoginPage = new LoginPage();
            LoginPage.setVisible(true);
        }
    }

    private void addFoodTypePanels() {
        String[] foodTypes = {"Appetizers", "Main Courses", "Seafood", "Meat Dishes", "Vegetarian Options", "Salads", "Soups", "Desserts", "Beverages"};
        for (String foodType : foodTypes) {
            JPanel panel = createFoodTypePanel(foodType);
            foodPanel.add(panel);
        }
    }

    private JPanel createFoodTypePanel(String foodType) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        TitledBorder titledBorder = BorderFactory.createTitledBorder(foodType);
        titledBorder.setTitleFont(new Font("Arial", Font.BOLD, 14));
        panel.setBorder(titledBorder);
        panel.setBackground(new Color(207, 207, 207));

        // Create table for displaying food items
        String[] columnNames = {"Item Name", "Quantity"};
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

        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;

    }

    private Object[][] getFoodItems(String foodType) {
        List<Object[]> items = new ArrayList<>();
        String query = "SELECT ItemName, Quantity FROM items WHERE ItemType = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, foodType);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String itemName = rs.getString("ItemName");
                int quantity = rs.getInt("Quantity");
                items.add(new Object[]{itemName, quantity});
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error retrieving food items: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        return items.toArray(new Object[0][]);
    }

    
}

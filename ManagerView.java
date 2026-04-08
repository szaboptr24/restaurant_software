package restaurant;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class ManagerView extends JFrame {
    private Restaurant restaurant;
    private Map<String, List<MenuItem>> categorizedMenu;
    private LoginWindow loginWindow;

    public ManagerView(Restaurant restaurant, List<User> users, Map<String, List<MenuItem>> categorizedMenu, LoginWindow loginWindow) {
        this.restaurant = restaurant;
        this.categorizedMenu = categorizedMenu;
        this.loginWindow = loginWindow;

        initializeUI();
    }

    private void initializeUI() {
        setTitle("Manager Dashboard");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        JLabel headerLabel = new JLabel("Manager Dashboard");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        headerLabel.setForeground(new Color(52, 73, 94));
        add(headerLabel, BorderLayout.NORTH);
        JPanel buttonPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JButton startDayButton = createButton("Start Day", new Color(72, 201, 176));
        JButton endDayButton = createButton("End Day", new Color(241, 196, 15));
        JButton viewStatsButton = createButton("View Statistics", new Color(93, 173, 226));
        JButton addEmployeeButton = createButton("Add Employee", new Color(155, 89, 182));
        JButton logoutButton = createButton("Logout", new Color(231, 76, 60));

        buttonPanel.add(startDayButton);
        buttonPanel.add(endDayButton);
        buttonPanel.add(viewStatsButton);
        buttonPanel.add(addEmployeeButton);
        buttonPanel.add(logoutButton);
        add(buttonPanel, BorderLayout.CENTER);

        startDayButton.addActionListener(e -> startDay());
        endDayButton.addActionListener(e -> endDay());
        viewStatsButton.addActionListener(e -> viewStatistics());
        addEmployeeButton.addActionListener(e -> addEmployee());
        logoutButton.addActionListener(e -> logout());
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void startDay() {
        AppState.startDay();
        JOptionPane.showMessageDialog(this, "Day started successfully!");
    }

    private void endDay() {
        AppState.endDay();
        JOptionPane.showMessageDialog(this, "Day ended successfully!");
    }

    private void viewStatistics() {
        StringBuilder stats = new StringBuilder("Statistics:\n");
        stats.append("Total Revenue: $").append(String.format("%.2f", restaurant.getTotalRevenue())).append("\n");
        stats.append("Waiter Statistics:\n");

        for (String waiter : restaurant.getTipsPerWaiter().keySet()) {
            double tips = restaurant.getTipsPerWaiter().get(waiter);
            int tablesManaged = restaurant.getTablesManagedPerWaiter().getOrDefault(waiter, 0);
            stats.append(String.format("Waiter: %s, Tips: $%.2f, Tables Managed: %d\n", waiter, tips, tablesManaged));
        }

        JOptionPane.showMessageDialog(this, stats.toString(), "Day Statistics", JOptionPane.INFORMATION_MESSAGE);
    }

    private void addEmployee() {
        JDialog dialog = new JDialog(this, "Add Employee", true);
        dialog.setSize(350, 250);
        dialog.setLayout(new GridLayout(4, 2, 10, 10));
        dialog.setLocationRelativeTo(this);

        JTextField nameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JComboBox<String> roleComboBox = new JComboBox<>(new String[]{"Waiter", "Manager"});

        JButton confirmButton = createButton("Confirm", new Color(46, 204, 113));
        JButton cancelButton = createButton("Cancel", new Color(231, 76, 60));

        dialog.add(new JLabel("Name:"));
        dialog.add(nameField);
        dialog.add(new JLabel("Password:"));
        dialog.add(passwordField);
        dialog.add(new JLabel("Role:"));
        dialog.add(roleComboBox);
        dialog.add(confirmButton);
        dialog.add(cancelButton);

        confirmButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            String role = (String) roleComboBox.getSelectedItem();

            if (name.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                UserManager.addUser(new User(name, password, role));
                JOptionPane.showMessageDialog(dialog, "Employee added successfully!");
                dialog.dispose();
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());
        dialog.setVisible(true);
    }

    private void logout() {
        this.dispose();
        loginWindow.resetFields();
        loginWindow.setVisible(true);
    }
}

package restaurant;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;

public class RestaurantView extends JFrame {
    private JLabel totalLabel;
    private JLabel tipsLabel;
    private JLabel tablesManagedLabel;
    private JLabel employeeNameLabel;
    private JLabel dayLabel;
    private JButton addOrderButton;
    private JButton makePaymentButton;
    private JButton clearTableButton;
    private JButton logoutButton;
    private TablePanel tablePanel;
    private int selectedTableNumber = -1;

    private Restaurant restaurant;
    private String currentWaiter;

    public RestaurantView(Map<String, List<MenuItem>> categorizedMenu, Restaurant restaurant, String currentWaiter) {
        this.restaurant = restaurant;
        this.currentWaiter = currentWaiter;

        initializeUI(categorizedMenu);
        updateView();
    }

    private void initializeUI(Map<String, List<MenuItem>> categorizedMenu) {
        setTitle("Restaurant Management System - Waiter View");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(240, 240, 240));

        JPanel controlPanel = new JPanel(new GridLayout(2, 1));
        controlPanel.setBackground(new Color(240, 240, 240));

        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        infoPanel.setBackground(new Color(240, 240, 240));

        employeeNameLabel = new JLabel("Employee: " + currentWaiter);
        employeeNameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        dayLabel = new JLabel("Day: " + AppState.getCurrentDay());
        dayLabel.setFont(new Font("Arial", Font.BOLD, 14));
        infoPanel.add(employeeNameLabel);
        infoPanel.add(dayLabel);

        JPanel statsPanel = new JPanel();
        statsPanel.setBackground(new Color(255, 255, 255));
        statsPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        statsPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));

        totalLabel = new JLabel("Total: $0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 14));
        tipsLabel = new JLabel("Tips: $0.00");
        tipsLabel.setFont(new Font("Arial", Font.BOLD, 14));
        tablesManagedLabel = new JLabel("Tables Managed: 0");
        tablesManagedLabel.setFont(new Font("Arial", Font.BOLD, 14));

        addOrderButton = createStyledButton("Add Order");
        makePaymentButton = createStyledButton("Make Payment");
        clearTableButton = createStyledButton("Clear Table");
        logoutButton = createStyledButton("Logout");

        statsPanel.add(totalLabel);
        statsPanel.add(tipsLabel);
        statsPanel.add(tablesManagedLabel);
        statsPanel.add(addOrderButton);
        statsPanel.add(makePaymentButton);
        statsPanel.add(clearTableButton);
        statsPanel.add(logoutButton);

        controlPanel.add(infoPanel);
        controlPanel.add(statsPanel);

        tablePanel = new TablePanel();

        add(controlPanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);

        addOrderButton.addActionListener(e -> handleAddOrder(categorizedMenu));
        makePaymentButton.addActionListener(e -> handleMakePayment());
        clearTableButton.addActionListener(e -> handleClearTable());
        logoutButton.addActionListener(e -> handleLogout());
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(new Color(0, 123, 255));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 123, 255)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10))
        );
        return button;
    }

    private void updateView() {
        tablePanel.setTables(restaurant.getTables());
        tablePanel.repaint();

        double tips = restaurant.getTipsPerWaiter().getOrDefault(currentWaiter, 0.0);
        int tablesManaged = restaurant.getTablesManagedPerWaiter().getOrDefault(currentWaiter, 0);
        tipsLabel.setText(String.format("Tips: $%.2f", tips));
        tablesManagedLabel.setText(String.format("Tables Managed: %d", tablesManaged));
        totalLabel.setText(String.format("Total: $%.2f", restaurant.getTotalRevenue()));

        dayLabel.setText("Day: " + AppState.getCurrentDay());
        employeeNameLabel.setText("Employee: " + currentWaiter);
    }

    private void handleAddOrder(Map<String, List<MenuItem>> categorizedMenu) {
        if (selectedTableNumber == -1) {
            showError("Please select a table first.");
            return;
        }

        MenuDialog menuDialog = new MenuDialog(this, categorizedMenu, (item, quantity) -> {
            try {
                double totalAmount = item.getPrice() * quantity;
                restaurant.addOrderToTable(selectedTableNumber, totalAmount, currentWaiter);
                updateView();
            } catch (DayNotStartedException ex) {
                showError(ex.getMessage());
            }
        });

        menuDialog.setVisible(true);
    }

    private void handleMakePayment() {
        if (selectedTableNumber == -1) {
            showError("Please select a table first.");
            return;
        }

        PaymentDialog paymentDialog = new PaymentDialog(this, method -> {
            restaurant.setPaymentMethod(selectedTableNumber, method);
            updateView();
        }, tips -> {
            restaurant.makePayment(selectedTableNumber, tips);
            updateView();
        });
        paymentDialog.setVisible(true);
    }

    private void handleClearTable() {
        if (selectedTableNumber == -1) {
            showError("Please select a table first.");
            return;
        }

        restaurant.clearTable(selectedTableNumber);
        updateView();
    }

    private void handleLogout() {
        this.dispose();
        LoginWindow loginWindow = new LoginWindow(restaurant, MenuBuilder.buildMenu());
        loginWindow.setVisible(true);
    }

    public void addOrderListener(ActionListener listener) {
        addOrderButton.addActionListener(listener);
    }

    public void addPaymentListener(ActionListener listener) {
        makePaymentButton.addActionListener(listener);
    }

    public void addClearListener(ActionListener listener) {
        clearTableButton.addActionListener(listener);
    }

    public void addLogoutListener(ActionListener listener) {
        logoutButton.addActionListener(listener);
    }

    public int getSelectedTableNumber() {
        return selectedTableNumber;
    }

    public void setAddOrderButtonEnabled(boolean isEnabled) {
        addOrderButton.setEnabled(isEnabled);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public void updateTablePanel(List<Table> tables) {
        tablePanel.setTables(tables);
        tablePanel.repaint();
    }

    public void updateTotal(double total) {
        totalLabel.setText(String.format("Total: $%.2f", total));
    }

    public void updateWaiterStats(double tips, int tablesManaged) {
        tipsLabel.setText(String.format("Tips: $%.2f", tips));
        tablesManagedLabel.setText(String.format("Tables Managed: %d", tablesManaged));
    }

    private class TablePanel extends JPanel {
        private List<Table> tables;

        public void setTables(List<Table> tables) {
            this.tables = tables;
            addMouseListener(new TableClickListener());
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (tables == null) return;

            int x = 20;
            int y = 20;
            int width = 120;
            int height = 80;
            int gap = 20;

            for (Table table : tables) {
                table.setPosition(x, y, width, height);

                switch (table.getStatus()) {
                    case "green":
                        g.setColor(new Color(144, 238, 144));
                        break;
                    case "yellow":
                        g.setColor(new Color(255, 223, 0));
                        break;
                    case "red":
                        g.setColor(new Color(255, 99, 71));
                        break;
                    default:
                        g.setColor(new Color(200, 200, 200));
                        break;
                }

                g.fillRoundRect(x, y, width, height, 15, 15);

                if (table.getTableNumber() == selectedTableNumber) {
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setStroke(new BasicStroke(4));
                    g2.setColor(Color.BLACK);
                    g2.drawRoundRect(x, y, width, height, 15, 15);
                    g2.setStroke(new BasicStroke(1));
                } else {
                    g.setColor(Color.BLACK);
                    g.drawRoundRect(x, y, width, height, 15, 15);
                }

                g.setColor(Color.BLACK);
                g.drawString("Table " + table.getTableNumber(), x + 10, y + 20);
                g.drawString("Bill: $" + table.getBillAmount(), x + 10, y + 40);
                g.drawString("Waiter: " + table.getWaiterName(), x + 10, y + 60);

                x += width + gap;
                if (x + width > getWidth()) {
                    x = 20;
                    y += height + gap;
                }
            }
        }

        private class TableClickListener extends java.awt.event.MouseAdapter {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (tables == null) return;

                for (Table table : tables) {
                    if (table.containsPoint(e.getX(), e.getY())) {
                        selectedTableNumber = table.getTableNumber();
                        updateView();
                        repaint();
                        return;
                    }
                }
            }
        }
    }
}

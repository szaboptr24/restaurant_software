package restaurant;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class MainWindow extends JFrame {
    private JButton startDayButton;
    private JButton endDayButton;
    private JButton loginButton;

    private Restaurant restaurant;
    private List<User> users;
    private Map<String, List<MenuItem>> categorizedMenu;

    public MainWindow(Restaurant restaurant, List<User> users, Map<String, List<MenuItem>> categorizedMenu) {
        this.restaurant = restaurant;
        this.users = users;
        this.categorizedMenu = categorizedMenu;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Restaurant Management");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 1, 10, 10));

        startDayButton = new JButton("Start Day");
        endDayButton = new JButton("End Day");
        loginButton = new JButton("Employee Login");

        add(startDayButton);
        add(endDayButton);
        add(loginButton);

        startDayButton.addActionListener(e -> startDay());
        endDayButton.addActionListener(e -> endDay());
        loginButton.addActionListener(e -> showLogin());
    }

    private void startDay() {
        restaurant.startDay();
        JOptionPane.showMessageDialog(this, "Day started!");
    }

    private void endDay() {
        restaurant.endDay();
        JOptionPane.showMessageDialog(this, "Day ended!");
    }

    private void showLogin() {
        LoginWindow loginWindow = new LoginWindow(restaurant, categorizedMenu);
        loginWindow.setVisible(true);
    }
}

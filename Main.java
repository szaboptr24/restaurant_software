package restaurant;

import javax.swing.*;
import java.util.Map;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Restaurant restaurant = new Restaurant(10);
            Map<String, List<MenuItem>> categorizedMenu = MenuBuilder.buildMenu();
            LoginWindow loginWindow = new LoginWindow(restaurant, categorizedMenu);
            loginWindow.setVisible(true);
        });
    }
}

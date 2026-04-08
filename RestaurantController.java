package restaurant;

import javax.swing.*;
import java.util.List;
import java.util.Map;

public class RestaurantController {
    private Restaurant restaurant;
    private RestaurantView view;
    private String currentWaiter;
    private Map<String, List<MenuItem>> categorizedMenu;

    public RestaurantController(Restaurant restaurant, RestaurantView view, String currentWaiter, Map<String, List<MenuItem>> categorizedMenu) {
        this.restaurant = restaurant;
        this.view = view;
        this.currentWaiter = currentWaiter;
        this.categorizedMenu = categorizedMenu;

        addListeners();
        updateView();
    }

    private void addListeners() {
        view.addOrderListener(e -> {
            int tableNumber = view.getSelectedTableNumber();
            if (tableNumber == -1) {
                view.showError("Please select a table first.");
                return;
            }

            MenuDialog menuDialog = new MenuDialog(view, categorizedMenu, (item, quantity) -> {
                try {
                    double totalAmount = item.getPrice() * quantity;
                    restaurant.addOrderToTable(tableNumber, totalAmount, currentWaiter);
                    updateView();

                } catch (DayNotStartedException ex) {
                    view.showError(ex.getMessage());
                }
            });
            menuDialog.setVisible(true);
        });


        view.addPaymentListener(e -> {
            if (!AppState.isDayStarted()) {
                view.showError("The day has not been started by the manager. You cannot process payments.");
                return;
            }

            int tableNumber = view.getSelectedTableNumber();
            if (tableNumber == -1) {
                view.showError("Please select a table first.");
                return;
            }

            PaymentDialog paymentDialog = new PaymentDialog(view, method -> {
                restaurant.setPaymentMethod(tableNumber, method);
                updateView();
            }, tips -> {
                restaurant.makePayment(tableNumber, tips);
                updateView();
            });
            paymentDialog.setVisible(true);
        });

        view.addClearListener(e -> {
            if (!AppState.isDayStarted()) {
                view.showError("The day has not been started by the manager. You cannot clear tables.");
                return;
            }

            int tableNumber = view.getSelectedTableNumber();
            if (tableNumber == -1) {
                view.showError("Please select a table first.");
                return;
            }

            restaurant.clearTable(tableNumber);
            updateView();
        });

        view.addLogoutListener(e -> {
            view.dispose();
            LoginWindow loginWindow = new LoginWindow(restaurant, categorizedMenu);
            loginWindow.setVisible(true);
        });
    }

    private void updateView() {
        view.updateTablePanel(restaurant.getTables());
        view.updateTotal(restaurant.getTotalRevenue());

        double tips = restaurant.getTipsPerWaiter().getOrDefault(currentWaiter, 0.0);
        int tablesManaged = restaurant.getTablesManagedPerWaiter().getOrDefault(currentWaiter, 0);
        view.updateWaiterStats(tips, tablesManaged);
    }
}

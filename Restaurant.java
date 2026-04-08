package restaurant;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Restaurant {
    private List<Table> tables;
    private boolean dayStarted = false;
    private double totalRevenue = 0.0;
    private Map<String, Double> tipsPerWaiter = new HashMap<>();
    private Map<String, Integer> tablesManagedPerWaiter = new HashMap<>();

    public Restaurant(int numberOfTables) {
        tables = new ArrayList<>();
        for (int i = 1; i <= numberOfTables; i++) {
            tables.add(new Table(i));
        }
    }

    public void updateTablesManaged(int tableNumber, String waiterName) {
        Table table = getTableByNumber(tableNumber);
        if (table != null && !table.isManagedBy(waiterName)) {
            table.setWaiterName(waiterName);
            tablesManagedPerWaiter.put(waiterName, tablesManagedPerWaiter.getOrDefault(waiterName, 0) + 1);
        }
    }


    public boolean isDayStarted() {
        return dayStarted;
    }

    public void startDay() {
        dayStarted = true;
        totalRevenue = 0.0;
        tipsPerWaiter.clear();
        tablesManagedPerWaiter.clear();
    }

    public void endDay() {
        dayStarted = false;
    }

    public List<Table> getTables() {
        return tables;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void addOrderToTable(int tableNumber, double amount, String waiterName) throws DayNotStartedException {
        if (!AppState.isDayStarted()) {
            throw new DayNotStartedException("The day has not been started by the manager. You cannot add orders.");
        }

        Table table = getTableByNumber(tableNumber);
        if (table != null) {
            if (!table.isOccupied()) {
                updateTablesManaged(tableNumber, waiterName);
            }
            table.addOrder(amount, waiterName);
        }
    }


    public void makePayment(int tableNumber, double tips) {
        Table table = getTableByNumber(tableNumber);
        if (table != null) {
            totalRevenue += table.getBillAmount();
            table.makePayment(tips);

            String waiterName = table.getWaiterName();
            if (waiterName != null) {
                tipsPerWaiter.put(waiterName, tipsPerWaiter.getOrDefault(waiterName, 0.0) + tips);
            }
        }
    }

    public void setPaymentMethod(int tableNumber, String method) {
        Table table = getTableByNumber(tableNumber);
        if (table != null) {
            table.setPaymentMethod(method);
        }
    }

    public void clearTable(int tableNumber) {
        Table table = getTableByNumber(tableNumber);
        if (table != null) {
            table.clearTable();
        }
    }

    public Map<String, Double> getTipsPerWaiter() {
        return tipsPerWaiter;
    }

    public Map<String, Integer> getTablesManagedPerWaiter() {
        return tablesManagedPerWaiter;
    }

    private Table getTableByNumber(int tableNumber) {
        return tables.stream()
                .filter(t -> t.getTableNumber() == tableNumber)
                .findFirst()
                .orElse(null);
    }
}

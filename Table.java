package restaurant;

public class Table {
    private int tableNumber;
    private boolean isOccupied;
    private double billAmount;
    private String status;
    private String waiterName;
    private String paymentMethod;
    private double tips;

    private int x, y, width, height;

    public Table(int tableNumber) {
        this.tableNumber = tableNumber;
        this.isOccupied = false;
        this.billAmount = 0.0;
        this.status = "green";
        this.waiterName = null;
        this.paymentMethod = null;
        this.tips = 0.0;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public double getBillAmount() {
        return billAmount;
    }

    public String getStatus() {
        return status;
    }

    public String getWaiterName() {
        return waiterName != null ? waiterName : "Unassigned";
    }

    public void addOrder(double amount, String waiterName) {
        this.billAmount += amount;
        this.isOccupied = true;
        this.status = "red";

        if (this.waiterName == null) {
            setWaiterName(waiterName);
        }
    }


    public void setWaiterName(String waiterName) {
        if (this.waiterName == null) {
            this.waiterName = waiterName;
        }
    }

    public void makePayment(double tips) {
        this.isOccupied = false;
        this.status = "yellow";
        this.tips = tips;
    }

    public double getTips() {
        return tips;
    }

    public void setPaymentMethod(String method) {
        this.paymentMethod = method;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void clearTable() {
        this.billAmount = 0.0;
        this.tips = 0.0;
        this.paymentMethod = null;
        this.waiterName = null;
        this.status = "green";
    }

    public void setPosition(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public boolean containsPoint(int px, int py) {
        return px >= x && px <= x + width && py >= y && py <= y + height;
    }

    public boolean isManagedBy(String waiterName) {
        return this.waiterName != null && this.waiterName.equals(waiterName);
    }


}

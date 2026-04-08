package restaurant;

public class Employee {
    private int id;
    private String name;
    private String role;
    private int rating;

    public Employee(int id, String name, String role) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.rating = 5;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public int getRating() {
        return rating;
    }

    public void updateRating(int feedback) {
        this.rating = feedback;
    }

    @Override
    public String toString() {
        return String.format("Employee name: %s, id: %d, role: %s, rating: %d", name, id, role, rating);
    }
}

package restaurant;

import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private static List<User> users = new ArrayList<>();

    static {
        users.add(new User("manager", "password", "Manager"));
    }

    public static List<User> getUsers() {
        return users;
    }

    public static void addUser(User user) {
        users.add(user);
    }

    public static User validateCredentials(String username, String password) {
        for (User user : users) {
            if (user.validateCredentials(username, password)) {
                return user;
            }
        }
        return null;
    }
}

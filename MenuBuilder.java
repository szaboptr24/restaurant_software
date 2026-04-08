package restaurant;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MenuBuilder {
    public static Map<String, List<MenuItem>> buildMenu() {
        Map<String, List<MenuItem>> categorizedMenu = new HashMap<>();
        categorizedMenu.put("Main Dishes", new ArrayList<>());
        categorizedMenu.put("Drinks", new ArrayList<>());
        categorizedMenu.put("Desserts", new ArrayList<>());

        categorizedMenu.get("Main Dishes").add(new MenuItem("Pizza", 10.0));
        categorizedMenu.get("Main Dishes").add(new MenuItem("Burger", 8.5));
        categorizedMenu.get("Main Dishes").add(new MenuItem("Pasta", 8));
        categorizedMenu.get("Main Dishes").add(new MenuItem("Steak", 12));
        categorizedMenu.get("Drinks").add(new MenuItem("Coke", 2.0));
        categorizedMenu.get("Drinks").add(new MenuItem("Water", 1.0));
        categorizedMenu.get("Desserts").add(new MenuItem("Cake", 5.0));
        categorizedMenu.get("Desserts").add(new MenuItem("Ice Cream", 4.0));

        return categorizedMenu;
    }
}

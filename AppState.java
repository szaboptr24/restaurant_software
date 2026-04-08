package restaurant;

public class AppState {
    private static boolean isDayStarted = false;
    private static int currentDay = 0;

    public static boolean isDayStarted() {
        return isDayStarted;
    }

    public static int getCurrentDay() {
        return currentDay;
    }

    public static void startDay() {
        if (!isDayStarted) {
            isDayStarted = true;
            currentDay++;
        }
    }

    public static void endDay() {
        isDayStarted = false;
    }
}

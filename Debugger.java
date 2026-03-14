import java.util.*;

public class Debugger {
    private static boolean enabled = true;
    private static final Map<String, Long> timers = new HashMap<>();

    public static void setEnabled(boolean mode) {
        enabled = mode;
    }

    private static String getThreadName() {
        return "[" + Thread.currentThread().getName() + "] ";
    }

    public static void log(String tag, String message) {
        if (!enabled) return;
        System.out.println(getThreadName() + "DEBUG [" + tag + "]: " + message);
    }

    public static void action(String action) {
        if (!enabled) return;
        System.out.println(getThreadName() + "АКТИВНОСТЬ: " + action);
    }

    public static void startTimer(String key) {
        if (enabled) timers.put(key, System.nanoTime());
    }

    public static void stopTimer(String key) {
        if (enabled && timers.containsKey(key)) {
            double ms = (System.nanoTime() - timers.get(key)) / 1_000_000.0;
            System.out.println(getThreadName() + "Время операции [" + key + "]: " + ms + " мс");
        }
    }
}
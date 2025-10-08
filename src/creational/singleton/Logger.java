package creational.singleton;

/**
 * Singleton Pattern - Lazy Initialization (Thread-Safe)
 */
public class Logger {
    private static Logger instance;
    private StringBuilder logs;

    private Logger() {
        logs = new StringBuilder();
        System.out.println("Logger oluşturuldu!");
    }

    // Thread-safe lazy initialization
    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        logs.append("[LOG] ").append(message).append("\n");
        System.out.println("[LOG] " + message);
    }

    public String getAllLogs() {
        return logs.toString();
    }
}


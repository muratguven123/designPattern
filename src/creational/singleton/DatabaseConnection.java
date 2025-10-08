package creational.singleton;

/**
 * Singleton Pattern - Eager Initialization
 * Bir sınıfın sadece bir instance'ının olmasını garanti eder
 */
public class DatabaseConnection {
    private static final DatabaseConnection instance = new DatabaseConnection();
    private String connectionString;

    // Private constructor - dışarıdan instance oluşturulmasını engeller
    private DatabaseConnection() {
        connectionString = "jdbc:mysql://localhost:3306/mydb";
        System.out.println("Database bağlantısı oluşturuldu!");
    }

    public static DatabaseConnection getInstance() {
        return instance;
    }

    public void connect() {
        System.out.println("Veritabanına bağlanıldı: " + connectionString);
    }

    public String getConnectionString() {
        return connectionString;
    }
}

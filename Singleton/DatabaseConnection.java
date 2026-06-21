package Singleton;

// Singleton class for Database Connection
public class DatabaseConnection {
    // Step 1: Create a private static instance
    private static DatabaseConnection instance;

    // Step 2: Private constructor prevents instantiation
    private DatabaseConnection() {
        System.out.println("Establishing database connection...");
    }

    // Step 3: Public method to provide global access
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    // Example method
    public void query(String sql) {
        System.out.println("Executing query: " + sql);
    }

    public static void main(String[] args) {
        // Get the single instance
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();

        // Both references point to the same object
        System.out.println(db1 == db2); // true

        // Use the singleton
        db1.query("SELECT * FROM users");
    }
}

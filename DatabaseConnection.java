public class DatabaseConnection {
    
    private static DatabaseConnection instance;
    private boolean isConnected;

    private DatabaseConnection() {
        this.isConnected = false;
    }

    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public void connect() {
        if (!isConnected) {
            this.isConnected = true;
            System.out.println("Database connection established successfully.");
        } else {
            System.out.println("Already connected to the database.");
        }
    }

    public void disconnect() {
        if (isConnected) {
            this.isConnected = false;
            System.out.println("Database connection closed.");
        } else {
            System.out.println("No active connection to close.");
        }
    }
}

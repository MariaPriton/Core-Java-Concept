package Singleton;

// Singleton class for Application Configuration
public class AppConfig {
    private static AppConfig instance;
    private String apiKey;
    private String environment;

    // Private constructor
    private AppConfig() {
        // Simulating loading from a config file or environment variables
        this.apiKey = "XYZ-123-SECRET";
        this.environment = "PRODUCTION";
        System.out.println("Configuration loaded.");
    }

    // Global access point
    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    // Getters
    public String getApiKey() { return apiKey; }
    public String getEnvironment() { return environment; }


    public static void main(String[] args) {
        // Access configuration globally
        AppConfig config1 = AppConfig.getInstance();
        AppConfig config2 = AppConfig.getInstance();

        // Both references point to the same object
        System.out.println(config1 == config2); // true

        // Use configuration values
        System.out.println("API Key: " + config1.getApiKey());
        System.out.println("Environment: " + config1.getEnvironment());
    }
}

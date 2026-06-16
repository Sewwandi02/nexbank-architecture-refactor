package database;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DatabaseManager {

    private static final Logger LOGGER = Logger.getLogger(DatabaseManager.class.getName());
    private static DatabaseManager instance;
    private static final Object lock = new Object();
    
    private String dbUrl;
    private String dbUser;
    private String dbPassword;

    private DatabaseManager() {
        loadConfig();
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "SQL Server JDBC Driver not found", e);
        }
    }

    public static DatabaseManager getInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null) {
                    instance = new DatabaseManager();
                }
            }
        }
        return instance;
    }

    private void loadConfig() {
        Properties props = new Properties();
        try (InputStream in = getClass().getResourceAsStream("/resources/db.properties")) {
            if (in == null) {
                try (InputStream inRoot = getClass().getClassLoader().getResourceAsStream("resources/db.properties")) {
                    if (inRoot == null) {
                        throw new IOException("db.properties not found in classpath");
                    }
                    props.load(inRoot);
                }
            } else {
                props.load(in);
            }
            dbUrl = props.getProperty("db.url");
            dbUser = props.getProperty("db.username");
            dbPassword = props.getProperty("db.password");
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Failed to load database configuration", e);
            // Default fallback configuration
            dbUrl = "jdbc:sqlserver://localhost;databaseName=bank_db;encrypt=true;trustServerCertificate=true";
            dbUser = "user";
            dbPassword = "Admin123";
        }
    }

    public Connection getConnection() throws SQLException {
        if (dbUser != null && !dbUser.isEmpty()) {
            return DriverManager.getConnection(dbUrl, dbUser, dbPassword);
        }
        return DriverManager.getConnection(dbUrl);
    }
}
package Persistence;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private static final String CONFIG_FILE = "db.properties";
    private static final String PROPERTY_DRIVER = "DBDRIVER";
    private static final String PROPERTY_URL = "DBURL";
    private static final String PROPERTY_USER = "db_usn";
    private static final String PROPERTY_PSW = "db_psw";

    private static String username;
    private static String password;
    private static String dbDriver;
    private static String dbURL;

    private static void init() throws SQLException {
        Properties p = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE)) {
            p.load(fis);
            username = p.getProperty(PROPERTY_USER);
            password = p.getProperty(PROPERTY_PSW);
            dbDriver = p.getProperty(PROPERTY_DRIVER);
            dbURL = p.getProperty(PROPERTY_URL);
        } catch (IOException e) {
            throw new SQLException("Errore nella lettura del file di configurazione: " + CONFIG_FILE, e);
        }
    }

    public static Connection startConnection(Connection conn, String schema) throws SQLException {
        init();

        if (isOpen(conn)) {
            closeConnection(conn);
        }

        try {
            String formattedUrl = String.format(dbURL, schema).trim();
            Class.forName(dbDriver);
            conn = DriverManager.getConnection(formattedUrl, username, password);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver JDBC non trovato: " + dbDriver, e);
        }
        return conn;
    }

    public static boolean isOpen(Connection conn) {
        try {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }

    public static Connection closeConnection(Connection conn) {
        if (!isOpen(conn)) {
            return null;
        }
        try {
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
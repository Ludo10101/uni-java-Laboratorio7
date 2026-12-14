package Persistence;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DBInitializer {

    private static final String SCHEMA_NAME = "banca_db";

    public static void setupDatabase() throws SQLException {
        // --- STEP 1: Creazione dello schema ---
        Connection connRoot = null;
        Statement stmtRoot = null;
        try {
            connRoot = DBConnection.startConnection(connRoot, "");
            stmtRoot = connRoot.createStatement();
            stmtRoot.execute("CREATE DATABASE IF NOT EXISTS " + SCHEMA_NAME);
        } finally {
            if (stmtRoot != null) {
                try { stmtRoot.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            DBConnection.closeConnection(connRoot);
        }

        // --- STEP 2: Creazione delle 3 tabelle in ordine di dipendenza (persone -> conti -> accountable) ---
        String sqlPersone =
            "CREATE TABLE IF NOT EXISTS persone (" +
            "    cf VARCHAR(32) PRIMARY KEY," +
            "    nome VARCHAR(100) NOT NULL," +
            "    cognome VARCHAR(100) NOT NULL," +
            "    username VARCHAR(100) NOT NULL," +
            "    password VARCHAR(255) NOT NULL" +
            ") ENGINE=InnoDB;";

        String sqlConti =
            "CREATE TABLE IF NOT EXISTS conti (" +
            "    iban VARCHAR(64) PRIMARY KEY," +
            "    tipo_conto VARCHAR(50) NOT NULL," +
            "    saldo DOUBLE NOT NULL DEFAULT 0.0," +
            "    cf_intestatario VARCHAR(32) NOT NULL," +
            "    FOREIGN KEY (cf_intestatario) REFERENCES persone(cf) ON DELETE CASCADE" +
            ") ENGINE=InnoDB;";

        String sqlAccountable =
            "CREATE TABLE IF NOT EXISTS accountable (" +
            "    id INT AUTO_INCREMENT PRIMARY KEY," +
            "    nome VARCHAR(100) NOT NULL," +
            "    saldo DOUBLE NOT NULL," +
            "    iban_conto VARCHAR(64) NOT NULL," +
            "    FOREIGN KEY (iban_conto) REFERENCES conti(iban) ON DELETE CASCADE" +
            ") ENGINE=InnoDB;";

        Connection connSchema = null;
        Statement stmtSchema = null;
        try {
            connSchema = DBConnection.startConnection(connSchema, SCHEMA_NAME);
            stmtSchema = connSchema.createStatement();
            stmtSchema.execute(sqlPersone);
            stmtSchema.execute(sqlConti);
            stmtSchema.execute(sqlAccountable);
        } finally {
            if (stmtSchema != null) {
                try { stmtSchema.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            DBConnection.closeConnection(connSchema);
        }
    }

    public static void main(String[] args) {
        try {
            setupDatabase();
            System.out.println("Database e tabelle 'persone', 'conti', 'accountable' inizializzati.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
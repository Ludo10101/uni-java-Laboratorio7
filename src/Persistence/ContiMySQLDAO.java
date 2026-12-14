package Persistence;

import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Properties;

import Model.Accountable;
import Model.Conto;
import Model.Persona;

public class ContiMySQLDAO implements IContiDAO {

    private static final String SCHEMA = "banca_db";
    private static final String CONTI_CONFIG_FILE = "conti.properties";

    @Override
    public ArrayList<Conto> recuperaContiDaPersistenza() {
        ArrayList<Conto> listaConti = new ArrayList<>();

        Connection conn = null;
        Statement stmConti = null;
        ResultSet rsConti = null;
        PreparedStatement psAcc = null;
        FileInputStream fis = null;

        try {
            // 1. Carico conti.properties senza zucchero sintattico
            Properties props = new Properties();
            fis = new FileInputStream(CONTI_CONFIG_FILE);
            props.load(fis);

            // 2. Apro la connessione al DB
            conn = DBConnection.startConnection(conn, SCHEMA);

            // Preparo la query per leggere gli Accountable di ciascun conto
            String sqlAcc = "SELECT nome, saldo FROM accountable WHERE iban_conto = ?";
            psAcc = conn.prepareStatement(sqlAcc);

            // Query principale: Conti + Persone
            stmConti = conn.createStatement();
            String sqlConti =
                "SELECT c.iban, c.tipo_conto, c.saldo, p.cf, p.nome, p.cognome, p.username, p.password " +
                "FROM persone p " +
                "JOIN conti c ON p.cf = c.cf_intestatario";
            rsConti = stmConti.executeQuery(sqlConti);

            while (rsConti.next()) {
                String iban = rsConti.getString("iban");
                String tipoConto = rsConti.getString("tipo_conto");
                double saldo = rsConti.getDouble("saldo");

                // 1. Ricostruisco la Persona
                Persona p = new Persona(
                    rsConti.getString("cf"),
                    rsConti.getString("nome"),
                    rsConti.getString("cognome"),
                    rsConti.getString("username"),
                    rsConti.getString("password")
                );

                // 2. Recupero l'ArrayList<Accountable> associato a questo IBAN
                ArrayList<Accountable> arrayAccount = new ArrayList<>();
                psAcc.setString(1, iban);
                ResultSet rsAcc = null;
                try {
                    rsAcc = psAcc.executeQuery();
                    while (rsAcc.next()) {
                        String nomeAcc = rsAcc.getString("nome");
                        double saldoAcc = rsAcc.getDouble("saldo");
                        arrayAccount.add(new Accountable(nomeAcc, saldoAcc));
                    }
                } finally {
                    if (rsAcc != null) {
                        try {
                            rsAcc.close();
                        } catch (SQLException e) {
                            e.printStackTrace();
                        }
                    }
                }

                // 3. Risolvo il percorso della classe da conti.properties
                String percorsoClasse = props.getProperty(tipoConto);
                if (percorsoClasse == null) {
                    throw new IllegalArgumentException("Chiave non trovata in " + CONTI_CONFIG_FILE + ": " + tipoConto);
                }

                // 4. Invoco il costruttore completo: (String iban, Persona per, double saldo, ArrayList<Accountable> arrayAccount)
                Class<?> clazz = Class.forName(percorsoClasse);
                Constructor<?> ctor = clazz.getConstructor(String.class, Persona.class, double.class, ArrayList.class);
                Conto c = (Conto) ctor.newInstance(iban, p, saldo, arrayAccount);

                listaConti.add(c);
            }

        } catch (IOException | SQLException | ReflectiveOperationException e) {
            e.printStackTrace();
        } finally {
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (rsConti != null) {
                try {
                    rsConti.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (stmConti != null) {
                try {
                    stmConti.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (psAcc != null) {
                try {
                    psAcc.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            DBConnection.closeConnection(conn);
        }

        return listaConti;
    }

    @Override
    public void salvaContiInPersistenza(ArrayList<Conto> conti) {
        Connection conn = null;
        PreparedStatement psPersona = null;
        PreparedStatement psConto = null;
        PreparedStatement psDeleteAcc = null;
        PreparedStatement psInsertAcc = null;

        String sqlPersona =
            "INSERT INTO persone (cf, nome, cognome, username, password) " +
            "VALUES (?, ?, ?, ?, ?) " +
            "ON DUPLICATE KEY UPDATE nome = VALUES(nome), cognome = VALUES(cognome), " +
            "username = VALUES(username), password = VALUES(password)";

        String sqlConto =
            "INSERT INTO conti (iban, tipo_conto, saldo, cf_intestatario) " +
            "VALUES (?, ?, ?, ?) " +
            "ON DUPLICATE KEY UPDATE saldo = VALUES(saldo), cf_intestatario = VALUES(cf_intestatario)";

        String sqlDeleteAcc = "DELETE FROM accountable WHERE iban_conto = ?";
        String sqlInsertAcc = "INSERT INTO accountable (nome, saldo, iban_conto) VALUES (?, ?, ?)";

        try {
            conn = DBConnection.startConnection(conn, SCHEMA);
            conn.setAutoCommit(false);

            psPersona = conn.prepareStatement(sqlPersona);
            psConto = conn.prepareStatement(sqlConto);
            psDeleteAcc = conn.prepareStatement(sqlDeleteAcc);
            psInsertAcc = conn.prepareStatement(sqlInsertAcc);

            for (Conto c : conti) {
                Persona p = c.getPer();

                // 1. Salvo/Aggiorno la Persona
                psPersona.setString(1, p.getCf());
                psPersona.setString(2, p.getNome());
                psPersona.setString(3, p.getCognome());
                psPersona.setString(4, p.getUsername());
                psPersona.setString(5, p.getPassword());
                psPersona.executeUpdate();

                // 2. Salvo/Aggiorno il Conto
                psConto.setString(1, c.getIban());
                psConto.setString(2, c.getTipoConto());
                psConto.setDouble(3, c.getSaldo());
                psConto.setString(4, p.getCf());
                psConto.executeUpdate();

                // 3. Sincronizzo gli Accountable del conto
                psDeleteAcc.setString(1, c.getIban());
                psDeleteAcc.executeUpdate();

                for (Accountable acnt : c.getArrayAccount()) {
                    psInsertAcc.setString(1, acnt.getNome());
                    psInsertAcc.setDouble(2, acnt.getSaldo());
                    psInsertAcc.setString(3, c.getIban());
                    psInsertAcc.executeUpdate();
                }
            }

            conn.commit();

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
        } finally {
            if (psInsertAcc != null) {
                try {
                    psInsertAcc.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (psDeleteAcc != null) {
                try {
                    psDeleteAcc.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (psConto != null) {
                try {
                    psConto.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (psPersona != null) {
                try {
                    psPersona.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            DBConnection.closeConnection(conn);
        }
    }
    
    @Override
    public void salvaSingoloConto(Conto c) {
        if (c == null) {
            return;
        }
        ArrayList<Conto> listaSingola = new ArrayList<>();
        listaSingola.add(c);
        salvaContiInPersistenza(listaSingola);
    }
    @Override
    public void eliminaConto(String iban) {
        if (iban == null || iban.isEmpty()) {
            return;
        }

        Connection conn = null;
        PreparedStatement psDeleteConto = null;

        String sqlDeleteConto = "DELETE FROM conti WHERE iban = ?";

        try {
            conn = DBConnection.startConnection(conn, SCHEMA);
            conn.setAutoCommit(false);

            psDeleteConto = conn.prepareStatement(sqlDeleteConto);
            psDeleteConto.setString(1, iban);
            psDeleteConto.executeUpdate();

            conn.commit();

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    if (!conn.getAutoCommit()) {
                        conn.rollback();
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
        } finally {
            if (psDeleteConto != null) {
                try {
                    psDeleteConto.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            DBConnection.closeConnection(conn);
        }
    }
			

}
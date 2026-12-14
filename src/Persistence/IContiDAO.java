package Persistence;

import java.sql.SQLException;
import java.util.ArrayList;
import Model.Conto;;
// Importa la tua classe padre Conto dal package del Dominio, es:
// import Model.Conto;

public interface IContiDAO {

    ArrayList<Conto> recuperaContiDaPersistenza() throws SQLException;

    void salvaContiInPersistenza(ArrayList<Conto> conti) throws SQLException;

    // Opzionale ma molto utile in una banca per non riscrivere ogni volta tutta la lista:
    void salvaSingoloConto(Conto conto) throws SQLException;
    void eliminaConto(String iban);

}

import java.sql.SQLException;
import Controller.VController;
import Model.Banca;
import Persistence.ContiMySQLDAO;
import Persistence.DBInitializer;
import Persistence.IContiDAO;
import View.FinestraPrincipale;


public class Main2 {
    public static void main(String[] args) {
    	
    	try {
			DBInitializer.setupDatabase();
			IContiDAO contiDAO=new ContiMySQLDAO();
			// 1. Istanzia il Model
	        Banca model = new Banca("BancaPopolare","IT$",contiDAO); // Passa eventuali parametri se il tuo costruttore li richiede

	        // 2. Istanzia la View
	        FinestraPrincipale view = new FinestraPrincipale();

	        // 3. Istanzia il Controller collegando Model e View
	        new VController(model, view);

	        // 4. Mostra la finestra a schermo
	        view.setVisible(true);
	        
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
 
        
  
    }
}
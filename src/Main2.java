
import java.util.ArrayList;
import Controller.VController;
import Model.Banca;
import Model.Conto;
import View.FinestraPrincipale;


public class Main2 {
    public static void main(String[] args) {
        // Avvia l'interfaccia grafica sull'Event Dispatch Thread (EDT) di Swing
 
                // 1. Istanzia il Model
                Banca model = new Banca("BancaPopolare","IT$",new ArrayList<Conto>()); // Passa eventuali parametri se il tuo costruttore li richiede

                // 2. Istanzia la View
                FinestraPrincipale view = new FinestraPrincipale();

                // 3. Istanzia il Controller collegando Model e View
                new VController(model, view);

                // 4. Mostra la finestra a schermo
                view.setVisible(true);
  
    }
}
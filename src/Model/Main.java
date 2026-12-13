package Model;
import java.util.ArrayList;

import Model.conti.ContoWeb;
import Model.eccezioni.NoAbbastanzaSoldiException;
import Model.eccezioni.NoLoggatoException;
import Model.eccezioni.PasswordVecchiaException;
import Model.eccezioni.PrelevaContoDepositoException;
import Model.eccezioni.CredenzialiSbagliateException;

public class Main {

	public static void main(String[] args) {
		

		
		// ISTANZIO UNA BANCA
		Banca bancaNovara=new Banca("Banca di Novara","BN",new ArrayList<Conto>());
		
		// INSERISCO 3 PERSONE NEL SISTEMA DELLA BANCA ASSOCIANDOGLI CONTO CORRENTE, DEPOSITO E WEB
		Persona per0=new Persona("Corrente", "cor","COR123", "Cor01");
		Persona per1=new Persona("Deposito", "dep","DEP123","Deop01");
		Persona per2=new Persona("Web", "web","WEB123","Web01");
		
		bancaNovara.aggiungiContoCorrente(per0);
		bancaNovara.aggiungiContoDeposito(per1);
		bancaNovara.aggiungiContoWeb(per2);
		
		// FACCIO OPERAZIONI CON CONTO CORRENTE(Aggiungere accountable, arrivare a fine mese, rimuovere accountable, arrivare a fine mese, fare operazioni)
		bancaNovara.getArrayConti().get(0).operazione("Stipendio",20000.0);
		bancaNovara.getArrayConti().get(0).aggiungiAccountable(new Accountable("Netflix",20));
		bancaNovara.getArrayConti().get(0).fineMese();
		System.out.println(bancaNovara.getArrayConti().get(0).getSaldo());
		bancaNovara.getArrayConti().get(0).operazione("Tassa",-19980.0);
		try { 
			bancaNovara.getArrayConti().get(0).fineMese(); //PRELEVO TROPPI SOLDI
		}catch(NoAbbastanzaSoldiException e) {
			System.out.println("[ERRORE]:\n"+e.getMessage());
		}
		
		bancaNovara.getArrayConti().get(0).rimuoviAccountable(0);
		bancaNovara.getArrayConti().get(0).fineMese();
		System.out.println(bancaNovara.getArrayConti().get(0).getSaldo());
		
		//FACCIO OPERAZIONI CON CONTO DEPOSITO(Operazione non valida)
		try {
			bancaNovara.getArrayConti().get(1).operazione("OperazioneNonValida", -200); // PRELEVO DA UN CONTO DEPOSITO
		}catch(PrelevaContoDepositoException e) {
			System.out.println("[ERRORE]:\n"+e.getMessage());
		}
		// FACCIO OPERAZIONI CON CONTO WEB
		ContoWeb cnt = ((ContoWeb)bancaNovara.getArrayConti().get(2));
		
		cnt.logIn("Web01","ChangeMe");
		try {
			cnt.operazione("Stipendio", 20);
		}catch(PasswordVecchiaException e) {			// ESEGUO UN'OPERAZIONE SENZA CAMBIARE LA PASSWORD
			System.out.println("[ERRORE] :\n"+e.getMessage());
		}
		try{
			cnt.cambiaPassword( "ChangeMe", "NuovaPass123");
		}catch(CredenzialiSbagliateException e) {					// SBAGLIO LE CREDENZIALI PER IL LOG IN 
			System.out.println("[ERRORE]:\n"+e.getMessage());
		}
		cnt.operazione("Stipendio", 21000);
		System.out.println("Password: "+cnt.getPer().getPassword());
		bancaNovara.getArrayConti().get(2).operazione("Ciao", -2000);
		cnt.logOut();
		try {
			cnt.cambiaPassword( "NuovaPass123","NuovaPass456" ); //NON PUOI CAMBIARE LA PASSWORD SE NON SEI LOGGATO
		}catch(NoLoggatoException e) {
			System.out.println("[ERRORE]:\n"+e.getMessage());
		}
		
			
	}

}

package Model.conti;
import Model.eccezioni.CredenzialiSbagliateException;

import java.util.ArrayList;

import Model.Accountable;
import Model.Conto;
import Model.Persona;
import Model.eccezioni.NoAbbastanzaSoldiException;
import Model.eccezioni.NoLoggatoException;
import Model.eccezioni.PasswordVecchiaException;

public class ContoWeb extends Conto{
	
	private boolean loggedIn;
	private boolean passwordCambiata;
	

	public ContoWeb(String iban,Persona per) {
		super( iban,per);
		per.setPassword("ChangeMe");
		super.setTipoConto("ContoWeb");
	}
	public ContoWeb(String iban,Persona per,double saldo, ArrayList<Accountable> arrayAccount) {
		super(iban, per,saldo,arrayAccount);
		super.setTipoConto("ContoWeb");
	}
	public void logIn(String username, String password) {
		if(!(per.getUsername().equals(username) && per.getPassword().equals(password))) {
			loggedIn=false;
			throw new CredenzialiSbagliateException();	
		}
		loggedIn=true;
	}
	
	public void logOut() {
		if(!loggedIn) throw new NoLoggatoException();
		loggedIn=false;
	}
	
	public void passwordAggiornata() {
		if(per.getPassword().equals("ChangeMe")) passwordCambiata=false;
		else passwordCambiata=true;
	}
	
	public void cambiaPassword(String passAttualeInserita, String nuovaPass) {
		if(!loggedIn) throw new NoLoggatoException();
		if(!passAttualeInserita.equals(per.getPassword())) throw new CredenzialiSbagliateException();
		per.setPassword(nuovaPass);
		passwordAggiornata();
	}
	
	@Override
	public void operazione(String causale, double soldi) {
		if(!loggedIn) throw new NoLoggatoException();
		if(!passwordCambiata) throw new PasswordVecchiaException();
		if(super.getSaldo()<-soldi) throw new NoAbbastanzaSoldiException(causale, soldi, super.getSaldo());
		super.setSaldo(super.getSaldo()+soldi);
		System.out.println("[Username]: "+per.getUsername()+ "\n[Causale]: "+ causale+ "\n[Importo operazione]: "+ soldi+ "\n[Saldo attuale]: "+super.getSaldo());
	}
	
	// ORA FACCIO L'OVERRIDE DEI METODI DI CONTO PERCHE' NON DEVONO ESSERE ACCESSIBILI NEANCHE QUELLI SE NON SI È LOGGATI O SE NON SI È CAMBIATI LA PASSWORD DI DEFAULT
	
	@Override
	public void aggiungiAccountable(Accountable acnt) {
		if(!loggedIn) throw new NoLoggatoException();
		if(!passwordCambiata) throw new PasswordVecchiaException();
		super.aggiungiAccountable(acnt);
	}
	
	@Override
	public void rimuoviAccountable(int index) {
		if(!loggedIn) throw new NoLoggatoException();
		if(!passwordCambiata) throw new PasswordVecchiaException();
		super.rimuoviAccountable(index);
	}
	
	@Override
	public void stampaDettagli() {
		if(!loggedIn) throw new NoLoggatoException();
		if(!passwordCambiata) throw new PasswordVecchiaException();
		super.stampaDettagli();
	}
	
	@Override
	public void fineMese() {
		if(!loggedIn) throw new NoLoggatoException();
		if(!passwordCambiata) throw new PasswordVecchiaException();
		super.fineMese();
	}
	
	public boolean isLoggedIn() {
		return loggedIn;
	}
	public void setLoggedIn(boolean loggedIn) {
		if(!loggedIn) throw new NoLoggatoException();
		this.loggedIn = loggedIn;
	}
	public boolean isPasswordCambiata() {
		if(!loggedIn) throw new NoLoggatoException();
		return passwordCambiata;
	}
	public void setPasswordCambiata(boolean passwordCambiata) {
		if(!loggedIn) throw new NoLoggatoException();
		this.passwordCambiata = passwordCambiata;
	}
}

package Model.conti;


import java.util.ArrayList;

import Model.Accountable;
import Model.Conto;
import Model.Persona;
import Model.eccezioni.PrelevaContoDepositoException;

public class ContoDeposito extends Conto{
	
	public ContoDeposito( String iban, Persona per) {
		super(iban,per);
		super.setTipoConto("ContoDeposito");
	}
	public ContoDeposito(String iban,Persona per,double saldo, ArrayList<Accountable> arrayAccount) {
		super(iban, per,saldo,arrayAccount);
		super.setTipoConto("ContoDeposito");
	}
	
	public void operazione(String causale, double soldi) {
		if(soldi<0) {
			throw new PrelevaContoDepositoException();
		}
		super.setSaldo(super.getSaldo()+soldi);
		System.out.println("[Causale]: "+ causale+ "\n[Importo operazione]: "+ soldi+ "\n[Saldo attuale]: "+super.getSaldo());
		
	}

}

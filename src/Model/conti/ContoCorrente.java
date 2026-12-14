package Model.conti;


import java.util.ArrayList;

import Model.Accountable;
import Model.Conto;
import Model.Persona;
import Model.eccezioni.NoAbbastanzaSoldiException;

public class ContoCorrente extends Conto{
	
	public ContoCorrente(String iban,Persona per) {
		super( iban,per);
		super.setTipoConto("ContoCorrente");
	}
	
	public ContoCorrente(String iban,Persona per,double saldo, ArrayList<Accountable> arrayAccount) {
		super(iban, per,saldo,arrayAccount);
		super.setTipoConto("ContoCorrente");
	}
	
	public void operazione(String causale, double soldi) {
		if(super.getSaldo()<-soldi) {
			throw new NoAbbastanzaSoldiException(causale, soldi, super.getSaldo());
		}
		super.setSaldo(super.getSaldo()+soldi);
		System.out.println("[Causale]: "+ causale+ "\n[Importo operazione]: "+ soldi+ "\n[Saldo attuale]: "+super.getSaldo());
		
	}
}

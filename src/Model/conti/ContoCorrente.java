package Model.conti;


import Model.Conto;
import Model.Persona;
import Model.eccezioni.NoAbbastanzaSoldiException;

public class ContoCorrente extends Conto{
	
	public ContoCorrente(Persona per) {
		super( per);
		super.setTipoConto("Conto Corrente");
	}
	
	public void operazione(String causale, double soldi) {
		if(super.getSaldo()<-soldi) {
			throw new NoAbbastanzaSoldiException(causale, soldi, super.getSaldo());
		}
		super.setSaldo(super.getSaldo()+soldi);
		System.out.println("[Causale]: "+ causale+ "\n[Importo operazione]: "+ soldi+ "\n[Saldo attuale]: "+super.getSaldo());
		
	}
}

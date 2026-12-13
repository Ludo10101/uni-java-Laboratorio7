package Model.conti;


import Model.Conto;
import Model.Persona;
import Model.eccezioni.PrelevaContoDepositoException;

public class ContoDeposito extends Conto{
	
	public ContoDeposito( Persona per) {
		super(per);
		super.setTipoConto("Conto Deposito");
	}
	
	public void operazione(String causale, double soldi) {
		if(soldi<0) {
			throw new PrelevaContoDepositoException();
		}
		super.setSaldo(super.getSaldo()+soldi);
		System.out.println("[Causale]: "+ causale+ "\n[Importo operazione]: "+ soldi+ "\n[Saldo attuale]: "+super.getSaldo());
		
	}

}

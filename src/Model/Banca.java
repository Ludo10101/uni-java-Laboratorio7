package Model;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import Model.conti.ContoCorrente;
import Model.conti.ContoDeposito;
import Model.conti.ContoWeb;
import Model.eccezioni.CredenzialiSbagliateException;
public class Banca {
	private String nome;
	private String radiceIban;
	private ArrayList<Conto> arrayConti;

	
	public Banca(String nome, String radiceIban, ArrayList<Conto> arrayConti ) {
		this.nome=nome;
		this.radiceIban=radiceIban;
		this.arrayConti=arrayConti;
	}
	
	public String generaIban() {
		return this.radiceIban+arrayConti.size();
	}
	//Voglio che il conto sia legato alla banca, cioè ogni conto di una stessa banca deve avere la stessa radice di iban
	public void aggiungiContoCorrente (Persona per) {
		Conto cnt=new ContoCorrente(per);
		cnt.setIban(generaIban());
		arrayConti.add(cnt);
	}
	public void aggiungiContoDeposito(Persona per) {
		Conto cnt=new ContoDeposito(per);
		cnt.setIban(generaIban());
		arrayConti.add(cnt);
	}
	public void aggiungiContoWeb(Persona per) {
		Conto cnt=new ContoWeb(per);
		generaIban();
		arrayConti.add(cnt);
	}
	public void eliminaConto(Persona carrierCodiceFiscale) throws CredenzialiSbagliateException {
		Iterator<Conto> i=arrayConti.iterator();
		boolean flag = false;
		while(i.hasNext()) {
			Conto c=i.next();
			if(c.getPer().getCf().equals(carrierCodiceFiscale.getCf())){
				i.remove();
				flag=true;
			}
		}
		if(flag==false) throw new CredenzialiSbagliateException();
	}
	
	public List<Object[]> getParametriConti(){
		List <Object[]> l=new ArrayList<>();
		
		for(Conto c :arrayConti) {
			Object[] riga=new Object[4];
			riga[0]=c.getPer().getCf();
			riga[1]=c.getTipoConto();
			riga[2]=c.getIban();
			riga[3]=c.getSaldo();
			l.add(riga);
		}
		return l;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getRadiceIban() {
		return radiceIban;
	}

	public void setRadiceIban(String radiceIban) {
		this.radiceIban = radiceIban;
	}

	public ArrayList<Conto> getArrayConti() {
		return arrayConti;
	}

	public void setArrayConti(ArrayList<Conto> arrayConti) {
		this.arrayConti = arrayConti;
	}

}
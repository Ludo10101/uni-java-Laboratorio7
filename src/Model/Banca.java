package Model;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import Model.conti.ContoCorrente;
import Model.conti.ContoDeposito;
import Model.conti.ContoWeb;
import Model.eccezioni.CredenzialiSbagliateException;
import Persistence.IContiDAO;
public class Banca {
	private String nome;
	private String radiceIban;
	private ArrayList<Conto> arrayConti;
	private int progressivoIban;
	private IContiDAO contiDAO;

	
	public Banca(String nome, String radiceIban, IContiDAO contiDAO ) {
		this.nome=nome;
		this.radiceIban=radiceIban;
		progressivoIban=0;
		this.contiDAO=contiDAO;
		try {
			arrayConti= contiDAO.recuperaContiDaPersistenza();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public String generaIban() {
		progressivoIban++;
		return this.radiceIban+(progressivoIban-1);
		
	}
	public int getProgressivoIban() {
		return progressivoIban;
	}

	public void setProgressivoIban(int progressivoIban) {
		this.progressivoIban = progressivoIban;
	}

	//Voglio che il conto sia legato alla banca, cioè ogni conto di una stessa banca deve avere la stessa radice di iban
	public Conto aggiungiContoCorrente (Persona per) {
		Conto cnt=new ContoCorrente(generaIban(),per);
		arrayConti.add(cnt);
		try {
			contiDAO.salvaSingoloConto(cnt);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return cnt;
	}
	public Conto aggiungiContoDeposito(Persona per) {
		Conto cnt=new ContoDeposito(generaIban(),per);
		arrayConti.add(cnt);
		try {
			contiDAO.salvaSingoloConto(cnt);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return cnt;
	}
	public Conto aggiungiContoWeb(Persona per) {
		Conto cnt=new ContoWeb(generaIban(),per);
		arrayConti.add(cnt);
		try {
			contiDAO.salvaSingoloConto(cnt);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return cnt;
	}
	public void eliminaConto(String iban) throws CredenzialiSbagliateException {
		Iterator<Conto> i=arrayConti.iterator();
		boolean flag = false;
		while(i.hasNext()) {
			Conto c=i.next();
			if(c.getIban().equals(iban)){
				i.remove();
				flag=true;
			}
		}
		if(flag==false) throw new CredenzialiSbagliateException();
		contiDAO.eliminaConto(iban);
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
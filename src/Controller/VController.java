package Controller;
import java.awt.event.ActionEvent;

import java.awt.event.ActionListener;
import Model.eccezioni.CredenzialiSbagliateException;
import Model.Persona;
import View.FinestraPrincipale;
import Model.Banca;
public class VController {
	private Banca model;
	private FinestraPrincipale view;
	
	public VController(Banca model, FinestraPrincipale view) {
		this.model=model;
		this.view=view;
		
		this.view.addListenerContoCorrente(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent a) {
				model.aggiungiContoCorrente(estraiPersonaDaView());
				view.pulisciCampi();
				view.mostraMessaggio("Il conto corrente è stato salvato con successo.\n");
			}
		});
		this.view.addListenerContoDeposito(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent a) {
				model.aggiungiContoDeposito(estraiPersonaDaView());
				view.pulisciCampi();
				view.mostraMessaggio("Il conto deposito è stato salvato con successo.\n");
			}
		});
		this.view.addListenerContoWeb(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent a) {
				model.aggiungiContoWeb(estraiPersonaDaView());
				view.pulisciCampi();
				view.mostraMessaggio("Il conto web è stato salvato con successo.\n");			
			}
		});
		
		this.view.addListenerRimuoviConto(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent a) {
				view.mostraPanel("EtichettaRimuoviContoPanel");
			}
		});
		
		this.view.addListenerInviaRimuoviConto(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent a) {
				try {
				model.eliminaConto(view.getCampoIbanRimuoviConto());
				view.pulisciCampoRimuoviConto();
				view.mostraMessaggio("Conto rimosso correttamente.\n");
				}catch(CredenzialiSbagliateException e) {
					view.mostraMessaggio("Non esiste un conto con l'Iban inserito nel nostro registro.\n");
					
				}
				
			}
		});
		/*this.view.addListenerRimuoviConto(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent a) {
				try {
					model.eliminaConto(estraiPersonaDaView());
					view.pulisciCampi();
					view.mostraMessaggio("Il conto è stato eliminato con successo.\n");
				}catch(CredenzialiSbagliateException e) {
					view.mostraMessaggio("Il conto con il codice fiscale inserito non è stato trovato.\n");
				}
			}
		});
	*/
		this.view.addListenerRegistro(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent a) {
				view.aggiornaTabellaRegistro(model.getParametriConti());
				view.mostraPanel("EtichettaRegistroPanel");	
			}
		});
		
		this.view.addListenerIndietroRegistro(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent a) {
				view.mostraPanel("EtichettaPanelIniziale");
				
			}
		});
		
		this.view.addListenerIndietroRimuoviConto(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent a) {
				view.mostraPanel("EtichettaPanelIniziale");
			}
		});

	}
	

	
	private Persona estraiPersonaDaView() {
	    return new Persona(
	        view.getNome(),
	        view.getCognome(),
	        view.getCodiceFiscale(),
	        view.getUsername()
	    );
	}


	public Banca getModel() {
		return model;
	}


	public void setModel(Banca model) {
		this.model = model;
	}


	public FinestraPrincipale getView() {
		return view;
	}


	public void setView(FinestraPrincipale view) {
		this.view = view;
	}
}

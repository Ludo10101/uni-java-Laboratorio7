
package View;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.*;

public class FinestraPrincipale extends JFrame {
    private static final long serialVersionUID = 1L;

    // Campi di testo per i dati della Persona
    private JTextField txtNome;
    private JTextField txtCognome;
    private JTextField txtCodiceFiscale;
    private JTextField txtUsername;
 

    // Bottoni
    private JButton btnContoCorrente;
    private JButton btnContoDeposito;
    private JButton btnContoWeb;
    private JButton btnRimuoviConto;
    private JButton btnRegistro;
    
    
    private RegistroPanel registroPanel;
    private RimuoviContoPanel rimuoviContoPanel;

    private CardLayout layout;

    public FinestraPrincipale() {
        setTitle("Gestione Banca");
        setSize(380, 480); // Aumentata per ospitare sia i campi che i bottoni
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        layout = new CardLayout();
        setLayout(layout);

        // Pannello principale della schermata iniziale diviso in form (CENTER) e bottoni (SOUTH)
        JPanel panelIniziale = new JPanel(new BorderLayout(10, 15));
        panelIniziale.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // 1. Pannello del Form (5 righe, 2 colonne: Etichetta a sinistra, Campo a destra)
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 10, 10));

        txtNome = new JTextField();
        txtCognome = new JTextField();
        txtCodiceFiscale = new JTextField();
        txtUsername = new JTextField();

        panelForm.add(new JLabel("Nome:"));
        panelForm.add(txtNome);
        panelForm.add(new JLabel("Cognome:"));
        panelForm.add(txtCognome);
        panelForm.add(new JLabel("Codice Fiscale:"));
        panelForm.add(txtCodiceFiscale);
        panelForm.add(new JLabel("Username:"));
        panelForm.add(txtUsername);


        // 2. Pannello dei Bottoni (5 righe, 1 colonna)
        JPanel panelBottoni = new JPanel(new GridLayout(5, 1, 0, 8));

        btnContoCorrente = new JButton("Crea conto Corrente");
        btnContoDeposito = new JButton("Crea conto Deposito");
        btnContoWeb = new JButton("Crea conto Web");
        btnRimuoviConto = new JButton("Rimuovi Conto");
        btnRegistro = new JButton("Registro");

        panelBottoni.add(btnContoCorrente);
        panelBottoni.add(btnContoDeposito);
        panelBottoni.add(btnContoWeb);
        panelBottoni.add(btnRimuoviConto);
        panelBottoni.add(btnRegistro);

        // Assemblaggio di panelIniziale
        panelIniziale.add(panelForm, BorderLayout.CENTER);
        panelIniziale.add(panelBottoni, BorderLayout.SOUTH);

        add(panelIniziale, "EtichettaPanelIniziale");
        registroPanel=new RegistroPanel();
        add(registroPanel,"EtichettaRegistroPanel");
        rimuoviContoPanel=new RimuoviContoPanel();
        add(rimuoviContoPanel,"EtichettaRimuoviContoPanel");
        
    }

    // --- GETTER PER I DATI INSERITI (Chiamati dal Controller) ---
    // .trim() rimuove eventuali spazi accidentali all'inizio o alla fine

    public String getNome() {
        return txtNome.getText().trim();
    }

    public String getCognome() {
        return txtCognome.getText().trim();
    }

    public String getCodiceFiscale() {
        return txtCodiceFiscale.getText().trim();
    }

    public String getUsername() {
        return txtUsername.getText().trim();
    }


    // --- METODO DI UTILITÀ PER RESETTARE IL FORM ---
    public void pulisciCampi() {
        txtNome.setText("");
        txtCognome.setText("");
        txtCodiceFiscale.setText("");
        txtUsername.setText("");

    }

    public void mostraMessaggio(String messaggio) {
        JOptionPane.showMessageDialog(this, messaggio);
    }

    // --- METODI PER REGISTRARE I LISTENER (Chiamati dal Controller) ---

    public void addListenerContoCorrente(ActionListener l) {
        btnContoCorrente.addActionListener(l);
    }

    public void addListenerContoDeposito(ActionListener l) {
        btnContoDeposito.addActionListener(l);
    }

    public void addListenerContoWeb(ActionListener l) {
        btnContoWeb.addActionListener(l);
    }

    public void addListenerRimuoviConto(ActionListener l) {
        btnRimuoviConto.addActionListener(l);
    }

    public void addListenerRegistro(ActionListener l) {
        btnRegistro.addActionListener(l);
    }
    
    public void mostraPanel(String etichetta) {
    	layout.show(getContentPane(),etichetta);
    }
    
    public void aggiornaTabellaRegistro(List <Object[]> righe) {
    	registroPanel.aggiornaTabella(righe);
    }
    public void addListenerIndietroRegistro(ActionListener l) {
    	registroPanel.addListenerIndietro(l);
    }
    public void pulisciCampoRimuoviConto() {
    	rimuoviContoPanel.pulisciCampo();
    }
    public void addListenerInviaRimuoviConto(ActionListener l) {
    	rimuoviContoPanel.addListenerInvia(l);
    }
    public void addListenerIndietroRimuoviConto(ActionListener l) {
    	rimuoviContoPanel.addListenerIndietro(l);
    }
    public String getCampoIbanRimuoviConto() {
    	return rimuoviContoPanel.getCampoIban().getText();
    }
    
}

	/*
	 * Ruolo nel Pattern Observer: 
	 * 
	 * Ogni JButton agisce da Subject (sorgente dell'evento) e il Controller 
	 * fornisce gli Observer (le istanze di ActionListener che reagiscono al click).

	Incapsulamento (Information Hiding): 
	Poiché i bottoni sono private dentro FinestraPrincipale, il Controller non può 
	(e non deve) accedere direttamente all'oggetto grafico JButton per chiamare 
	getBottone().addActionListener(...). Se esponevi il JButton tramite un getter, 
	il Controller avrebbe avuto accesso a tutti i metodi grafici del bottone 
	(es. cambiarne colore, testo, dimensione o disabilitarlo), violando la separazione delle responsabilità.

	Interfaccia pubblica minima della View: 
	Creando nella View un metodo dedicato per ciascun bottone (es. addListenerContoCorrente(ActionListener l)), 
	la View espone solo la capacità di registrare un osservatore su quell'azione specifica, nascondendo completamente 
	come è fatta l'interfaccia grafica al suo interno (domani potresti sostituire quel JButton con una voce di un 
	JMenuItem senza dover cambiare una sola riga nel Controller).
	 * 
	 * 
	 * */
	


package View;


import java.awt.GridLayout;
import java.awt.event.ActionListener;

import javax.swing.*;

public class RimuoviContoPanel extends JPanel{
		private static final long serialVersionUID = 1L;
		private JButton btnIndietro;
		private JButton btnInvia;
		private	JTextField campoIban;
		
		public RimuoviContoPanel() {
			setLayout(new GridLayout(4,1,10,10));
			add(new JLabel("Inserisci l'IBAN del conto da eliminare"));
			campoIban=new JTextField();
			btnInvia=new JButton("Invia");
			btnIndietro=new JButton("Indietro");
			add(campoIban);
			add(btnInvia);
			add(btnIndietro);
		}
		public void addListenerInvia (ActionListener l) {
			btnInvia.addActionListener(l);
		}
		
		public void addListenerIndietro (ActionListener l) {
			btnIndietro.addActionListener(l);
		}
		public void pulisciCampo() {
			campoIban.setText("");
		}
		
		public JButton getBtnIndietro() {
			return btnIndietro;
		}

		public void setBtnIndietro(JButton btnIndietro) {
			this.btnIndietro = btnIndietro;
		}

		public JButton getBtnInvia() {
			return btnInvia;
		}

		public void setBtnInvia(JButton btnInvia) {
			this.btnInvia = btnInvia;
		}

		public JTextField getCampoIban() {
			return campoIban;
		}

		public void setCampoIban(JTextField campoIban) {
			this.campoIban = campoIban;
		}

		public static long getSerialversionuid() {
			return serialVersionUID;
		}
}

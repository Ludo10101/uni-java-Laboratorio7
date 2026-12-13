package View;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class RegistroPanel extends JPanel{
	private static final long serialVersionUID = 1L;
	private JTable tabellaConti;
	private DefaultTableModel tableModel;
	private JButton btnIndietro;
	

	public RegistroPanel() {
		setLayout(new BorderLayout(10,10));
		String[] colonne = {"Codice Fiscale", "Tipo Conto", "IBAN", "Saldo"};
		tableModel= new DefaultTableModel(colonne,0) {   // 0 indica il numero delle righe iniziale
			private static final long serialVersionUID = 1L;
			
			@Override
		    public boolean isCellEditable(int row, int column) {
		        return false;
		    }
		};
		
		tabellaConti=new JTable(tableModel);
		JScrollPane scrollPane=new JScrollPane(tabellaConti);
		add(scrollPane,BorderLayout.CENTER);
		btnIndietro= new JButton("Indietro");
		add(btnIndietro, BorderLayout.SOUTH);
		
			
		}
		public void aggiornaTabella(List<Object[]> righe) {
			tableModel.setRowCount(0);
			for(Object[] o:righe) {
				tableModel.addRow(o);
				
			}
		}
		
		public void addListenerIndietro(ActionListener l) {
			btnIndietro.addActionListener(l);
		}

}

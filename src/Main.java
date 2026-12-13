import javax.swing.SwingUtilities;

import View.FinestraPrincipale;

public class Main {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
		    @Override
		    public void run() {
		        FinestraPrincipale view = new FinestraPrincipale();
		        view.setVisible(true);
		    }
		});
	}

}

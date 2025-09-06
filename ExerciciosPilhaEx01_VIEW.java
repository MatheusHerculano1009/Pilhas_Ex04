package view;

import controller.ConverteController;
import javax.swing.JOptionPane;


public class ExerciciosPilhaEx01_VIEW {
	
	public static void main(String[] args) throws Exception {
		
		ConverteController m = new ConverteController();
		
		int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um número decimal e ele será convertido para binário: "));
		while (numero < 0 || numero > 1000) {
			JOptionPane.showMessageDialog(null, "O valor deve estar entre 0 e 1000");
			numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um número decimal e ele será convertido para binário: "));
		}
		m.decToBin(numero);

	}

}

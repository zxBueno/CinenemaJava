package src;
import javax.swing.JOptionPane;

import src.Ingressos;

public class PromocaoControl {
	public void venderIngresso(
			Ingressos ingresso
	) {

		JOptionPane.showMessageDialog(

			null,

			"Ingresso vendido!\n\n"

			+ ingresso.imprimir()

		);

	}

}//fim da class

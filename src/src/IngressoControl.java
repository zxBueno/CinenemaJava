package src;

import javax.swing.JOptionPane;
import src.Ingressos;

public class IngressoControl {
	

	// Método vender ingresso
	public void venderIngresso(
			Ingressos ingresso
	) {

		JOptionPane.showMessageDialog(

			null,

			"Ingresso vendido com sucesso!\n\n"

			+ ingresso.imprimir()

		);

	} // Fim do venderIngresso

}

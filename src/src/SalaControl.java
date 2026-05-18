package src;

import javax.swing.JOptionPane;
import src.Salas;

public class SalaControl {
	

	// Método cadastrar sala
	public void cadastrarSala(
			Salas sala
	) {

		JOptionPane.showMessageDialog(

			null,

			"Sala cadastrada com sucesso!\n\n"

			+ sala.imprimir()

		);

	} // Fim do cadastrarSala

} // Fim da classe


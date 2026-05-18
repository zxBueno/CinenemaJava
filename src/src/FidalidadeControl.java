package src;

import javax.swing.JOptionPane;

import src.Fidelidade;

public class FidalidadeControl {
	
	public void cadastrarFidelidade(
			Fidelidade fidelidade
	) {

		JOptionPane.showMessageDialog(

			null,

			"Cartão fidelidade cadastrado!\n\n"

			+ fidelidade.imprimir()

		);

}

}

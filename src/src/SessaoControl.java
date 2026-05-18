package src;

import javax.swing.JOptionPane;
import src.Sessao;

public class SessaoControl {
	// Método cadastrar sessão
		public void cadastrarSessao(
				Sessao sessao
		) {

			JOptionPane.showMessageDialog(

				null,

				"Sessão cadastrada com sucesso!\n\n"

				+ sessao.imprimir()

			);

		} // Fim do cadastrarSessao
	

}//Fim da classe

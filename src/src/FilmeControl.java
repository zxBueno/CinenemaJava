package src;

import javax.swing.JOptionPane;
import src.Filme;



public class FilmeControl {
	// Método cadastrar filme
		public void cadastrarFilme(
				Filme filme
		) {

			JOptionPane.showMessageDialog(

				null,

				"Filme cadastrado com sucesso!\n\n"

				+ filme.imprimir()
				
);

		}//Fim do cadastrarFilme
	

}//Fim da classe

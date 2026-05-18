package src;

import javax.swing.*;

import src.Cliente;

public class ClienteControl {

		// Método cadastrar cliente
		public void cadastrarCliente(
				Cliente cliente
		) {

			JOptionPane.showMessageDialog(

				null,

				"Cliente cadastrado com sucesso!\n\n"

				+ cliente.imprimir()

			);

		} // Fim do cadastrarCliente

	} // Fim da classe


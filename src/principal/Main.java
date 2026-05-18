package principal;
import java.time.LocalDate;
import javax.swing.JOptionPane;

import DAO.ClienteDAO;
import src.Cliente;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		


		int opcao = 0;

		while(opcao != 4) {

			String menu = """

			=========== CINEMA ===========

			1 - Ver filmes
			2 - Comprar ingresso
			3 - Ver promoções
			4 - Sair

			Escolha uma opção:
			""";

			opcao = Integer.parseInt(

				JOptionPane.showInputDialog(menu)

			);

			switch(opcao) {

			// ====================================
			// VER FILMES
			// ====================================

			case 1:

				String filmes = """

				========== FILMES ==========

				1 - Vingadores
				2 - Batman
				3 - Coringa
				4 - Avatar

				""";

				JOptionPane.showMessageDialog(

					null,

					filmes

				);

			break;

			// ====================================
			// COMPRAR INGRESSO
			// ====================================

			case 2:

				String filmeEscolhido = JOptionPane.showInputDialog(

					"""
					Escolha o filme:

					1 - Vingadores
					2 - Batman
					3 - Coringa
					4 - Avatar
					"""

				);

				String sessao = JOptionPane.showInputDialog(

					"""
					Escolha a sessão:

					14:00
					16:00
					20:00
					"""

				);

				String assento = JOptionPane.showInputDialog(

					"Escolha o assento:"
				);

				String nomeCliente = JOptionPane.showInputDialog(

					"Digite seu nome:"
				);

				JOptionPane.showMessageDialog(

					null,

					"""
					=========== INGRESSO ===========

					Cliente: """ + nomeCliente +

					"\nFilme: " + filmeEscolhido +

					"\nSessão: " + sessao +

					"\nAssento: " + assento +

					"\n\nCompra realizada com sucesso!"

				);

			break;

			// ====================================
			// PROMOÇÕES
			// ====================================

			case 3:

				String promo = """

				======= PROMOÇÕES =======

				• Segunda = meia entrada

				• Fidelidade:
				10 pontos = ingresso grátis

				• Combo:
				Pipoca + Refri = R$ 25

				""";

				JOptionPane.showMessageDialog(

					null,

					promo

				);

			break;

			// ====================================
			// SAIR
			// ====================================

			case 4:

				JOptionPane.showMessageDialog(

					null,

					"Sistema encerrado!"
				);

			break;

			// ====================================
			// OPÇÃO INVÁLIDA
			// ====================================

			default:

				JOptionPane.showMessageDialog(

					null,

					"Opção inválida!"
				);

			}

		}

	}


	}



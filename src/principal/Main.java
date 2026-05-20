package principal;

import java.util.Date;
import javax.swing.JOptionPane;
import src.Cliente;
import src.Filme;
import src.Salas;
import src.Sessao;
import src.Ingressos;
import src.IngressoControl;

public class Main {

	public static void main(String[] args) {

		int opcao = 0;
		IngressoControl ingressoControl = new IngressoControl();

		while(opcao != 4) {

			String menu = """
			=========== CINEMA ===========

			1 - Ver filmes
			2 - Comprar ingresso
			3 - Ver promoções
			4 - Sair

			Escolha uma opção:
			""";

			try {
				opcao = Integer.parseInt(JOptionPane.showInputDialog(menu));
			} catch (NumberFormatException e) {
				opcao = 0;
			}

			switch(opcao) {

			case 1:
				String filmes = """
				========== FILMES ==========

				1 - Vingadores
				2 - Batman
				3 - Coringa
				4 - Avatar
				""";
				JOptionPane.showMessageDialog(null, filmes);
			break;

			case 2:
				String nomeCliente = JOptionPane.showInputDialog("Digite seu nome:");
				if (nomeCliente == null || nomeCliente.trim().isEmpty()) break;

				String cpfCliente = JOptionPane.showInputDialog("Digite seu CPF:");
				if (cpfCliente == null || cpfCliente.trim().isEmpty()) break;

				Cliente cliente = new Cliente();
				cliente.setCodigo(1);
				cliente.setNome(nomeCliente);
				cliente.setCPF(cpfCliente);

				String opcaoFilme = JOptionPane.showInputDialog("""
					Escolha o filme:

					1 - Vingadores
					2 - Batman
					3 - Coringa
					4 - Avatar
					""");
				if (opcaoFilme == null) break;

				String tituloFilme = switch (opcaoFilme) {
					case "1" -> "Vingadores";
					case "2" -> "Batman";
					case "3" -> "Coringa";
					case "4" -> "Avatar";
					default -> "Filme Desconhecido";
				};

				Filme filme = new Filme();
				filme.setTitulo(tituloFilme);

				String opcaoSessao = JOptionPane.showInputDialog("""
					Escolha a sessão:

					1 - 14:00
					2 - 16:00
					3 - 20:00
					""");
				if (opcaoSessao == null) break;

				String horarioSessao = switch (opcaoSessao) {
					case "1" -> "14:00";
					case "2" -> "16:00";
					case "3" -> "20:00";
					default -> "14:00";
				};

				int idSessaoMapeado = switch (opcaoFilme + "-" + opcaoSessao) {
					case "1-1" -> 1;
					case "1-2" -> 2;
					case "1-3" -> 3;
					case "2-1" -> 4;
					case "2-2" -> 5;
					case "2-3" -> 6;
					case "3-1" -> 7;
					case "3-2" -> 8;
					case "3-3" -> 9;
					case "4-1" -> 10;
					case "4-2" -> 11;
					case "4-3" -> 12;
					default -> 1;
				};

				Salas sala = new Salas();
				sala.setNumero(1);

				Sessao sessaoObjeto = new Sessao();
				sessaoObjeto.setCodigo(idSessaoMapeado);
				sessaoObjeto.setFilme(filme);
				sessaoObjeto.setSala(sala);
				sessaoObjeto.setHorario(horarioSessao);

				String formaPagamento = JOptionPane.showInputDialog("""
					Escolha a forma de pagamento:

					1 - Dinheiro
					2 - Cartão de Crédito
					3 - Cartão de Débito
					4 - PIX
					""");
				if (formaPagamento == null) break;

				String statusFinal = switch (formaPagamento) {
					case "1" -> "Vendido (Dinheiro)";
					case "2" -> "Vendido (Crédito)";
					case "3" -> "Vendido (Débito)";
					case "4" -> "Vendido (PIX)";
					default -> "Vendido";
				};

				Ingressos novoIngresso = new Ingressos();
				novoIngresso.setCodigo((int) (Math.random() * 100000));
				novoIngresso.setCliente(cliente);
				novoIngresso.setSessao(sessaoObjeto);
				novoIngresso.setValor(25.0f);
				novoIngresso.setStatus(statusFinal);
				novoIngresso.setDataCompra(new Date());

				ingressoControl.venderIngresso(novoIngresso);
			break;

			case 3:
				String promo = """
				======= PROMOÇÕES =======

				• Segunda = meia entrada

				• Fidelidade:
				1 ingresso = 1 ponto
				10 pontos = ingresso grátis

				• Combo:
				Pipoca + Refri = R$ 25
				""";
				JOptionPane.showMessageDialog(null, promo);
			break;

			case 4:
				JOptionPane.showMessageDialog(null, "Sistema encerrado!");
			break;

			default:
				JOptionPane.showMessageDialog(null, "Opção inválida!");
			}
		}
	}
}
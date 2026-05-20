package src;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import DAO.FidelidadeDAO;
import DAO.IngressoDAO;

public class IngressoControl {

	private IngressoDAO ingressoDAO = new IngressoDAO();
	private FidelidadeDAO fidelidadeDAO = new FidelidadeDAO();
	private List<String> assentosSelecionados = new ArrayList<>();

	public void venderIngresso(Ingressos ingresso) {

		String cpf = ingresso.getCliente().getCPF();

		if (!validarCPF(cpf)) {
			JOptionPane.showMessageDialog(null, "CPF inválido! Verifique os números digitados.", "CPF Inválido", JOptionPane.ERROR_MESSAGE);
			return;
		}

		int quantidade = 0;
		while (quantidade <= 0 || quantidade > 20) {
			try {
				String input = JOptionPane.showInputDialog("Quantos ingressos deseja comprar? (1 a 20)");
				if (input == null) return;
				quantidade = Integer.parseInt(input.trim());
				if (quantidade <= 0 || quantidade > 20) {
					JOptionPane.showMessageDialog(null, "Digite um número entre 1 e 20.");
				}
			} catch (NumberFormatException e) {
				JOptionPane.showMessageDialog(null, "Digite um número válido.");
			}
		}

		chamarTelaAssentos(ingresso.getSessao().getCodigo(), quantidade);

		if (assentosSelecionados.size() < quantidade) {
			JOptionPane.showMessageDialog(null, "Operação cancelada. Nem todos os assentos foram selecionados.");
			assentosSelecionados.clear();
			return;
		}

		Fidelidade fidelidade = fidelidadeDAO.buscarPorCPF(cpf);
		if (fidelidade == null) {
			fidelidadeDAO.criarFidelidade(cpf, ingresso.getCliente().getCodigo());
			fidelidade = fidelidadeDAO.buscarPorCPF(cpf);
		}

		List<float[]> valoresPorIngresso = new ArrayList<>();
		float totalGeral = 0;

		for (int i = 0; i < quantidade; i++) {
			String assento = assentosSelecionados.get(i);

			boolean usouResgate = false;

			if (fidelidade != null && fidelidade.getPontos() >= 10) {
				int resposta = JOptionPane.showConfirmDialog(null,
					"Você tem " + fidelidade.getPontos() + " pontos de fidelidade!\n"
					+ "Deseja resgatar 10 pontos por ingresso grátis para o assento " + assento + "?",
					"Fidelidade",
					JOptionPane.YES_NO_OPTION
				);

				if (resposta == JOptionPane.YES_OPTION) {
					fidelidadeDAO.resgatarIngresso(cpf);
					fidelidade.setPontos(fidelidade.getPontos() - 10);
					valoresPorIngresso.add(new float[]{0.0f, i});
					totalGeral += 0.0f;
					usouResgate = true;
					JOptionPane.showMessageDialog(null, "Ingresso grátis resgatado para o assento " + assento + "!");
				}
			}

			if (!usouResgate) {
				float valor = escolherTipoIngresso(assento, i + 1, quantidade);
				if (valor < 0) {
					JOptionPane.showMessageDialog(null, "Operação cancelada.");
					assentosSelecionados.clear();
					return;
				}
				valoresPorIngresso.add(new float[]{valor, i});
				totalGeral += valor;
			}
		}

		boolean pagamentoOk = chamarTelaPagamento(ingresso, totalGeral);
		if (!pagamentoOk) {
			JOptionPane.showMessageDialog(null, "Pagamento cancelado.");
			assentosSelecionados.clear();
			return;
		}

		StringBuilder recibo = new StringBuilder();
		recibo.append("Ingressos vendidos com sucesso!\n\n");
		recibo.append("Cliente: ").append(ingresso.getCliente().getNome()).append("\n");
		recibo.append("CPF: ").append(ingresso.getCliente().getCPF()).append("\n");
		recibo.append("Filme: ").append(ingresso.getSessao().getFilme().getTitulo()).append("\n");
		recibo.append("Horário: ").append(ingresso.getSessao().getHorario()).append("\n\n");

		for (int i = 0; i < quantidade; i++) {
			String assento = assentosSelecionados.get(i);
			float valor = valoresPorIngresso.get(i)[0];

			String tipoStr = valor == 0.0f ? "Grátis (Fidelidade)"
						   : valor == 12.5f ? "Meia Entrada"
						   : valor == 45.0f ? "VIP"
						   : "Inteira";

			Ingressos novoIngresso = new Ingressos();
			novoIngresso.setCodigo((int) (Math.random() * 100000));
			novoIngresso.setCliente(ingresso.getCliente());
			novoIngresso.setSessao(ingresso.getSessao());
			novoIngresso.setAssento(assento);
			novoIngresso.setValor(valor);
			novoIngresso.setStatus(ingresso.getStatus());
			novoIngresso.setDataCompra(ingresso.getDataCompra());

			ingressoDAO.venderIngresso(novoIngresso);
			fidelidadeDAO.adicionarPonto(cpf);

			recibo.append("Assento ").append(assento)
				  .append(" | ").append(tipoStr)
				  .append(" | R$ ").append(String.format("%.2f", valor)).append("\n");
		}

		int pontosFinais = (fidelidade != null ? fidelidade.getPontos() : 0) + quantidade;

		recibo.append("\nTotal: R$ ").append(String.format("%.2f", totalGeral));
		recibo.append("\n⭐ Pontos de fidelidade: ").append(pontosFinais);

		JOptionPane.showMessageDialog(null, recibo.toString());

		assentosSelecionados.clear();
	}

	private float escolherTipoIngresso(String assento, int numero, int total) {
		String[] opcoes = {"Inteira - R$ 25,00", "Meia Entrada - R$ 12,50", "VIP - R$ 45,00"};
		int escolha = JOptionPane.showOptionDialog(
			null,
			"Ingresso " + numero + " de " + total + " — Assento: " + assento + "\nEscolha o tipo:",
			"Tipo de Ingresso",
			JOptionPane.DEFAULT_OPTION,
			JOptionPane.QUESTION_MESSAGE,
			null,
			opcoes,
			opcoes[0]
		);

		return switch (escolha) {
			case 0 -> 25.0f;
			case 1 -> 12.5f;
			case 2 -> 45.0f;
			default -> -1;
		};
	}

	private boolean validarCPF(String cpf) {
		String numeros = cpf.replaceAll("[^0-9]", "");

		if (numeros.length() != 11) return false;
		if (numeros.matches("(\\d)\\1{10}")) return false;

		int soma = 0;
		for (int i = 0; i < 9; i++) {
			soma += Character.getNumericValue(numeros.charAt(i)) * (10 - i);
		}
		int primeiroDigito = 11 - (soma % 11);
		if (primeiroDigito >= 10) primeiroDigito = 0;
		if (primeiroDigito != Character.getNumericValue(numeros.charAt(9))) return false;

		soma = 0;
		for (int i = 0; i < 10; i++) {
			soma += Character.getNumericValue(numeros.charAt(i)) * (11 - i);
		}
		int segundoDigito = 11 - (soma % 11);
		if (segundoDigito >= 10) segundoDigito = 0;
		if (segundoDigito != Character.getNumericValue(numeros.charAt(10))) return false;

		return true;
	}

	private boolean chamarTelaPagamento(Ingressos ingresso, float totalGeral) {
		String formaPagamento = ingresso.getStatus();

		if (formaPagamento.contains("Dinheiro")) {
			JOptionPane.showMessageDialog(null,
				"💵 Dirija-se ao caixa para efetuar o pagamento.\n\n"
				+ "Valor total a pagar: R$ " + String.format("%.2f", totalGeral),
				"Pagamento em Dinheiro",
				JOptionPane.INFORMATION_MESSAGE
			);
			return true;
		}

		if (formaPagamento.contains("PIX")) {
			return telaPix(ingresso, totalGeral);
		}

		if (formaPagamento.contains("Crédito") || formaPagamento.contains("Débito")) {
			return telaCartao(ingresso, totalGeral);
		}

		return true;
	}

	private boolean telaPix(Ingressos ingresso, float totalGeral) {
		JDialog janela = new JDialog((Frame) null, "Pagamento via PIX", true);
		janela.setSize(380, 480);
		janela.setLayout(new BorderLayout());
		janela.setLocationRelativeTo(null);

		JPanel painel = new JPanel();
		painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
		painel.setBorder(new EmptyBorder(20, 20, 20, 20));
		painel.setBackground(Color.WHITE);

		JLabel titulo = new JLabel("Pagamento via PIX");
		titulo.setFont(new Font("Arial", Font.BOLD, 18));
		titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

		JLabel valor = new JLabel("Valor total: R$ " + String.format("%.2f", totalGeral));
		valor.setFont(new Font("Arial", Font.PLAIN, 14));
		valor.setAlignmentX(Component.CENTER_ALIGNMENT);

		JLabel instrucao = new JLabel("Escaneie o QR Code abaixo:");
		instrucao.setFont(new Font("Arial", Font.PLAIN, 13));
		instrucao.setAlignmentX(Component.CENTER_ALIGNMENT);

		JPanel qrCode = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				Graphics2D g2 = (Graphics2D) g;
				int size = 200;
				int x = (getWidth() - size) / 2;
				int y = 10;

				g2.setColor(Color.WHITE);
				g2.fillRect(x, y, size, size);
				g2.setColor(Color.BLACK);
				g2.drawRect(x, y, size, size);

				int cell = size / 10;
				int[][] pattern = {
					{1,1,1,1,1,1,1,0,1,0},
					{1,0,0,0,0,0,1,0,0,1},
					{1,0,1,1,1,0,1,0,1,0},
					{1,0,1,1,1,0,1,0,0,1},
					{1,0,1,1,1,0,1,0,1,1},
					{1,0,0,0,0,0,1,0,0,0},
					{1,1,1,1,1,1,1,0,1,0},
					{0,0,0,0,0,0,0,0,1,1},
					{1,0,1,1,0,1,1,1,0,1},
					{0,1,0,0,1,0,0,1,1,0}
				};

				for (int row = 0; row < 10; row++) {
					for (int col = 0; col < 10; col++) {
						if (pattern[row][col] == 1) {
							g2.fillRect(x + col * cell, y + row * cell, cell, cell);
						}
					}
				}

				g2.setColor(new Color(0, 180, 0));
				g2.setFont(new Font("Arial", Font.BOLD, 11));
				g2.drawString("PIX CINEMA", x + 40, y + size + 20);
			}
		};
		qrCode.setPreferredSize(new Dimension(300, 240));
		qrCode.setMaximumSize(new Dimension(300, 240));
		qrCode.setAlignmentX(Component.CENTER_ALIGNMENT);
		qrCode.setBackground(Color.WHITE);

		JLabel chave = new JLabel("Chave PIX: cinema@pagamento.com");
		chave.setFont(new Font("Arial", Font.ITALIC, 12));
		chave.setForeground(Color.GRAY);
		chave.setAlignmentX(Component.CENTER_ALIGNMENT);

		boolean[] confirmado = {false};

		JButton btnConfirmar = new JButton("Confirmar Pagamento");
		btnConfirmar.setBackground(new Color(40, 167, 69));
		btnConfirmar.setForeground(Color.WHITE);
		btnConfirmar.setFont(new Font("Arial", Font.BOLD, 13));
		btnConfirmar.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnConfirmar.setMaximumSize(new Dimension(220, 40));
		btnConfirmar.addActionListener(e -> {
			confirmado[0] = true;
			janela.dispose();
		});

		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setBackground(new Color(220, 53, 69));
		btnCancelar.setForeground(Color.WHITE);
		btnCancelar.setFont(new Font("Arial", Font.BOLD, 13));
		btnCancelar.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnCancelar.setMaximumSize(new Dimension(220, 40));
		btnCancelar.addActionListener(e -> janela.dispose());

		painel.add(titulo);
		painel.add(Box.createVerticalStrut(8));
		painel.add(valor);
		painel.add(Box.createVerticalStrut(8));
		painel.add(instrucao);
		painel.add(Box.createVerticalStrut(10));
		painel.add(qrCode);
		painel.add(Box.createVerticalStrut(8));
		painel.add(chave);
		painel.add(Box.createVerticalStrut(15));
		painel.add(btnConfirmar);
		painel.add(Box.createVerticalStrut(8));
		painel.add(btnCancelar);

		janela.add(painel, BorderLayout.CENTER);
		janela.setVisible(true);

		return confirmado[0];
	}

	private boolean telaCartao(Ingressos ingresso, float totalGeral) {
		JDialog janela = new JDialog((Frame) null, "Pagamento com Cartão", true);
		janela.setSize(380, 420);
		janela.setLayout(new BorderLayout());
		janela.setLocationRelativeTo(null);

		JPanel painel = new JPanel();
		painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
		painel.setBorder(new EmptyBorder(20, 30, 20, 30));
		painel.setBackground(Color.WHITE);

		String tipo = ingresso.getStatus().contains("Crédito") ? "Crédito" : "Débito";

		JLabel titulo = new JLabel("Cartão de " + tipo);
		titulo.setFont(new Font("Arial", Font.BOLD, 18));
		titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

		JLabel valor = new JLabel("Valor total: R$ " + String.format("%.2f", totalGeral));
		valor.setFont(new Font("Arial", Font.PLAIN, 14));
		valor.setAlignmentX(Component.CENTER_ALIGNMENT);

		JTextField campoNome     = new JTextField();
		JTextField campoNumero   = new JTextField();
		JTextField campoValidade = new JTextField();
		JPasswordField campoCVV  = new JPasswordField();

		campoNome.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
		campoNumero.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
		campoValidade.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
		campoCVV.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));

		boolean[] confirmado = {false};

		JButton btnPagar = new JButton("Pagar");
		btnPagar.setBackground(new Color(40, 167, 69));
		btnPagar.setForeground(Color.WHITE);
		btnPagar.setFont(new Font("Arial", Font.BOLD, 13));
		btnPagar.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnPagar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
		btnPagar.addActionListener(e -> {
			if (campoNome.getText().trim().isEmpty() ||
				campoNumero.getText().trim().isEmpty() ||
				campoValidade.getText().trim().isEmpty() ||
				new String(campoCVV.getPassword()).trim().isEmpty()) {
				JOptionPane.showMessageDialog(janela, "Preencha todos os campos!");
				return;
			}
			confirmado[0] = true;
			janela.dispose();
		});

		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setBackground(new Color(220, 53, 69));
		btnCancelar.setForeground(Color.WHITE);
		btnCancelar.setFont(new Font("Arial", Font.BOLD, 13));
		btnCancelar.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnCancelar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
		btnCancelar.addActionListener(e -> janela.dispose());

		painel.add(titulo);
		painel.add(Box.createVerticalStrut(6));
		painel.add(valor);
		painel.add(Box.createVerticalStrut(16));
		painel.add(new JLabel("Nome no cartão:"));
		painel.add(Box.createVerticalStrut(4));
		painel.add(campoNome);
		painel.add(Box.createVerticalStrut(10));
		painel.add(new JLabel("Número do cartão:"));
		painel.add(Box.createVerticalStrut(4));
		painel.add(campoNumero);
		painel.add(Box.createVerticalStrut(10));
		painel.add(new JLabel("Validade (MM/AA):"));
		painel.add(Box.createVerticalStrut(4));
		painel.add(campoValidade);
		painel.add(Box.createVerticalStrut(10));
		painel.add(new JLabel("CVV:"));
		painel.add(Box.createVerticalStrut(4));
		painel.add(campoCVV);
		painel.add(Box.createVerticalStrut(20));
		painel.add(btnPagar);
		painel.add(Box.createVerticalStrut(8));
		painel.add(btnCancelar);

		janela.add(painel, BorderLayout.CENTER);
		janela.setVisible(true);

		return confirmado[0];
	}

	private void chamarTelaAssentos(int codigoSessao, int quantidade) {
		JDialog janela = new JDialog((Frame) null, "Selecione seu Assento", true);
		janela.setSize(450, 430);
		janela.setLayout(new BorderLayout());
		janela.setLocationRelativeTo(null);

		JLabel lblTela = new JLabel("=== TELA DO CINEMA ===", SwingConstants.CENTER);
		lblTela.setFont(new Font("Arial", Font.BOLD, 16));
		lblTela.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
		janela.add(lblTela, BorderLayout.NORTH);

		JLabel lblInfo = new JLabel("Selecione " + quantidade + " assento(s) — 0 selecionado(s)", SwingConstants.CENTER);
		lblInfo.setFont(new Font("Arial", Font.PLAIN, 13));
		lblInfo.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

		JPanel painelTopo = new JPanel(new BorderLayout());
		painelTopo.add(lblTela, BorderLayout.NORTH);
		painelTopo.add(lblInfo, BorderLayout.SOUTH);
		janela.add(painelTopo, BorderLayout.NORTH);

		JPanel painelAssentos = new JPanel(new GridLayout(4, 5, 10, 10));
		painelAssentos.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

		String[] fileiras = {"A", "B", "C", "D"};
		List<String> selecionados = new ArrayList<>();

		for (String fileira : fileiras) {
			for (int i = 1; i <= 5; i++) {
				String nomeAssento = fileira + i;

				JButton botaoAssento = new JButton(nomeAssento);
				botaoAssento.setOpaque(true);
				botaoAssento.setBorderPainted(false);
				botaoAssento.setContentAreaFilled(true);

				boolean estaOcupado = ingressoDAO.isAssentoOcupado(nomeAssento, codigoSessao);

				if (estaOcupado) {
					botaoAssento.setBackground(new Color(220, 53, 69));
					botaoAssento.setForeground(Color.WHITE);
					botaoAssento.setEnabled(false);
				} else {
					botaoAssento.setBackground(new Color(40, 167, 69));
					botaoAssento.setForeground(Color.WHITE);

					botaoAssento.addActionListener(e -> {
						if (selecionados.contains(nomeAssento)) {
							selecionados.remove(nomeAssento);
							botaoAssento.setBackground(new Color(40, 167, 69));
						} else {
							if (selecionados.size() < quantidade) {
								selecionados.add(nomeAssento);
								botaoAssento.setBackground(new Color(255, 165, 0));
							} else {
								JOptionPane.showMessageDialog(janela, "Você já selecionou " + quantidade + " assento(s)!");
							}
						}
						lblInfo.setText("Selecione " + quantidade + " assento(s) — " + selecionados.size() + " selecionado(s)");

						if (selecionados.size() == quantidade) {
							assentosSelecionados.clear();
							assentosSelecionados.addAll(selecionados);
							janela.dispose();
						}
					});
				}

				painelAssentos.add(botaoAssento);
			}
		}

		JPanel painelRodape = new JPanel(new FlowLayout());
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setBackground(new Color(220, 53, 69));
		btnCancelar.setForeground(Color.WHITE);
		btnCancelar.addActionListener(e -> janela.dispose());
		painelRodape.add(btnCancelar);

		janela.add(painelAssentos, BorderLayout.CENTER);
		janela.add(painelRodape, BorderLayout.SOUTH);
		janela.setVisible(true);
	}
}
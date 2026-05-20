package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import src.Fidelidade;
import src.Cliente;

public class FidelidadeDAO {

	public void cadastrarFidelidade(Fidelidade fidelidade) {
		String sql = "INSERT INTO fidelidade VALUES (?, ?, ?, ?)";

		try {
			Connection conn = Conexao.conectar();
			PreparedStatement stmt = conn.prepareStatement(sql);

			stmt.setString(1, fidelidade.getNumero());
			stmt.setInt(2, fidelidade.getPontos());
			stmt.setString(3, fidelidade.getNivel());
			stmt.setInt(4, fidelidade.getCliente().getCodigo());

			stmt.execute();
			stmt.close();

			System.out.println("Fidelidade salva!");

		} catch (Exception erro) {
			System.out.println("Erro FidelidadeDAO: " + erro.getMessage());
		}
	}

	public Fidelidade buscarPorCPF(String cpf) {
		String sql = "SELECT f.* FROM fidelidade f "
				   + "JOIN cliente c ON f.codigo_cliente = c.codigo "
				   + "WHERE c.cpf = ?";

		try {
			Connection conn = Conexao.conectar();
			PreparedStatement stmt = conn.prepareStatement(sql);
			stmt.setString(1, cpf);

			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				Fidelidade fidelidade = new Fidelidade();
				fidelidade.setNumero(rs.getString("numero"));
				fidelidade.setPontos(rs.getInt("pontos"));
				fidelidade.setNivel(rs.getString("nivel"));

				Cliente cliente = new Cliente();
				cliente.setCodigo(rs.getInt("codigo_cliente"));
				fidelidade.setCliente(cliente);

				rs.close();
				stmt.close();
				return fidelidade;
			}

			rs.close();
			stmt.close();

		} catch (Exception erro) {
			System.out.println("Erro FidelidadeDAO: " + erro.getMessage());
		}

		return null;
	}

	public void adicionarPonto(String cpf) {
		String sql = "UPDATE fidelidade f "
				   + "JOIN cliente c ON f.codigo_cliente = c.codigo "
				   + "SET f.pontos = f.pontos + 1 "
				   + "WHERE c.cpf = ?";

		try {
			Connection conn = Conexao.conectar();
			PreparedStatement stmt = conn.prepareStatement(sql);
			stmt.setString(1, cpf);
			stmt.execute();
			stmt.close();

			System.out.println("Ponto adicionado!");

		} catch (Exception erro) {
			System.out.println("Erro FidelidadeDAO: " + erro.getMessage());
		}
	}

	public void resgatarIngresso(String cpf) {
		String sql = "UPDATE fidelidade f "
				   + "JOIN cliente c ON f.codigo_cliente = c.codigo "
				   + "SET f.pontos = f.pontos - 10 "
				   + "WHERE c.cpf = ?";

		try {
			Connection conn = Conexao.conectar();
			PreparedStatement stmt = conn.prepareStatement(sql);
			stmt.setString(1, cpf);
			stmt.execute();
			stmt.close();

			System.out.println("Ingresso resgatado!");

		} catch (Exception erro) {
			System.out.println("Erro FidelidadeDAO: " + erro.getMessage());
		}
	}

	public void criarFidelidade(String cpf, int codigoCliente) {
		String numero = "FID-" + cpf.replaceAll("[^0-9]", "");
		String sql = "INSERT INTO fidelidade (numero, pontos, nivel, codigo_cliente) VALUES (?, 0, '', ?)";

		try {
			Connection conn = Conexao.conectar();
			PreparedStatement stmt = conn.prepareStatement(sql);
			stmt.setString(1, numero);
			stmt.setInt(2, codigoCliente);
			stmt.execute();
			stmt.close();

			System.out.println("Cadastro fidelidade criado!");

		} catch (Exception erro) {
			System.out.println("Erro FidelidadeDAO: " + erro.getMessage());
		}
	}
}
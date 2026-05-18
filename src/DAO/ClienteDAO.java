package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import src.Cliente;

public class ClienteDAO {
	
	public void cadastrarCliente(
			Cliente cliente
	) {

		String sql =
		"INSERT INTO cliente VALUES (?, ?, ?, ?)";

		try {

			Connection conn =
			Conexao.conectar();

			PreparedStatement stmt =
			conn.prepareStatement(sql);

			stmt.setInt(
					1,
					cliente.getCodigo()
			);

			stmt.setString(
					2,
					cliente.getNome()
			);

			stmt.setString(
					3,
					cliente.getCPF()
			);

			stmt.setDate(
					4,
					java.sql.Date.valueOf(
						cliente.getDtNascimento()
					)
			);

			stmt.execute();

			stmt.close();

			System.out.println(
				"Cliente salvo!"
			);

		} catch (Exception erro) {

			System.out.println(
				"Erro ClienteDAO: "
				+ erro.getMessage()
			);

		}

	}

}

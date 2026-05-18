package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import src.Salas;

public class SalaDAO {
	
	public void cadastrarSala(
			Salas sala
	) {

		String sql =
		"INSERT INTO salas VALUES (?, ?, ?)";

		try {

			Connection conn =
			Conexao.conectar();

			PreparedStatement stmt =
			conn.prepareStatement(sql);

			stmt.setInt(
					1,
					sala.getNumero()
			);

			stmt.setInt(
					2,
					sala.getCapacidade()
			);

			stmt.setString(
					3,
					sala.getRecursos()
			);

			stmt.execute();

			stmt.close();

			System.out.println(
				"Sala salva!"
			);

		} catch (Exception erro) {

			System.out.println(
				"Erro SalaDAO: "
				+ erro.getMessage()
			);

		}

	}


}

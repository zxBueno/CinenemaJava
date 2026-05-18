package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import src.Filme;

public class FilmeDAO {
	
	public void cadastrarFilme(
			Filme filme
	) {

		String sql =
		"INSERT INTO filme VALUES (?, ?, ?, ?, ?)";

		try {

			Connection conn =
			Conexao.conectar();

			PreparedStatement stmt =
			conn.prepareStatement(sql);

			stmt.setInt(
					1,
					filme.getCodigo()
			);

			stmt.setString(
					2,
					filme.getTitulo()
			);

			stmt.setString(
					3,
					filme.getGenero()
			);

			stmt.setFloat(
					4,
					filme.getDuracao()
			);

			stmt.setInt(
					5,
					filme.getClassificacaoIndicativa()
			);

			stmt.execute();

			stmt.close();

			System.out.println(
				"Filme salvo!"
			);

		} catch (Exception erro) {

			System.out.println(
				"Erro FilmeDAO: "
				+ erro.getMessage()
			);

		}

	}


}

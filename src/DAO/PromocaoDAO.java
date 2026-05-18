package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import src.Promocoes;

public class PromocaoDAO {
	
	public void cadastrarPromocao(
			Promocoes promocao
	) {

		String sql =
		"INSERT INTO promocoes VALUES (?, ?, ?, ?, ?, ?)";

		try {

			Connection conn =
			Conexao.conectar();

			PreparedStatement stmt =
			conn.prepareStatement(sql);

			stmt.setInt(
					1,
					promocao.getCodigo()
			);

			stmt.setString(
					2,
					promocao.getDescricao()
			);

			stmt.setFloat(
					3,
					promocao.getPercentualDesconto()
			);

			stmt.setDate(
					4,
					new java.sql.Date(
						promocao.getDataInicio().getTime()
					)
			);

			stmt.setDate(
					5,
					new java.sql.Date(
						promocao.getDataFim().getTime()
					)
			);

			stmt.setString(
					6,
					promocao.getRegrasAplicacao()
			);

			stmt.execute();

			stmt.close();

			System.out.println(
				"Promoção salva!"
			);

		} catch (Exception erro) {

			System.out.println(
				"Erro PromocaoDAO: "
				+ erro.getMessage()
			);

		}

	}


}

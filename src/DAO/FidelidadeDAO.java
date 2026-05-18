package DAO;


import java.sql.Connection;
import java.sql.PreparedStatement;

import src.Fidelidade;

public class FidelidadeDAO {
		public void cadastrarFidelidade(
				Fidelidade fidelidade
		) {

			String sql =
			"INSERT INTO fidelidade VALUES (?, ?, ?, ?)";

			try {

				Connection conn =
				Conexao.conectar();

				PreparedStatement stmt =
				conn.prepareStatement(sql);

				stmt.setString(
						1,
						fidelidade.getNumero()
				);

				stmt.setInt(
						2,
						fidelidade.getPontos()
				);

				stmt.setString(
						3,
						fidelidade.getNivel()
				);

				stmt.setInt(
						4,
						fidelidade.getCliente().getCodigo()
				);

				stmt.execute();

				stmt.close();

				System.out.println(
					"Fidelidade salva!"
				);

			} catch (Exception erro) {

				System.out.println(
					"Erro FidelidadeDAO: "
					+ erro.getMessage()
				);

			}

		}
	

}


package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import src.Ingressos;

public class IngressoDAO {
	
	public void venderIngresso(
			Ingressos ingresso
	) {

		String sql =
		"INSERT INTO ingressos VALUES (?, ?, ?, ?, ?, ?, ?)";

		try {

			Connection conn =
			Conexao.conectar();

			PreparedStatement stmt =
			conn.prepareStatement(sql);

			stmt.setInt(
					1,
					ingresso.getCodigo()
			);

			stmt.setString(
					2,
					ingresso.getAssento()
			);

			stmt.setFloat(
					3,
					ingresso.getValor()
			);

			stmt.setDate(
					4,
					new java.sql.Date(
						ingresso.getDataCompra().getTime()
					)
			);

			stmt.setString(
					5,
					ingresso.getStatus()
			);

			stmt.setInt(
					6,
					ingresso.getCliente().getCodigo()
			);

			stmt.setInt(
					7,
					ingresso.getSessao().getCodigo()
			);

			stmt.execute();

			stmt.close();

			System.out.println(
				"Ingresso salvo!"
			);

		} catch (Exception erro) {

			System.out.println(
				"Erro IngressoDAO: "
				+ erro.getMessage()
			);

		}

	}

}

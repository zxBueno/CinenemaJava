package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import src.Ingressos;

public class IngressoDAO {

	public void venderIngresso(Ingressos ingresso) {

		String sql = "INSERT INTO ingressos VALUES (?, ?, ?, ?, ?, ?, ?)";

		try {
			Connection conn = Conexao.conectar();
			PreparedStatement stmt = conn.prepareStatement(sql);

			stmt.setInt(1, ingresso.getCodigo());
			stmt.setString(2, ingresso.getAssento());
			stmt.setFloat(3, ingresso.getValor());
			stmt.setDate(4, new java.sql.Date(ingresso.getDataCompra().getTime()));
			stmt.setString(5, ingresso.getStatus());
			stmt.setInt(6, ingresso.getCliente().getCodigo());
			stmt.setInt(7, ingresso.getSessao().getCodigo());

			stmt.execute();
			stmt.close();

			System.out.println("Ingresso salvo!");

		} catch (Exception erro) {
			erro.printStackTrace();
		}
	}

	public boolean isAssentoOcupado(String assento, int codigoSessao) {
		String sql = "SELECT COUNT(*) FROM ingressos WHERE assento = ? AND codigo_sessao = ?";

		try {
			Connection conn = Conexao.conectar();
			PreparedStatement stmt = conn.prepareStatement(sql);

			stmt.setString(1, assento);
			stmt.setInt(2, codigoSessao);

			ResultSet rs = stmt.executeQuery();

			if (rs.next()) {
				int total = rs.getInt(1);
				rs.close();
				stmt.close();
				return total > 0;
			}

			rs.close();
			stmt.close();

		} catch (Exception erro) {
			erro.printStackTrace();
		}

		return false;
	}
}
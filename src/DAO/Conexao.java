package DAO;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {
	
	// Método conectar
	public static Connection conectar() {

		// Variável conexão
		Connection conn = null;

		try {

			// Caminho do banco
			String url =
			"jdbc:mysql://localhost:3306/cinema";

			// Usuário do MySQL
			String usuario = "root";

			// Senha do MySQL
			String senha = "110426";

			// Realiza conexão
			conn =
			DriverManager.getConnection(
					url,
					usuario,
					senha
			);

			System.out.println(
				"Conectado ao banco!"
			);

		} catch (Exception erro) {

			System.out.println(
				"Erro conexão: "
				+ erro.getMessage()
			);

		}

		return conn;

	} // Fim conectar

	
}

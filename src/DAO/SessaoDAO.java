package DAO;

import src.Sessao;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class SessaoDAO {
			public void cadastrarSessao(
					Sessao sessao
					) {

						String sql =
						"INSERT INTO sessao VALUES (?, ?, ?)";

						try {

							Connection conn =
							Conexao.conectar();

							PreparedStatement stmt =
							conn.prepareStatement(sql);

							stmt.setString(
									1,
									sessao.getHorario()
							);

							stmt.setInt(
									2,
									sessao.getFilme().getCodigo()
							);

							stmt.setInt(
									3,
									sessao.getSala().getNumero()
							);

							stmt.execute();

							stmt.close();

							System.out.println(
								"Sessão salva!"
							);

						} catch (Exception erro) {

							System.out.println(
								"Erro SessaoDAO: "
								+ erro.getMessage()
							);

						}

					}


	}



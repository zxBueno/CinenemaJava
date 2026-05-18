package src;

public class Sessao {
	// ATRIBUTOS
	private int codigo;
	private Filme  filme;
	private Salas  sala;
	private String horario;
	
	//1º MAXIMA DO 0.0 = ENCAPSULAMENTO
	public Sessao() {
		setCodigo(0);
		setFilme(null);
		setSala(null);
		setHorario("");
	}//fim dp encapsulamento
	
	//2º MAXIMA DO 0.0 = SOBRECARGA
	public Sessao(int codigo, Filme filme, Salas sala, String horario ) {
		setCodigo(codigo);
		setFilme(filme);
		setSala(sala);
		setHorario(horario);
	}//fim do sobrecarga
	
	//METODOS MODIFICADORES
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}//FIM DO SET CODIGO
	public int getCodigo() {
		return this.codigo;
	}//FIM DO GET CODIGO
	
	public Filme getFilme() {
		return this.filme;
	}//fim do get filme
	public void setFilme(Filme filme) {
		this.filme = filme;
	}//fim do set filme

	public Salas getSala() {
		return this.sala;
	}//fim do get sala
	public void setSala(Salas sala) {
		this.sala = sala;
	}//fim do set Sala

	public String getHorario() {
		return this.horario;
	}//fim do get horario
	public void setHorario(String horario) {
		this.horario = horario;
	}//fim do set horario
	
	
	//IMPRIMIR 
	public String imprimir() {
		return "\nFilme: " 		+ getFilme().getTitulo() +
				"\nSala: "		+ getSala().getNumero()	 +
				"\nHorário: "	+ getHorario();
	}//fim do imprimir 

}//fim da classe
	


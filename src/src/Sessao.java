package src;

public class Sessao {
	// ATRIBUTOS
	private Filme  filme;
	private Salas  sala;
	private String horario;
	
	//1º MAXIMA DO 0.0 = ENCAPSULAMENTO
	public Sessao() {
		setFilme(null);
		setSala(null);
		setHorario("");
	}//fim dp encapsulamento
	
	//2º MAXIMA DO 0.0 = SOBRECARGA
	public Sessao(Filme filme, Salas sala, String horario ) {
		setFilme(filme);
		setSala(sala);
		setHorario(horario);
	}//fim do sobrecarga
	
	//METODOS MODIFICADORES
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
	


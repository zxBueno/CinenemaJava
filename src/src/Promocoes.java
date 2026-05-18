package src;
import java.util.*;

public class Promocoes {
	// ATRIBUTOS
	private int codigo;
	private String descricao;
	private Float percentualDesconto;
	private Date dataInicio;
	private Date dataFim;
	private String regrasAplicacao;
	
	//1º MAXIMA DO 0.0 = ENCAPSULAMENTO
	public Promocoes() {
		setDescricao("");
		setPercentualDesconto(0f);
		setDataInicio(new Date());
		setDataFim(new Date());
		setRegrasAplicacao("");
	}
	
	//2º MÁXIMA DO 0.0 = SOBRECARGA
	public Promocoes(String descricao, Float percentualDesconto, Date dataInicio, Date dataFim, String regrasAplicacao) {
		setDescricao(descricao);
		setPercentualDesconto(percentualDesconto);
		setDataInicio(dataInicio);
		setDataFim(dataFim);
		setRegrasAplicacao(regrasAplicacao);		
	}

	//METODOS MODIFICADORES
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}//FIM DO SET CODIGO
	public int getCodigo() {
		return this.codigo;
	}//FIM DO GET CODIGO
	
	public String getDescricao() {
		return descricao;
	}//Fim do get Descricao
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}//Fim do set Descricao

	public Float getPercentualDesconto() {
		return percentualDesconto;
	}//Fim do get percentualDesconto
	public void setPercentualDesconto(Float percentualDesconto) {
		this.percentualDesconto = percentualDesconto;
	}//Fim do set percentualDesconto

	public Date getDataInicio() {
		return dataInicio;
	}//Fim do get dataInicio
	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}//Fim do set dataInicio

	public Date getDataFim() {
		return dataFim;
	}// fim do get dataFim
	public void setDataFim(Date dataFim) {
		this.dataFim = dataFim;
	}//Fim do set dataFim

	public String getRegrasAplicacao() {
		return regrasAplicacao;
	}//Fim do get regrasaplicacao
	public void setRegrasAplicacao(String regrasAplicacao) {
		this.regrasAplicacao = regrasAplicacao;
	}//Fim do set regrasAplicacao
	
	
	//IMPRIMIR 
	public String imprimir() {

		return
		"\nDescrição: " + getDescricao() +
		"\nDesconto: " + getPercentualDesconto() + "%" +
		"\nData Início: " + getDataInicio() +
		"\nData Fim: " + getDataFim() +
		"\nRegras: " + getRegrasAplicacao();
	}//FIM DO IMPRIMIR 
	

}//FIM DA CLASSE

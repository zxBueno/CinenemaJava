package src;
import java.util.*;


public class Ingressos {
	// ATRIBUTOS
	private int codigo;
	private Cliente cliente;
	private Sessao sessao;
	private Promocoes promocao;
	
	private String assento;
	private float valor;
	private Date dataCompra;
	private String status;
	
	// 1° MÁXIMA DO 0.0 = ENCAPSULAMENTO
		public Ingressos() {
			setCodigo(0);
			setCliente(null);
			setSessao(null);
			setPromocao(null);

			setAssento("");
			setValor(0);
			setDataCompra(new Date());
			setStatus("");
		}

		// 2° MÁXIMA DO 0.0 = SOBRECARGA
		public Ingressos(
				int codigo,
				Cliente cliente,
				Sessao sessao,
				Promocoes promocao,
				String assento,
				float valor,
				Date dataCompra,
				String status
		) {
			setCodigo(codigo);
			setCliente(cliente);
			setSessao(sessao);
			setPromocao(promocao);

			setAssento(assento);
			setValor(valor);
			setDataCompra(dataCompra);
			setStatus(status);
		}

		// Métodos modificadores
		public void setCodigo(int codigo) {
			this.codigo = codigo;
		}//FIM DO SET CODIGO
		public int getCodigo() {
			return this.codigo;
		}//FIM DO GET CODIGO
		
		public void setCliente(Cliente cliente) {
			this.cliente = cliente;
		}//fim do set cliente
		public Cliente getCliente() {
			return this.cliente;
		}//Fim do set getCliente

		public void setSessao(Sessao sessao) {
			this.sessao = sessao;
		}//Fim do set Sessao
		public Sessao getSessao() {
			return this.sessao;
		}//Fim do getSessao

		public void setPromocao(Promocoes promocao) {
			this.promocao = promocao;
		}//fim do set Promocao
		public Promocoes getPromocao() {
			return this.promocao;
		}//fim do get promocao

		public void setAssento(String assento) {
			this.assento = assento;
		}//fim do get

		public String getAssento() {
			return this.assento;
		}

		public void setValor(float valor) {
			this.valor = valor;
		}

		public float getValor() {
			return this.valor;
		}

		public void setDataCompra(Date dataCompra) {
			this.dataCompra = dataCompra;
		}

		public Date getDataCompra() {
			return this.dataCompra;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public String getStatus() {
			return this.status;
		}

		// IMPRIMIR

		public String imprimir() {

			return
			"\n===== INGRESSO =====" +
			"\nCliente: " 	+ 	getCliente().getNome() 			   	+
			"\nCPF: " 		+ 	getCliente().getCPF() 				+
			"\nFilme: " 	+ 	getSessao().getFilme().getTitulo() 	+
			"\nSala: " 		+	getSessao().getSala().getNumero() 	+
			"\nHorário: " 	+	getSessao().getHorario() 			+
			"\nAssento: " 	+ 	getAssento() 						+
			"\nValor: R$ " 	+ 	getValor() 							+
			"\nStatus: " 	+ 	getStatus();
		}

	} // Fim da classe



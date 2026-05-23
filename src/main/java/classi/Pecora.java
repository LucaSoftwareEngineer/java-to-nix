package classi;

public class Pecora {

	private String nome;
	private Integer eta;

	public Pecora(String nome, Integer eta) {
		this.nome = nome;
		this.eta = eta;
	}

	public String getNome() {
		return this.nome;
	}

	public Integer getEta() {
		return this.eta;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public void setEta(Integer eta) {
		this.eta = eta;
	}
}

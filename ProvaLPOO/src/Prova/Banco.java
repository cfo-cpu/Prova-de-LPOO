package Prova;

public class Banco {
	private int numAgencia;
	private String nomeAgencia;
	
	public Banco(int numAgencia, String nomeAgencia) {
		this.numAgencia = numAgencia;
		this.nomeAgencia = nomeAgencia;
	}
	
	public int getNumAgencia() {
		return numAgencia;
	}
	public void setNumAgencia(int numAgencia) {
		this.numAgencia = numAgencia;
	}
	public String getNomeAgencia() {
		return nomeAgencia;
	}
	public void setNomeAgencia(String NomeAgencia) {
		this.nomeAgencia = nomeAgencia;
	}

}

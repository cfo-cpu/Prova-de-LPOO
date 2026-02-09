package Prova;

public class Poupanca extends Conta {
	private double juros;
	
	public Poupanca(int numero, Banco banco, Cliente cliente, double juros) {
		super(numero, banco, cliente);
		this.juros = juros;
	}
	
	public void renderJuros() {
		saldo += saldo*juros;
	}

}

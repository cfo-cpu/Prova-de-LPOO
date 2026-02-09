package Prova;

public class Conta {
	protected int numero;
	protected Banco banco;
	protected Cliente cliente;
	protected double saldo;
	
	public Conta(int numero, Banco banco, Cliente cliente) {
		this.numero = numero;
		this.banco = banco;
		this.cliente = cliente;
		this.saldo = 0;
	}
	
	public void depositar(double valor) {
		saldo += valor;
	}
	public Banco getBanco() {
		return banco;
	}
	public Cliente getCliente() {
		return cliente;
	}
	public double getSaldo() {
		return saldo;
	}

}

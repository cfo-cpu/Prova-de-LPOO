package Prova;

import java.util.Scanner;
import java.util.ArrayList;

public class Teste {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		ArrayList<Conta> contas = new ArrayList<>();
		
		int opcao;
		
		 do {
	            System.out.println("\n1 - Cadastrar Conta/Poupança");
	            System.out.println("2 - Depositar (CPF)");
	            System.out.println("3 - Render Juros (CPF)");
	            System.out.println("4 - Consultar Agência (CPF)");
	            System.out.println("5 - Alterar Agência (Nome)");
	            System.out.println("0 - Sair");
	            opcao = sc.nextInt();
	            sc.nextLine();

	            switch (opcao) {
	                case 1:
	                    System.out.print("Conta ou Poupança (C/P): ");
	                    String tipo = sc.nextLine();

	                    System.out.print("Nome cliente: ");
	                    String nome = sc.nextLine();
	                    System.out.print("CPF: ");
	                    String cpf = sc.nextLine();

	                    System.out.print("Número conta: ");
	                    int numConta = sc.nextInt();
	                    System.out.print("Número agência: ");
	                    int numAg = sc.nextInt();
	                    sc.nextLine();
	                    System.out.print("Nome agência: ");
	                    String nomeAg = sc.nextLine();

	                    Cliente cliente = new Cliente(nome, cpf);
	                    Banco banco = new Banco(numAg, nomeAg);

	                    if (tipo.equalsIgnoreCase("P")) {
	                        System.out.print("Juros (ex: 0.05): ");
	                        double juros = sc.nextDouble();
	                        contas.add(new Poupanca(numConta, banco, cliente, juros));
	                    } else {
	                        contas.add(new Conta(numConta, banco, cliente));
	                    }
	                    break;

	                case 2:
	                    System.out.print("CPF: ");
	                    cpf = sc.nextLine();
	                    for (Conta c : contas) {
	                        if (c.getCliente().getCpf().equals(cpf)) {
	                            System.out.print("Valor depósito: ");
	                            double valor = sc.nextDouble();
	                            c.depositar(valor);
	                        }
	                    }
	                    break;

	                case 3:
	                    System.out.print("CPF: ");
	                    cpf = sc.nextLine();
	                    for (Conta c : contas) {
	                        if (c.getCliente().getCpf().equals(cpf) && c instanceof Poupanca) {
	                            ((Poupanca) c).renderJuros();
	                        }
	                    }
	                    break;

	                case 4:
	                    System.out.print("CPF: ");
	                    cpf = sc.nextLine();
	                    for (Conta c : contas) {
	                        if (c.getCliente().getCpf().equals(cpf)) {
	                            System.out.println("Cliente: " + c.getCliente().getNome());
	                            System.out.println("Agência: " + c.getBanco().getNomeAgencia());
	                        }
	                    }
	                    break;

	                case 5:
	                    System.out.print("Nome cliente: ");
	                    nome = sc.nextLine();
	                    for (Conta c : contas) {
	                        if (c.getCliente().getNome().equalsIgnoreCase(nome)) {
	                            System.out.print("Novo número agência: ");
	                            c.getBanco().setNumAgencia(sc.nextInt());
	                            sc.nextLine();
	                            System.out.print("Novo nome agência: ");
	                            c.getBanco().setNomeAgencia(sc.nextLine());
	                        }
	                    }
	                    break;
	            }
	        }
		 while (opcao != 0);
	    }

	}



package trabalho;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
		//Implementação do scanner e instancia de um objeto da classe cofrinho.
		Scanner input = new Scanner(System.in);
		Cofrinho cofrinho = new Cofrinho();

		int opcao;
		
		//Menu principal para escolha das opções conforme modelo do trabalho solicitado.
		System.out.println("\n===== COFRINHO =====");
		System.out.println("1 - Adicionar moeda");
		System.out.println("2 - Remover moeda");
		System.out.println("3 - Listar moedas");
		System.out.println("4 - Calcular total convertido para real");
		System.out.println("0 - Sair");
		opcao = input.nextInt();
		
		//Início do loop para escolha de opções e retorno ao menu.
		while (opcao != 0) {
			
			//Opções selecionadas por meio do comando switch.
			switch (opcao) {

			case 1:

				System.out.println("Escolha a moeda para ADICIONAR:");
				System.out.println("1 - Real");
				System.out.println("2 - Dólar");
				System.out.println("3 - Euro");

				int tipo = input.nextInt();

				Moeda moeda = null;

				if (tipo == 1) {
					System.out.println("Digite o valor:");
					double valor = input.nextDouble();
					moeda = new Real(valor);

				} else if (tipo == 2) {
					System.out.println("Digite o valor:");
					double valor = input.nextDouble();
					moeda = new Dolar(valor);

				} else if (tipo == 3) {
					System.out.println("Digite o valor:");
					double valor = input.nextDouble();
					moeda = new Euro(valor);

				} else {
					System.out.println("Tipo inválido!");
					break;
				}

				cofrinho.adicionar(moeda);
				System.out.println("Moeda adicionada com sucesso!");
				break;

			case 2:

				System.out.println("\nEscolha a moeda para REMOVER:");
				System.out.println("1 - Real");
				System.out.println("2 - Dólar");
				System.out.println("3 - Euro ");

				int tipoRemover = input.nextInt();

				Moeda moedaParaRemover = null;

				if (tipoRemover == 1) {
					System.out.print("Digite o valor: ");
					double valorRemover = input.nextDouble();
					moedaParaRemover = new Real(valorRemover);

				} else if (tipoRemover == 2) {
					System.out.print("Digite o valor: ");
					double valorRemover = input.nextDouble();
					moedaParaRemover = new Dolar(valorRemover);

				} else if (tipoRemover == 3) {
					System.out.print("Digite o valor: ");
					double valorRemover = input.nextDouble();
					moedaParaRemover = new Euro(valorRemover);

				} else {
					System.out.println("Tipo inválido!");
					break;
				}

				cofrinho.remover(moedaParaRemover);
				break;

			case 3:

				System.out.println("\nMoedas no cofrinho:");
				cofrinho.listagemMoedas();
				break;

			case 4:
				System.out.println("Total em R$ " + String.format("%.2f", cofrinho.totalConvertido()));
				break;

			}
			
			//Retorno ao menu principal sempre que terminar um bloco de comandos.
			System.out.println("\n===== COFRINHO =====");
			System.out.println("1 - Adicionar moeda");
			System.out.println("2 - Remover moeda");
			System.out.println("3 - Listar moedas");
			System.out.println("4 - Calcular total convertido para real");
			System.out.println("0 - Sair");
			opcao = input.nextInt();
			if (opcao == 0) {
				System.out.println("Programa encerrado...");

			}

		}
		
		//Como boa prática, feito o close do scanner já que não seria mais utilizado.
		input.close();

	}

}

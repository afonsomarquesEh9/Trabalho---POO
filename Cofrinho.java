package trabalho;

import java.util.ArrayList;

public class Cofrinho {
	
	//Array list para guardar as moedas.
	private ArrayList<Moeda> listaMoedas = new ArrayList<Moeda>();
	
	//Comando para adicionar as moedas com seus respectivos valores.
	public void adicionar(Moeda moeda) {

		listaMoedas.add(moeda);
	}
	
	//Comando para remover moedas utilizado o equals, e um comando para retornar uma mensagem caso a moeda não seja encontrada.
	public void remover(Moeda moeda) {
		boolean encontrada = false;

		for (Moeda m : listaMoedas) {
			if (m.getClass().equals(moeda.getClass()) && m.getValor() == moeda.getValor()) {
				listaMoedas.remove(m);
				System.out.println("Moeda removida: " + moeda);
				encontrada = true;
				break;
			}
		}

		if (!encontrada) {
			System.out.println("Moeda não encontrada no cofrinho.");
		}
	}
	
	//Comando para listar moedas.
	public void listagemMoedas() {

		for (Moeda moeda : listaMoedas) {

			System.out.println(moeda);
		}
	}
	
	//Comando para listar o total convertido.
	public double totalConvertido() {

		double total = 0;

		for (Moeda moeda : listaMoedas) {

			total += moeda.converter();

		}

		return total;

	}

}

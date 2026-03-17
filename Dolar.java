package trabalho;

public class Dolar extends Moeda {
	
	
	//Classe dólar herdando atributos e métodos da super classe moeda.
	public Dolar(double valor) {
		super(valor);

	}

	@Override
	public String info() {

		return "Dolar";

	}

	@Override
	public double converter() {

		return valor * 5.38;

	}

}

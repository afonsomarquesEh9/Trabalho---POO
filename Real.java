package trabalho;

public class Real extends Moeda {
	
	
	//Classe Real herdando atributos e métodos da super classe moeda.
	public Real(double valor) {
		super(valor);

	}

	@Override
	public String info() {

		return "Real";

	}

	@Override
	public double converter() {

		return valor;

	}

}

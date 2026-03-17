package trabalho;

public class Euro extends Moeda {

	
	//Classe Euro herdando atributos e métodos da super classe moeda.
	public Euro(double valor) {
		super(valor);
	}

	@Override
	public String info() {
		return "Euro";
	}

	@Override
	public double converter() {
		return this.valor * 6.23;

	}
}

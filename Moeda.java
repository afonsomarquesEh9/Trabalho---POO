package trabalho;

public abstract class Moeda {
	
	//Classe moedas abstrata conforme o solicitado, servindo como molde para as classes Dolar,Euro e Real.
	double valor;

	public Moeda(double valor) {
		this.valor = valor;
	}

	public abstract String info();

	public abstract double converter();

	@Override
	public String toString() {
		return info() + " - " + valor;
	}

	public double getValor() {
		return valor;
	}

}

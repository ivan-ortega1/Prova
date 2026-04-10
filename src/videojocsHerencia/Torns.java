package videojocsHerencia;

public class Torns extends VideojocEstrategia {

	// Atributs
	private int duradaMitjanaPartida;
	
	// Constructors
	public Torns(String titol, int anySortida, double preu, boolean teGestioRecursos, int duradaMitjanaPartida) {
		super(titol, anySortida, preu, teGestioRecursos);
		this.duradaMitjanaPartida = duradaMitjanaPartida;
	}
	
	// Mètodes
	@Override
	public int calcularDuradaPartida() {
		return duradaMitjanaPartida;
	}
	
	@Override
	public String toString() {
		return super.toString() + ", durada mitjana: " + this.duradaMitjanaPartida;
	}
	
}

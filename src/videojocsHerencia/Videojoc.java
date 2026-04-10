package videojocsHerencia;

public class Videojoc {
	
	// Atributs
	private String titol;
	private int anySortida;
	private double preu;
	
	// Constructors
	public Videojoc(String titol, int anySortida, double preu) {
		this.titol = titol;
		this.anySortida = anySortida;
		this.preu = preu;
	}
	
	// Mètodes
	/**
	 * Aquest mètode retorna un int amb la durada 
	 * estimada d’una partida en minuts.
	 * @return durada de la partida en minuts
	 */
	public int calcularDuradaPartida() {
		return 60;
	}
	
	@Override
	public String toString() {
		return "Títol: " + this.titol + ", any: " + this.anySortida + ", preu: " + this.preu;
	}

}

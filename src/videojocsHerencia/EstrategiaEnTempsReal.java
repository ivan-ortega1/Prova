package videojocsHerencia;

public class EstrategiaEnTempsReal extends VideojocEstrategia {

	// Atributs
	private int numFaccions;
	
	// Constructors
	public EstrategiaEnTempsReal(String titol, int anySortida, double preu, boolean teGestioRecursos, int numFaccions) {
		super(titol, anySortida, preu, teGestioRecursos);
		this.numFaccions = numFaccions;
	}
	
	// Mètodes
	@Override
	public int calcularDuradaPartida() {
		if(this.numFaccions == 2) {
			return 90;
		}else if(this.numFaccions == 3) {
			return 120;
		}else if(this.numFaccions > 3) {
			return 150;
		}else {
			return super.calcularDuradaPartida();
		}
	}
	
	@Override
	public String toString() {
		return super.toString() + ", faccions: " + this.numFaccions;
	}
	
}

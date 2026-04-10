package videojocsHerencia;

public class VideojocEstrategia extends Videojoc {
	
	// Atributs
	private boolean teGestioRecursos;
	
	// Constructors
	public VideojocEstrategia(String titol, int anySortida, double preu, boolean teGestioRecursos) {
		super(titol, anySortida, preu);
		this.teGestioRecursos = teGestioRecursos;	
	}
	
	// Mètodes
	@Override
	public int calcularDuradaPartida() {
		if(teGestioRecursos) {
			return 120;
		}else {
			return 90;
		}
	}
	
	@Override
	public String toString() {
		return super.toString() + ", gestió de recursos: " + teGestioRecursos;
	}

}

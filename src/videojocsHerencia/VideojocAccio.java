package videojocsHerencia;

public class VideojocAccio extends Videojoc {
	
	// Atributs
	private String ritme; // (Alt / Mitjà / Baix)
	
	// Constructors
	public VideojocAccio(String titol, int anySortida, double preu, String ritme) {
		super(titol, anySortida, preu);
		// Validem que el ritme introduit sigui correcte abans d'assignar-lo a this.ritme
		if(!ritme.equalsIgnoreCase("Alt") && !ritme.equalsIgnoreCase("Mitja") && !ritme.equalsIgnoreCase("Baix")) {
			this.ritme = "Mitja";
		}else {
			this.ritme = ritme;
		}		
	}
	
	// Mètodes
	@Override
	public int calcularDuradaPartida() {
		if(this.ritme.equalsIgnoreCase("Alt")) {
			return 30;
		}else if(this.ritme.equalsIgnoreCase("Mitja")) {
			return 45;
		}else if(this.ritme.equalsIgnoreCase("Baix")) {
			return 60;
		}else {
			return super.calcularDuradaPartida();
		}
	}
	
	@Override
	public String toString() {
		return super.toString() + ", ritme: " + ritme;
	}

}

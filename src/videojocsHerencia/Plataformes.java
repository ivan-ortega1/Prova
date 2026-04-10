package videojocsHerencia;

public class Plataformes extends VideojocAccio {
	
	// Atributs
	private int numMonedes;
	
	// Constructors
	public Plataformes(String titol, int anySortida, double preu, String ritme, int numMonedes) {
		super(titol, anySortida, preu, ritme);
		this.numMonedes = numMonedes;
	}
	
	// Mètodes
	@Override
	public int calcularDuradaPartida() {
		if(this.numMonedes > 100) {
			return 80;
		}else if(this.numMonedes > 51 && this.numMonedes < 100) {
			return 60;
		}else {
			return 45;
		}
	}
	
	@Override
	public String toString() {
		return super.toString() + ", monedes: " + this.numMonedes;
	}

}

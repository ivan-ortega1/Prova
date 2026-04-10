package videojocsHerencia;

public class Shooter extends VideojocAccio {

	// Atributs
	private String tipusArmaPrincipal;
	
	// Constructors
	public Shooter(String titol, int anySortida, double preu, String ritme, String tipusArmaPrincipal) {
		super(titol, anySortida, preu, ritme);
		this.tipusArmaPrincipal = tipusArmaPrincipal;	
	}
	
	// Mètodes
	@Override
	public int calcularDuradaPartida() {
		if(this.tipusArmaPrincipal.equalsIgnoreCase("Pistola")) {
			return 50;
		}else if(this.tipusArmaPrincipal.equalsIgnoreCase("Escopeta")) {
			return 35;
		}else if(this.tipusArmaPrincipal.equalsIgnoreCase("Franctirador")) {
			return 40;
		}else {
			return super.calcularDuradaPartida();
		}
	}
	
	@Override
	public String toString() {
		return super.toString() + ", arma principal: " + this.tipusArmaPrincipal;
	}
	
}

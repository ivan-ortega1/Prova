package videojocsHerencia;

public class Principal {

	public static void main(String[] args) {

		// Proves del mètode toString() i calcularDuradaPartida()
		Videojoc minecraft = new Videojoc("Minecraft", 2011, 26.95);
		System.out.println(minecraft);
		System.out.println("Durada estimada: " + minecraft.calcularDuradaPartida());
		
		VideojocAccio hades = new VideojocAccio("Hades", 2020, 24.99, "Alt");
		System.out.println(hades);
		System.out.println("Durada estimada: " + hades.calcularDuradaPartida());
		
		VideojocEstrategia banished = new VideojocEstrategia("Banished", 2014, 18.50, true);
		System.out.println(banished);
		System.out.println("Durada estimada: " + banished.calcularDuradaPartida());
		
		Shooter doom = new Shooter("Doom", 1993, 19.99, "Alt", "Escopeta");
		System.out.println(doom);
		System.out.println("Durada estimada: " + doom.calcularDuradaPartida());
		
		Plataformes superMario = new Plataformes("Super Mario Bros", 1985, 14.99, "Mitja", 100);
		System.out.println(superMario);
		System.out.println("Durada estimada: " + superMario.calcularDuradaPartida());
		
		EstrategiaEnTempsReal starCraft = new EstrategiaEnTempsReal("StarCraft", 1998, 24.99, true, 3);
		System.out.println(starCraft);
		System.out.println("Durada estimada: " + starCraft.calcularDuradaPartida());
		
		Torns civilizationVI = new Torns("Civilization VI", 2016, 39.99, true, 90);
		System.out.println(civilizationVI);
		System.out.println("Durada estimada: " + civilizationVI.calcularDuradaPartida());	

	}

}

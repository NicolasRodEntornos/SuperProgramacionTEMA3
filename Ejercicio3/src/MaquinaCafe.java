public class MaquinaCafe {
	private static final int PRECIO_CAFE = 1;
	private static final double PRECIO_LECHE = 0.8;
	private static final double PRECIO_CAFE_CON_LECHE = 1.5;
	private static final int MAXIMO_DOSIS_CAFE = 50;
	private static final int MAXIMO_DOSIS_LECHE = 50;
	private static final int MAXIMO_DOSIS_VASOS = 80;

	// Atributos
	double monedero;
	int vasos;
	int dosisCafe;
	int dosisLeche;

	// Constructor
	public MaquinaCafe(double monedero) {
		if (monedero < 0) {
			System.out.println("ERROR, saldo de monedero negativo");
			this.monedero = 0;
		} else {
			this.monedero = monedero;
		}
		llenarDepositos();
	}

	// Otros metodos
	public int getVasos() {
		return vasos;
	}

	public int getDosisCafe() {
		return dosisCafe;
	}

	public int getDosisLeche() {
		return dosisLeche;
	}

	public String toString() {
		return "La maquina dispone de: " + monedero + "€, " + vasos + " vasos, " + dosisCafe + " dosis de cafe y "
				+ dosisLeche + " dosis de leche.";
	}

	public void llenarDepositos() {
		this.vasos = MAXIMO_DOSIS_VASOS;
		this.dosisCafe = MAXIMO_DOSIS_CAFE;
		this.dosisLeche = MAXIMO_DOSIS_LECHE;
	}

	public void vaciarMonedero() {
		this.monedero = 0;
	}

	public void reponerMonedero(double dineroAReponer) {
		this.monedero = this.monedero + dineroAReponer;
	}

	public double servirCafe(double dineroIntroducido) {
		if (vasos <= 0 || dosisCafe <= 0) {
			System.out.println("ERROR: No hay existencias.");
			return dineroIntroducido;
		}
		if (dineroIntroducido < PRECIO_CAFE) {
			System.out.println("ERROR: Dinero insuficiente.");
			return dineroIntroducido;
		}

		double cambio = dineroIntroducido - PRECIO_CAFE;
		if (cambio > monedero) {
			System.out.println("ERROR: La máquina no tiene cambio suficiente.");
			return dineroIntroducido;
		}

		dosisCafe--;
		vasos--;
		monedero += PRECIO_CAFE;

		System.out.println("Producto servido.");
		if (cambio > 0) {
			System.out.println("Recoge tu cambio de " + cambio + " euros.");
		}
		return cambio;
	}

	public double servirLeche(double dineroIntroducido) {
		if (vasos <= 0 || dosisLeche <= 0) {
			System.out.println("ERROR: No hay existencias.");
			return dineroIntroducido;
		}
		if (dineroIntroducido < PRECIO_LECHE) {
			System.out.println("ERROR: Dinero insuficiente.");
			return dineroIntroducido;
		}

		double cambio = dineroIntroducido - PRECIO_LECHE;
		if (cambio > monedero) {
			System.out.println("ERROR: La máquina no tiene cambio suficiente.");
			return dineroIntroducido;
		}

		dosisLeche--;
		vasos--;
		monedero += PRECIO_LECHE;

		System.out.println("Producto servido.");
		if (cambio > 0) {
			System.out.println("Recoge tu cambio de " + cambio + " euros.");
		}
		return cambio;
	}

	public double servirCafeConLeche(double dineroIntroducido) {
		if (vasos <= 0 || dosisCafe <= 0 || dosisLeche <= 0) {
			System.out.println("ERROR: No hay existencias.");
			return dineroIntroducido;
		}
		if (dineroIntroducido < PRECIO_CAFE_CON_LECHE) {
			System.out.println("ERROR: Dinero insuficiente.");
			return dineroIntroducido;
		}

		double cambio = dineroIntroducido - PRECIO_CAFE_CON_LECHE;
		if (cambio > monedero) {
			System.out.println("ERROR: La máquina no tiene cambio suficiente.");
			return dineroIntroducido;
		}

		dosisCafe--;
		dosisLeche--;
		vasos--;
		monedero += PRECIO_CAFE_CON_LECHE;

		System.out.println("Producto servido.");
		if (cambio > 0) {
			System.out.println("Recoge tu cambio de " + cambio + " euros.");
		}
		return cambio;
	}
}
import java.util.Scanner;

public class PrincipalMaquinaCafe {
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {
		MaquinaCafe maquinaCafe = crearMaquinaCafe();

		int opcionSeleccionada;
		char salida;

		do {
			opcionSeleccionada = mostrarMenu();
			salida = tratarMenu(opcionSeleccionada, maquinaCafe);
		} while (salida != 'S');

		System.out.println("Máquina apagada.");
		teclado.close();
	}

	private static MaquinaCafe crearMaquinaCafe() {
		System.out.print("Introduzca el saldo inicial del monedero: ");
		double monedero = teclado.nextDouble();
		return new MaquinaCafe(monedero);
	}

	private static int mostrarMenu() {
		int opcionSeleccionada;

		do {
			System.out.println("¿Qué desea realizar?");
			System.out.println("1. Servir café solo (1 euro)");
			System.out.println("2. Servir leche (0.8 euros)");
			System.out.println("3. Servir café con leche (1.5 euros)");
			System.out.println("4. Consultar estado de la máquina");
			System.out.println("5. Apagar la máquina y salir");
			System.out.print("Opción: ");
			opcionSeleccionada = teclado.nextInt();
		} while (opcionSeleccionada < 1 || opcionSeleccionada > 5);

		return opcionSeleccionada;
	}

	private static char tratarMenu(int opcionSeleccionada, MaquinaCafe maquinaCafe) {
		char salida = 'N';
		double dinero;

		switch (opcionSeleccionada) {
		case 1:
			System.out.print("¿Cuánto dinero introduces?: ");
			dinero = teclado.nextDouble();
			maquinaCafe.servirCafe(dinero);
			break;
		case 2:
			System.out.print("¿Cuánto dinero introduces?: ");
			dinero = teclado.nextDouble();
			maquinaCafe.servirLeche(dinero);
			break;
		case 3:
			System.out.print("¿Cuánto dinero introduces?: ");
			dinero = teclado.nextDouble();
			maquinaCafe.servirCafeConLeche(dinero);
			break;
		case 4:
			System.out.println(maquinaCafe.toString());
			break;
		case 5:
			salida = 'S';
			break;
		}
		return salida;
	}
}

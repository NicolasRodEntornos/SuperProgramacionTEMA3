import java.util.Scanner;

public class Principal {
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {

		Cuenta cuenta;

		cuenta = crearCuenta();

		System.out.println();

		int opcionSeleccionada;
		char salida;

		do {
			opcionSeleccionada = mostrarMenu();
			salida = tratarMenu(opcionSeleccionada, cuenta);
		} while (salida != 'S');

	}

	private static char tratarMenu(int opcionSeleccionada, Cuenta cuenta) {
		double cantidad;
		char salida = 'N';

		switch (opcionSeleccionada) {
		case 1:
			System.out.println("Introduzca la cantidad a retirar: ");
			cantidad = teclado.nextDouble();
			cuenta.sacarDinero(cantidad);
			break;
		case 2:
			System.out.println("Introduzca la cantidad a ingresar: ");
			cantidad = teclado.nextDouble();
			cuenta.ingresarDinero(cantidad);
			break;
		case 3:
			System.out.println(cuenta.toString());
			break;
		case 4:
			System.out.println("Desea salir?");
			salida = teclado.nextLine().charAt(0);
			salida = Character.toUpperCase(salida);

			break;
		default:
			break;
		}

		return salida;

	}

	private static void realizarIngreso() {
		double ingresoRealizado;

		System.out.println("Introduzca la cantidad a ingresar: ");
		ingresoRealizado = teclado.nextDouble();

		Cuenta cuenta = new Cuenta(ingresoRealizado);

		cuenta.ingresarDinero(ingresoRealizado);

	}

	private static void realizarRetiro() {
		double reintegroRealizado;

		System.out.println("Introduzca la cantidad a retirar: ");
		reintegroRealizado = teclado.nextDouble();

		Cuenta cuenta = new Cuenta(reintegroRealizado);

		cuenta.sacarDinero(reintegroRealizado);

	}

	private static int mostrarMenu() {

		int opcionSeleccionada = 0;

		System.out.println("¿Qué operación desea realizar?");

		do {
			System.out.println("1.Realizar reintegro");
			System.out.println("2.Realizar ingreso");
			System.out.println("3.Consultar saldo y operaciones");
			System.out.println("4.Confirmar y salir");
			opcionSeleccionada = teclado.nextInt();
		} while (opcionSeleccionada < 1 || opcionSeleccionada > 4);

		return opcionSeleccionada;

	}

	public static Cuenta crearCuenta() {
		double saldo;

		System.out.println("Introduzca el saldo inicial de su cuenta: ");
		saldo = teclado.nextDouble();

		Cuenta cuenta = new Cuenta(saldo);

		return cuenta;
	}

}

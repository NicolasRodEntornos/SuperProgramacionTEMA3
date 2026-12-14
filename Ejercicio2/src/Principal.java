import java.util.Scanner;

public class Principal {
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {

		Cuenta saldoInicial;

		saldoInicial = introducirSaldoInicial();
		System.out.println("Saldo inicial= " + saldoInicial);

		System.out.println();

		int opcionSeleccionada = mostrarMenu();

		if (opcionSeleccionada == 1) {

		}

	}

	private static int mostrarMenu() {

		int seleccion = 0;

		System.out.println("¿Qué operación desea realizar?");

		do {
			System.out.println("1.Realizar reintegro");
			System.out.println("2.Realizar ingreso");
			System.out.println("3.Consultar saldo y operaciones");
			System.out.println("4.Confirmar y salir");
			seleccion = teclado.nextInt();
		} while (seleccion != 4 || seleccion < 1 && seleccion > 4);

		return seleccion;

	}

	public static Cuenta introducirSaldoInicial() {
		double saldo;

		System.out.println("Introduzca el saldo inicial de su cuenta: ");
		saldo = teclado.nextDouble();

		Cuenta saldoInicial = new Cuenta(saldo);

		return saldoInicial;
	}

}

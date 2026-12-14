import java.util.Scanner;

public class Principal {
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {

		Rectangulo rectangulo;

		rectangulo = crearRectangulo();
		
		System.out.println(rectangulo.toString());
		System.out.println("El perimetro del rectangulo es: " + rectangulo.perimetro());
		System.out.println("El area del rectangulo es: " + rectangulo.area());
	}

	private static Rectangulo crearRectangulo() {

		double longitud, ancho;

		System.out.println("Introduce la longitud del rectangulo: ");
		longitud = Double.parseDouble(teclado.nextLine());

		System.out.println("Introduce el ancho del rectangulo: ");
		ancho = Double.parseDouble(teclado.nextLine());

		Rectangulo r1 = new Rectangulo(longitud, ancho);

		return r1;

	}

}

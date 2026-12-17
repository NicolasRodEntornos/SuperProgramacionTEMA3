import java.util.Scanner;

public class Principal {
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {

		Rectangulo rectangulo;

		rectangulo = crearRectangulo();

		System.out.println(rectangulo.toString());// Mostrar datos

		System.out.println("El perimetro del rectangulo es: " + rectangulo.perimetro());// Mostrar perimetro

		System.out.println("El area del rectangulo es: " + rectangulo.area());// Mostrar area
	}

	private static Rectangulo crearRectangulo() {

		double longitud, ancho;
		
		System.out.println("Introduce la longitud del rectangulo: ");
		longitud = teclado.nextDouble();

		System.out.println("Introduce el ancho del rectangulo: ");
		ancho = teclado.nextDouble();

		Rectangulo r1 = new Rectangulo(longitud, ancho);

		return r1;

	}

}

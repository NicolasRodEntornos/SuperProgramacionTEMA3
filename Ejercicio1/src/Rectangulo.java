
public class Rectangulo {

	private static final int LONGITUD_MINIMA = 1;

	private static final int LONGITUD_MAXIMA = 20;

	private static final int ANCHO_MINIMO = 1;

	private static final int ANCHO_MAXIMO = 20;

	// Atributos: siempre que se llame a un metoddo(no estatico) estan implicitos
	private double longitud;
	private double ancho;

	// Metodos Constructores
	public Rectangulo(double parametroLongitud, double parametroAncho) throws RectanguloException {

		setLongitud(parametroLongitud);
		setAncho(parametroAncho);

	}

	public Rectangulo() {
		longitud = LONGITUD_MINIMA;
		ancho = ANCHO_MINIMO;
	}

	// Metodos GET
	public double getLongitud() {
		return longitud;

	}

	public double getAncho() {
		return ancho;

	}

	// Metodos SET
	public void setLongitud(double nuevaLongitud) throws RectanguloException {

		if (nuevaLongitud < LONGITUD_MINIMA || nuevaLongitud >= LONGITUD_MAXIMA) {
			throw new RectanguloException("Error");// Provisional

		} 
			longitud = nuevaLongitud;
		}
	

	public void setAncho(double nuevoAncho) throws RectanguloException {

		if (nuevoAncho < ANCHO_MINIMO || nuevoAncho >= ANCHO_MAXIMO) {
			throw new RectanguloException("Error");

		}
		
		ancho = nuevoAncho;
	}

	// Metodo toString

	public String toString() {
		String datosRectangulo;
		datosRectangulo = "Longitud= " + longitud + " / " + "Ancho= " + ancho;

		return datosRectangulo;

	}

	// Metodo perimetro
	public double perimetro() {

		double datoPerimetro;
		datoPerimetro = (longitud * 2) + (ancho * 2);

		return datoPerimetro;

	}

	// Metodo area
	public double area() {
		double datoArea;
		datoArea = longitud * ancho;

		return datoArea;
	}
}

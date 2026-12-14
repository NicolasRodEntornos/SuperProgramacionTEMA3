//NADA DE ENTRA NI SALIDA

public class Alumno {

	private static final int NUMERO_DE_MODULOS = 8;
	private static final int EDAD_MINIMA = 13;
	private static final String[] ASIGNATURAS = { "PROG", "BD", "IPE", "LM", "ENT", "SI", "DIG", "SOS" };
	// Atributos

	private String nombre;
	private String DNI;
	private String curso;
	private int edad;

	private int[] notas = new int[NUMERO_DE_MODULOS];

	// Metodo Constructor
	// Inicializar los atributos

	public Alumno(String paraNombre, String paraDNI, String paraCurso, int paraEdad) {

		if (edad < EDAD_MINIMA) {
			// PROPAGAR UN ERROR
			System.out.println("Edad incorrecta, no se puede crear el objeto");// ESTO ES PROVISIONAL
		} else {

			nombre = paraNombre;
			DNI = paraDNI;
			curso = paraCurso;
			edad = paraEdad;
		}
	}

	public Alumno(String paraNombre, String paraDNI, String paraCurso) {
		nombre = paraNombre;
		DNI = paraDNI;
		curso = paraCurso;
		edad = EDAD_MINIMA;
	}

	public void setCurso(String nuevoCurso) {
		curso = nuevoCurso;
	}

	public void setNombre(String nuevoNombre) {
		nombre = nuevoNombre;
	}

	public void setDNI(String nuevoDNI) {
		DNI = nuevoDNI;
	}

	public void cumpleanos() {
		edad++;
	}

	public String getNombre() {

		return nombre;

	}

	public String getDNI() {

		return DNI;

	}

	public String toString() {

		String infoAlumnos;
		infoAlumnos = nombre + "," + DNI + "," + curso + "," + edad;

		return infoAlumnos;

	}

}

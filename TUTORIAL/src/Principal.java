
public class Principal {

	public static void main(String[] args) {

		Alumno alumno1 = new Alumno("PEPE PEREZ", "111222333", "1DAM", 19);

		System.out.println(alumno1);
		
//		Alumno alumno2 = new Alumno("LOLA PEREZ", "111222333444", "1DAM", 20);
//
//		Alumno alumno3 = new Alumno("ADRIAN", "999888777", "1ESO");
//
//		operaciones(alumno1, alumno2, alumno3);

	}

	public static void operaciones(Alumno alumno1, Alumno alumno2, Alumno alumno3) {
		System.out.println(alumno1.toString());
		System.out.println(alumno2.toString());

		System.out.println();

		alumno1.setCurso("2DAM");
		alumno2.setCurso("1BACH");

		System.out.println(alumno1);
		System.out.println(alumno2);
		System.out.println(alumno3);

		System.out.println();

		System.out.println("El nombre del primer alumno es: " + alumno1.getNombre());
		System.out.println("El DNI del segundo alumno es: " + alumno2.getDNI());
	}

}

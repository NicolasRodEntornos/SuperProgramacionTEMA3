
public class Cuenta {

	// Atributos
	double saldo;
	int numeroIngresos;
	int numeroReintegros;

	// Metodos constructores
	public Cuenta(double saldoInicial) {
		if (saldoInicial < 0) {
			System.out.println("ERROR, saldo negativo");// PROVISIONAL
		} else {
			saldo = saldoInicial;
			numeroIngresos = 0;
			numeroReintegros = 0;
		}

	}

	public Cuenta() {
		saldo = 0;
		numeroIngresos = 0;
		numeroReintegros = 0;
	}

	// Metodos GET
	public double getSaldo() {
		return saldo;
	}

	public int getTotalIngresos() {
		return numeroIngresos;
	}

	public int getTotalReintegros() {
		return numeroReintegros;
	}

	// Metodo toString

	public String toString() {

		return "Su cuenta tiene " + saldo + " de saldo, " + numeroIngresos + " de ingresos totales y "
				+ numeroReintegros + " de reintegros totales";

	}

	public void sacarDinero(double reintegroRealizado) {

		if (reintegroRealizado <= 0 || reintegroRealizado > saldo) {
			System.out.println("No se puede retirar esta cantidad");// PROVISIONAL
		} else {
			this.saldo = this.saldo - reintegroRealizado;
			this.numeroReintegros++;
		}
	}

	public void ingresarDinero(double ingresoRealizado) {

		if (ingresoRealizado < 0) {
			System.out.println("ERROR, cantidad negativa");// PROVISIONAL
		} else {
			this.saldo = this.saldo + ingresoRealizado;
			this.numeroIngresos++;
		}
	}

	public void transferir(Cuenta cuentaDestino, double cantidad) {

		if (cantidad <= 0 || cantidad > this.saldo) {
			System.out.println("No se puede transferir esta cantidad");
		} else {
			this.saldo = this.saldo - cantidad;

			cuentaDestino.saldo = cuentaDestino.saldo + cantidad;
		}
	}
}
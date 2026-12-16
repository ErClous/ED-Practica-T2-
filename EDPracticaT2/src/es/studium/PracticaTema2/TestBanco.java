package es.studium.PracticaTema2;

/**
 * Clase principal de prueba que simula las operaciones de clientes y cuentas en el Banco Java.
 *
 * @author Alumno
 * @version 1.0
 */
public class TestBanco
{
	private static final double IMPORTE_TRANSFERENCIA = 50.0;
	private static final double INGRESO_RIFA = 100.0;
	private static final double RETIRO_HACIENDA = 30.0;

	/**
	 * Punto de entrada de la aplicacion que ejecuta la secuencia de pruebas del enunciado.
	 *
	 * @param args Argumentos de linea de comandos.
	 */
	public static void main(String[] args)
	{
		Cliente antonio = new Cliente("123456789Z", "Antonio Alonso", "Av. Pueblo Saharaui, s/n");
		Cliente beatriz = new Cliente("987654321A", "Beatriz Benitez", "Calle Sol, 4");

		Cuenta cuentaAntonio = new Cuenta(48151, Cuenta.SALDO_INICIAL, antonio);
		Cuenta cuentaBeatriz = new Cuenta(62342, Cuenta.SALDO_INICIAL, beatriz);

		mostrarSaldos(cuentaAntonio, cuentaBeatriz);

		cuentaBeatriz.transferirA(cuentaAntonio, IMPORTE_TRANSFERENCIA);
		mostrarSaldos(cuentaAntonio, cuentaBeatriz);

		cuentaAntonio.ingresar(INGRESO_RIFA);
		cuentaBeatriz.retirar(RETIRO_HACIENDA);
		mostrarSaldos(cuentaAntonio, cuentaBeatriz);

		cuentaAntonio.transferirA(cuentaBeatriz, IMPORTE_TRANSFERENCIA);
		mostrarSaldos(cuentaAntonio, cuentaBeatriz);
	}

	/**
	 * Muestra por consola el saldo actual de dos cuentas.
	 *
	 * @param primera Primera cuenta a mostrar.
	 * @param segunda Segunda cuenta a mostrar.
	 */
	private static void mostrarSaldos(Cuenta primera, Cuenta segunda)
	{
		mostrarSaldo(primera);
		mostrarSaldo(segunda);
	}

	/**
	 * Muestra por consola el saldo actual de una cuenta junto al nombre de su titular.
	 *
	 * @param cuenta Cuenta de la que se muestra el saldo.
	 */
	private static void mostrarSaldo(Cuenta cuenta)
	{
		System.out.println("La cuenta de " + cuenta.getCliente().getNombre() + " tiene " + cuenta.getSaldo() + " euros.");
	}
}
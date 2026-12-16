package es.studium.PracticaTema2;

/**
 * Representa una cuenta bancaria asociada a un cliente con su saldo y operaciones basicas.
 *
 * @author Alumno
 * @version 1.0
 */
public class Cuenta
{
	/** Saldo inicial por defecto establecido por la politica del banco en euros. */
	public static final double SALDO_INICIAL = 100.0;

	private int numeroCuenta;
	private double saldo;
	private Cliente cliente;

	/**
	 * Constructor por defecto que crea una cuenta con numero 0, saldo inicial de 100 euros y un cliente vacio.
	 */
	public Cuenta()
	{
		numeroCuenta = 0;
		saldo = SALDO_INICIAL;
		cliente = new Cliente();
	}

	/**
	 * Constructor parametrizado que crea una cuenta con numero, saldo y titular indicados.
	 *
	 * @param numeroCuenta Numero identificador de la cuenta.
	 * @param saldo        Saldo inicial de la cuenta en euros.
	 * @param cliente      Cliente titular de la cuenta.
	 */
	public Cuenta(int numeroCuenta, double saldo, Cliente cliente)
	{
		this.numeroCuenta = numeroCuenta;
		this.saldo = saldo;
		this.cliente = cliente;
	}

	/**
	 * Obtiene el numero de cuenta.
	 *
	 * @return Numero de cuenta.
	 */
	public int getNumeroCuenta()
	{
		return numeroCuenta;
	}

	/**
	 * Establece el numero de cuenta.
	 *
	 * @param numeroCuenta Nuevo numero de cuenta.
	 */
	public void setNumeroCuenta(int numeroCuenta)
	{
		this.numeroCuenta = numeroCuenta;
	}

	/**
	 * Obtiene el saldo actual de la cuenta.
	 *
	 * @return Saldo en euros.
	 */
	public double getSaldo()
	{
		return saldo;
	}

	/**
	 * Establece el saldo de la cuenta.
	 *
	 * @param saldo Nuevo saldo en euros.
	 */
	public void setSaldo(double saldo)
	{
		this.saldo = saldo;
	}

	/**
	 * Obtiene el cliente titular de la cuenta.
	 *
	 * @return Objeto Cliente titular.
	 */
	public Cliente getCliente()
	{
		return cliente;
	}

	/**
	 * Establece el cliente titular de la cuenta.
	 *
	 * @param cliente Nuevo cliente titular.
	 */
	public void setCliente(Cliente cliente)
	{
		this.cliente = cliente;
	}

	/**
	 * Ingresa una cantidad positiva de dinero en la cuenta.
	 *
	 * @param cantidad Importe a ingresar en euros.
	 */
	public void ingresar(double cantidad)
	{
		if (cantidad > 0)
		{
			saldo += cantidad;
		}
	}

	/**
	 * Retira una cantidad positiva de dinero de la cuenta si hay saldo suficiente.
	 *
	 * @param cantidad Importe a retirar en euros.
	 */
	public void retirar(double cantidad)
	{
		if (cantidad > 0 && saldo >= cantidad)
		{
			saldo -= cantidad;
		}
	}

	/**
	 * Transfiere una cantidad desde esta cuenta hacia otra cuenta de destino.
	 *
	 * @param destino  Cuenta que recibe el dinero.
	 * @param cantidad Importe a transferir en euros.
	 */
	public void transferirA(Cuenta destino, double cantidad)
	{
		if (destino != null && cantidad > 0 && saldo >= cantidad)
		{
			this.retirar(cantidad);
			destino.ingresar(cantidad);
		}
	}
}
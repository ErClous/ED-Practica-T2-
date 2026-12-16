package es.studium.PracticaTema2;

/**
 * Representa a un cliente del Banco Java con sus datos identificativos y de contacto.
 *
 * @author Alumno
 * @version 1.0
 */
public class Cliente
{
	private String dni;
	private String nombre;
	private String direccion;

	/**
	 * Constructor por defecto que inicializa los datos del cliente vacios.
	 */
	public Cliente()
	{
		dni = "";
		nombre = "";
		direccion = "";
	}

	/**
	 * Constructor parametrizado que crea un cliente con todos sus datos.
	 *
	 * @param dni       Documento nacional de identidad o identificador del cliente.
	 * @param nombre    Nombre completo del cliente.
	 * @param direccion Direccion postal del cliente.
	 */
	public Cliente(String dni, String nombre, String direccion)
	{
		this.dni = dni;
		this.nombre = nombre;
		this.direccion = direccion;
	}

	/**
	 * Obtiene el DNI del cliente.
	 *
	 * @return DNI del cliente.
	 */
	public String getDni()
	{
		return dni;
	}

	/**
	 * Establece el DNI del cliente.
	 *
	 * @param dni Nuevo DNI del cliente.
	 */
	public void setDni(String dni)
	{
		this.dni = dni;
	}

	/**
	 * Obtiene el nombre del cliente.
	 *
	 * @return Nombre del cliente.
	 */
	public String getNombre()
	{
		return nombre;
	}

	/**
	 * Establece el nombre del cliente.
	 *
	 * @param nombre Nuevo nombre del cliente.
	 */
	public void setNombre(String nombre)
	{
		this.nombre = nombre;
	}

	/**
	 * Obtiene la direccion del cliente.
	 *
	 * @return Direccion del cliente.
	 */
	public String getDireccion()
	{
		return direccion;
	}

	/**
	 * Establece la direccion del cliente.
	 *
	 * @param direccion Nueva direccion del cliente.
	 */
	public void setDireccion(String direccion)
	{
		this.direccion = direccion;
	}
}
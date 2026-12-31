package modelo;

public class Cliente {
	private static int contadorId = 0;
	private final int id;
	private String nombre;
	private String apellido;
	private int edad;
	private String correo;
	private String telefono;

	public Cliente(String nombre, String apellido, int edad, String correo, String telefono) {

		setNombre(nombre);
		setApellido(apellido);
		setEdad(edad);
		setCorreo(correo);
		setTelefono(telefono);
		this.id = ++contadorId;
	}

	// Id
	public int getId() {
		return id;
	}

	private static void validarTextoPersonal(String valor, String campo) {
		if (valor == null || valor.isBlank()) {
			throw new IllegalArgumentException("El " + campo + " no puede ser nulo o vacío");
		}

		if (!valor.trim().matches("[\\p{L}]+([ '-][\\p{L}]+)*")) {
			throw new IllegalArgumentException("El " + campo
					+ " solo puede contener letras, espacios, guiones y apóstrofes correctamente ubicados");
		}
	}

	// Nombre
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		validarNombre(nombre);
		this.nombre = nombre.trim();
	}

	public static void validarNombre(String nombre) {
		validarTextoPersonal(nombre, "nombre");
	}

	// Apellido
	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		validarApellido(apellido);
		this.apellido = apellido.trim();
	}

	public static void validarApellido(String apellido) {
		validarTextoPersonal(apellido, "apellido");
	}

	// Edad
	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		validarEdad(edad);
		this.edad = edad;
	}

	public static void validarEdad(int edad) {
		if (edad < 18 || edad > 120) {
			throw new IllegalArgumentException("La edad debe estar entre 18 y 120 años");
		}
	}

	// Correo
	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		validarCorreo(correo);
		this.correo = correo.trim();
	}

	public static void validarCorreo(String correo) {
		if (correo == null || correo.isBlank()) {
			throw new IllegalArgumentException("El correo no puede ser nulo o vacío");
		}

		correo = correo.trim();

		if (correo.length() > 254) {
			throw new IllegalArgumentException("El correo no puede superar los 254 caracteres");
		}

		String expresion = "[a-zA-Z0-9_%+-]+" + "(\\.[a-zA-Z0-9_%+-]+)*" + "@"
				+ "[a-zA-Z0-9]([a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?" + "(\\.[a-zA-Z0-9]([a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*"
				+ "\\.[a-zA-Z]{2,63}";

		if (!correo.matches(expresion)) {
			throw new IllegalArgumentException("El formato del correo electrónico no es válido");
		}

		if (correo.indexOf('@') > 64) {
			throw new IllegalArgumentException("La parte anterior al @ no puede superar los 64 caracteres");
		}
	}

	// Telefono
	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		validarTelefono(telefono);
		this.telefono = telefono.trim();
	}

	public static void validarTelefono(String telefono) {
		if (telefono == null || telefono.isBlank()) {
			throw new IllegalArgumentException("El teléfono no puede ser nulo o vacío");
		}

		if (!telefono.trim().matches("[0-9]+")) {
			throw new IllegalArgumentException("El teléfono solo puede contener números");
		}

		if (telefono.trim().length() != 10) {
			throw new IllegalArgumentException("El teléfono debe contener exactamente 10 dígitos");
		}
	}
}
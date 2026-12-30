package vista;

import java.util.Scanner;
import java.util.function.Consumer;
import modelo.Cliente;
import servicio.GestorCliente;
import java.util.NoSuchElementException;

public class VistaCliente {
	private final Scanner teclado;

	public VistaCliente(Scanner teclado) {
	    if (teclado == null) {
	        throw new IllegalArgumentException(
	            "El Scanner no puede ser nulo");
	    }

	    this.teclado = teclado;
	}

	public void registrarCliente(GestorCliente gestor) {
		do {
			System.out.println("===== REGISTRAR CLIENTE =====");

			String nombre = solicitarNombre();
			String apellido = solicitarApellido();
			int edad = solicitarEdad();
			String correo = solicitarCorreo();
			String telefono = solicitarTelefono();

			Cliente cliente = new Cliente(nombre, apellido, edad, correo, telefono);

			gestor.registrarCliente(cliente);

			System.out.println("Cliente registrado correctamente");
			System.out.println("ID asignado: " + cliente.getId());
			System.out.println("Total de clientes registrados: " + gestor.obtenerTotalClientes());

		} while (solicitarConfirmacion("¿Deseas registrar otro cliente? (Si/No):"));
	}

	public void consultarClientes(GestorCliente gestor) {
		do {
			System.out.println("===== CONSULTAR CLIENTES =====");

			if (!gestor.existenClientes()) {
				System.out.println("No hay clientes registrados");
				return;
			}

			for (Cliente cliente : gestor.obtenerClientes()) {
				mostrarDatosCliente(cliente);
			}

		} while (solicitarConfirmacion("¿Deseas consultar nuevamente? (Si/No):"));
	}

	public void buscarCliente(GestorCliente gestor) {
		String mensaje;

		do {
			System.out.println("===== BUSCAR CLIENTE =====");

			if (!gestor.existenClientes()) {
				System.out.println("No hay clientes registrados");
				return;
			}

			int id = solicitarId();

			Cliente cliente = gestor.buscarClientePorId(id);

			if (cliente == null) {
				System.out.println("Cliente no encontrado");
				mensaje = "¿Deseas intentar con otro ID? (Si/No):";
			} else {
				mostrarDatosCliente(cliente);
				mensaje = "¿Deseas buscar otro cliente? (Si/No):";
			}

		} while (solicitarConfirmacion(mensaje));
	}

	public void modificarCliente(GestorCliente gestor) {
		String encabezado = "==== MODIFICAR CLIENTE ====";

		do {
			if (!gestor.existenClientes()) {
				System.out.println(encabezado);
				System.out.println("No hay clientes registrados");
				return;
			}

			Cliente cliente = seleccionarCliente(gestor, encabezado);

			if (cliente == null) {
				return;
			}

			boolean modificando = true;

			while (modificando) {
				listadoModificar();

				int opcion = opcion();

				switch (opcion) {
				case 1:
					String nombre = solicitarNombre();
					gestor.modificarNombre(cliente, nombre);
					break;

				case 2:
					String apellido = solicitarApellido();
					gestor.modificarApellido(cliente, apellido);
					break;

				case 3:
					int edad = solicitarEdad();
					gestor.modificarEdad(cliente, edad);
					break;

				case 4:
					String correo = solicitarCorreo();
					gestor.modificarCorreo(cliente, correo);
					break;

				case 5:
					String telefono = solicitarTelefono();
					gestor.modificarTelefono(cliente, telefono);
					break;

				case 6:
					mostrarDatosCliente(cliente);
					System.out.println("Cambios guardados");
					modificando = false;
					break;

				default:
					System.out.println("Opción no válida. Elige del 1 al 6");
				}
			}

		} while (solicitarConfirmacion("¿Deseas modificar otro cliente? (Si/No):"));
	}

	public void eliminarCliente(GestorCliente gestor) {
		String encabezado = "===== ELIMINAR CLIENTE =====";

		do {
			if (!gestor.existenClientes()) {
				System.out.println(encabezado);
				System.out.println("No hay clientes registrados");
				return;
			}

			Cliente cliente = seleccionarCliente(gestor, encabezado);

			if (cliente == null) {
				return;
			}

			if (solicitarConfirmacion("¿Deseas eliminar este cliente? (Si/No):")) {
				if (gestor.eliminarCliente(cliente)) {
					System.out.println("Cliente eliminado correctamente");
				} else {
					System.out.println("No se pudo eliminar el cliente");
				}
			} else {
				System.out.println("Eliminación cancelada");
			}

			if (!gestor.existenClientes()) {
				System.out.println("No hay clientes registrados");
				return;
			}

		} while (solicitarConfirmacion("¿Deseas eliminar otro cliente? (Si/No):"));
	}

	public int opcion() {

		return solicitarNumero("Introducir opción:");
	}

	// Solicitudes
	private String solicitarNombre() {
		return solicitarTexto("Introducir nombre: ", Cliente::validarNombre);
	}

	private String solicitarApellido() {
		return solicitarTexto("Introducir apellido: ", Cliente::validarApellido);
	}

	private int solicitarEdad() {
		return solicitarNumero("Introducir edad:", Cliente::validarEdad);
	}

	private String solicitarCorreo() {
		return solicitarTexto("Introducir correo:", Cliente::validarCorreo);
	}

	private String solicitarTelefono() {
		return solicitarTexto("Introducir teléfono:", Cliente::validarTelefono);
	}

	private int solicitarId() {
		return solicitarNumero("Introducir ID del cliente:", id -> {
			if (id <= 0) {
				throw new IllegalArgumentException("El ID debe ser mayor a cero");
			}
		});
	}

	private Cliente seleccionarCliente(GestorCliente gestor, String encabezado) {
		while (true) {
			System.out.println(encabezado);

			int id = solicitarId();

			Cliente cliente = gestor.buscarClientePorId(id);

			if (cliente == null) {
				System.out.println("Cliente no encontrado");

				if (!solicitarConfirmacion("¿Deseas intentar con otro ID? (Si/No):")) {
					return null;
				}
			} else {
				mostrarDatosCliente(cliente);
				return cliente;
			}
		}
	}

	private String solicitarTexto(String mensaje, Consumer<String> validador) {
		while (true) {
			System.out.println(mensaje);

			String texto = leerLinea();

			try {
				validador.accept(texto);

				return texto.trim();
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	private int solicitarNumero(String mensaje, Consumer<Integer> validador) {
		while (true) {
			System.out.println(mensaje);

			try {
				String entrada = leerLinea().trim();

				if (entrada.isEmpty()) {
					System.out.println("El campo no puede quedar vacío");
					continue;
				}

				int numero = Integer.parseInt(entrada);

				validador.accept(numero);

				return numero;
			} catch (NumberFormatException e) {
				System.out.println("Debe introducir un número entero");
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	private int solicitarNumero(String mensaje) {
		return solicitarNumero(mensaje, numero -> {
		});
	}

	private boolean solicitarConfirmacion(String mensaje) {
		while (true) {
			System.out.println(mensaje);

			String respuesta = leerLinea().trim();

			if (respuesta.equalsIgnoreCase("Si") || respuesta.equalsIgnoreCase("Sí")) {
				return true;
			}

			if (respuesta.equalsIgnoreCase("No")) {
				return false;
			}

			System.out.println("Respuesta no válida. Introduce Si o No");
		}
	}
	
	private String leerLinea() {
	    if (!teclado.hasNextLine()) {
	        throw new NoSuchElementException("Se ha finalizado la entrada de datos");
	    }

	    return teclado.nextLine();
	}

	// Impresion de datos por cliente
	private void mostrarDatosCliente(Cliente cliente) {
		System.out.println("ID: " + cliente.getId());
		System.out.println("Nombre: " + cliente.getNombre());
		System.out.println("Apellido: " + cliente.getApellido());
		System.out.println("Edad: " + cliente.getEdad());
		System.out.println("Correo: " + cliente.getCorreo());
		System.out.println("Teléfono: " + cliente.getTelefono());
		System.out.println("============================");
	}

	// Impresion de listado Modificar
	private void listadoModificar() {
		System.out.println("===== MENÚ MODIFICAR =====");
		System.out.println("1. Modificar nombre");
		System.out.println("2. Modificar apellido");
		System.out.println("3. Modificar edad");
		System.out.println("4. Modificar correo");
		System.out.println("5. Modificar teléfono");
		System.out.println("6. Finalizar modificación");
		System.out.println("============================");
	}
}
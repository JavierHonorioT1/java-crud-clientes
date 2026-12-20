package servicio;

import java.util.Scanner;

import modelo.Cliente;

import java.util.ArrayList;
import java.util.List;

public class GestorCliente {
	private final Scanner teclado;
	private final List<Cliente> clientes = new ArrayList<>();

	public GestorCliente(Scanner teclado) {
		this.teclado = teclado;
	}

	// Solicitud de atributos Cliente
	private String solicitarNombre() {
		while (true) {
			System.out.println("Introducir nombre:");
			String nombre = teclado.nextLine();

			try {
				Cliente.validarNombre(nombre);
				return nombre.trim();
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	private String solicitarApellido() {
		while (true) {
			System.out.println("Introducir apellido:");
			String apellido = teclado.nextLine();

			try {
				Cliente.validarApellido(apellido);
				return apellido.trim();
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	private int solicitarEdad() {
		while (true) {
			System.out.println("Introducir edad:");

			try {
				int edad = Integer.parseInt(teclado.nextLine().trim());

				Cliente.validarEdad(edad);

				return edad;
			} catch (NumberFormatException e) {
				System.out.println("La edad debe ser un número entero");
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	private String solicitarCorreo() {
		while (true) {
			System.out.println("Introducir correo:");
			String correo = teclado.nextLine();

			try {
				Cliente.validarCorreo(correo);
				return correo.trim();
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	private String solicitarTelefono() {
		while (true) {
			System.out.println("Introducir teléfono:");
			String telefono = teclado.nextLine();

			try {
				Cliente.validarTelefono(telefono);
				return telefono.trim();
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	private int solicitarId() {
		while (true) {
			System.out.println("Introducir ID del cliente:");

			try {
				int id = Integer.parseInt(teclado.nextLine().trim());

				if (id <= 0) {
					System.out.println("El ID debe ser mayor a cero");
					continue;
				}

				return id;
			} catch (NumberFormatException e) {
				System.out.println("El ID debe ser un número entero");
			}
		}
	}

	// Metodo Registrar Cliente
	public void registrarCliente() {
		System.out.println("===== REGISTRAR CLIENTE =====");

		String nombre = solicitarNombre();

		String apellido = solicitarApellido();

		int edad = solicitarEdad();

		String correo = solicitarCorreo();

		String telefono = solicitarTelefono();

		Cliente cliente = new Cliente(nombre, apellido, edad, correo, telefono);

		clientes.add(cliente);

		System.out.println("Cliente registrado correctamente");
		System.out.println("ID asignado: " + cliente.getId());
		System.out.println("Total de clientes registrados: " + clientes.size());
	}

	// Metodo Consultar Cliente
	public void consultarClientes() {
		do {
			System.out.println("===== CONSULTAR CLIENTES =====");

			if (!hayClientesRegistrados()) {
				return;
			}

			for (Cliente cliente : clientes) {
				mostrarDatosCliente(cliente);
			}

		} while (!confirmarRegresoMenu());
	}

	// Metodo Busqueda de Cliente
	public void buscarCliente() {
		do {
			System.out.println("===== BUSCAR CLIENTE =====");

			if (!hayClientesRegistrados()) {
				return;
			}

			int id = solicitarId();

			Cliente cliente = buscarClientePorId(id);

			if (cliente == null) {
				System.out.println("Cliente no encontrado");
			} else {
				mostrarDatosCliente(cliente);
			}

		} while (!confirmarRegresoMenu());
	}

	private Cliente buscarClientePorId(int id) {
		for (Cliente cliente : clientes) {
			if (cliente.getId() == id) {
				return cliente;
			}
		}

		return null;
	}

	// Metodo Eliminar Cliente
	public void eliminarCliente() {
		do {
			System.out.println("===== ELIMINAR CLIENTE =====");

			if (!hayClientesRegistrados()) {
				return;
			}

			Cliente cliente;

			while (true) {
				int id = solicitarId();

				cliente = buscarClientePorId(id);

				if (cliente == null) {
				    System.out.println("Cliente no encontrado");

				    if (confirmarRegresoMenu()) {
				        return;
				    }
				} else {
				    mostrarDatosCliente(cliente);
				    break;
				}
			}

			while (true) {
				System.out.println("¿Deseas eliminar este cliente? (Si/No):");

				String respuesta = teclado.nextLine().trim();

				if (respuesta.equalsIgnoreCase("Si") || respuesta.equalsIgnoreCase("Sí")) {
					clientes.remove(cliente);

					System.out.println("Cliente eliminado correctamente");

					break;
				}

				if (respuesta.equalsIgnoreCase("No")) {
					System.out.println("Eliminación cancelada");

					break;
				}

				System.out.println("Respuesta no válida. Introduce Si o No");
			}

			if (!hayClientesRegistrados()) {
				return;
			}

		} while (!confirmarRegresoMenu());
	}

	// Metodos de apartado Modificar Cliente
	public void modificarCliente() {
		System.out.println("==== MODIFICAR CLIENTE ====");
		if (!hayClientesRegistrados()) {
			return;
		}

		Cliente cliente;

		while (true) {
			int id = solicitarId();

			cliente = buscarClientePorId(id);

			if(cliente == null)
			{
			    System.out.println("Cliente no encontrado");

			    if(confirmarRegresoMenu())
			    {
			        return;
			    }
			}
			else
			{
			    mostrarDatosCliente(cliente);
			    break;
			}
		}

		while (true) {
			listadoModificar();
			int opcion = opcion();

			switch (opcion) {
			case 1:
				String nombre = solicitarNombre();
				cliente.setNombre(nombre);
				break;

			case 2:
				String apellido = solicitarApellido();
				cliente.setApellido(apellido);
				break;

			case 3:
				int edad = solicitarEdad();
				cliente.setEdad(edad);
				break;

			case 4:
				String correo = solicitarCorreo();
				cliente.setCorreo(correo);
				break;

			case 5:
				String telefono = solicitarTelefono();
				cliente.setTelefono(telefono);
				break;
			case 6:
				mostrarDatosCliente(cliente);
				System.out.println("Cambios guardados");
				return;

			default:
				System.out.println("Opción no válida. Elige del 1 al 6");
			}
		}
	}

	// Metodo de opciones para modificarClientes de la clase GestorCliente y
	// elegirOpcion de la clase Menu
	public int opcion() {
		while (true) {
			System.out.println("Introducir opción:");
			String entrada = teclado.nextLine().trim();

			if (entrada.isEmpty()) {
				System.out.println("La opción no puede estar vacía");
				continue;
			}

			int opcion;

			try {
				opcion = Integer.parseInt(entrada);
				return opcion;
			} catch (NumberFormatException e) {
				System.out.println("Debes introducir un número entero válido");
				continue;
			}
		}
	}

	// Listado para las opciones de modificación del cliente
	private void listadoModificar() {
		System.out.println("===== MENÚ MODIFICAR =====");
		System.out.println("1. Modificar nombre");
		System.out.println("2. Modificar apellido");
		System.out.println("3. modificar edad");
		System.out.println("4. modificar correo");
		System.out.println("5. modificar telefono");
		System.out.println("6. Guardar modificación");
		System.out.println("============================");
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

	// Confirmación de regreso al menú principal de la clase Menu
	private boolean confirmarRegresoMenu() {
		while (true) {
			System.out.println("¿Deseas regresar al menú principal? (Si/No):");

			String respuesta = teclado.nextLine().trim();

			if (respuesta.equalsIgnoreCase("Si") || respuesta.equalsIgnoreCase("Sí")) {
				return true;
			}

			if (respuesta.equalsIgnoreCase("No")) {
				return false;
			}

			System.out.println("Respuesta no válida. Introduce Si o No");
		}
	}

	// Valida la existencia de los clientes de la lista
	private boolean hayClientesRegistrados() {
		if (clientes.isEmpty()) {
			System.out.println("No hay clientes registrados");
			return false;
		}

		return true;
	}
}
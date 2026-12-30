package vista;

import java.util.Scanner;

import servicio.GestorCliente;

public class Menu {
	private final Scanner teclado = new Scanner(System.in);

	private final GestorCliente gestor = new GestorCliente();

	private final VistaCliente vistaCliente = new VistaCliente(teclado);

	public void mostrarMenu() {
	    try {
	        elegirOpcion();
	    } finally {
	        teclado.close();
	    }
	}

	private void elegirOpcion() {
		while (true) {
			listadoMenu();
			int opcion = vistaCliente.opcion();

			switch (opcion) {
			case 1:
				vistaCliente.registrarCliente(gestor);
				break;

			case 2:
				vistaCliente.consultarClientes(gestor);
				break;

			case 3:
				vistaCliente.buscarCliente(gestor);
				break;

			case 4:
				vistaCliente.modificarCliente(gestor);
				break;

			case 5:
				vistaCliente.eliminarCliente(gestor);
				break;

			case 6:
				System.out.println("Saliendo del programa");
				return;

			default:
				System.out.println("Opción no válida. Elige del 1 al 6");
			}
		}
	}

	private void listadoMenu() {
		System.out.println("===== MENÚ DE CLIENTES =====");
		System.out.println("1. Registrar cliente");
		System.out.println("2. Consultar clientes");
		System.out.println("3. Buscar cliente");
		System.out.println("4. Modificar cliente");
		System.out.println("5. Eliminar cliente");
		System.out.println("6. Salir");
		System.out.println("============================");
	}
}

package servicio;

import java.util.ArrayList;
import java.util.List;

import modelo.Cliente;

public class GestorCliente {
	private final List<Cliente> clientes = new ArrayList<>();

	public void registrarCliente(Cliente cliente) {
		validarCliente(cliente, "No se puede registrar: el cliente es nulo");

		if (clientes.contains(cliente)) {
			throw new IllegalArgumentException("El cliente ya está registrado");
		}

		clientes.add(cliente);
	}

	public boolean eliminarCliente(Cliente cliente) {
		validarCliente(cliente, "No se puede eliminar: el cliente es nulo");

		return clientes.remove(cliente);
	}

	public int obtenerTotalClientes() {
		return clientes.size();
	}

	public List<Cliente> obtenerClientes() {
		return new ArrayList<>(clientes);
	}

	public Cliente buscarClientePorId(int id) {
		for (Cliente cliente : clientes) {
			if (cliente.getId() == id) {
				return cliente;
			}
		}

		return null;
	}

	public boolean existenClientes() {
		return !clientes.isEmpty();
	}

	public void modificarNombre(Cliente cliente, String nombre) {
		validarCliente(cliente, "No se puede modificar el nombre: el cliente es nulo");

		validarClienteRegistrado(cliente);

		cliente.setNombre(nombre);
	}

	public void modificarApellido(Cliente cliente, String apellido) {
		validarCliente(cliente, "No se puede modificar el apellido: el cliente es nulo");

		validarClienteRegistrado(cliente);

		cliente.setApellido(apellido);
	}

	public void modificarEdad(Cliente cliente, int edad) {
		validarCliente(cliente, "No se puede modificar la edad: el cliente es nulo");

		validarClienteRegistrado(cliente);

		cliente.setEdad(edad);
	}

	public void modificarCorreo(Cliente cliente, String correo) {
		validarCliente(cliente, "No se puede modificar el correo: el cliente es nulo");

		validarClienteRegistrado(cliente);

		cliente.setCorreo(correo);
	}

	public void modificarTelefono(Cliente cliente, String telefono) {
		validarCliente(cliente, "No se puede modificar el teléfono: el cliente es nulo");

		validarClienteRegistrado(cliente);

		cliente.setTelefono(telefono);
	}

	private void validarCliente(Cliente cliente, String mensaje) {
		if (cliente == null) {
			throw new IllegalArgumentException(mensaje);
		}
	}

	private void validarClienteRegistrado(Cliente cliente) {
		if (!clientes.contains(cliente)) {
			throw new IllegalArgumentException("El cliente no está registrado");
		}
	}
}
package servicio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.List;

import modelo.Cliente;

public class GestorClienteTest
{
    private GestorCliente gestor;
    private Cliente cliente;

    @BeforeEach
    void prepararDatos()
    {
        gestor = new GestorCliente();
        cliente = new Cliente("Pedro", "Lopez", 25, "pedro@gmail.com", "1234567890");
    }
    
    @Test
    void validarRegistroCliente()
    {
        gestor.registrarCliente(cliente);
        
      //Valida Contenido
        assertEquals(1, gestor.obtenerTotalClientes());
        
      //Valida Referencias
        assertSame(cliente, gestor.obtenerClientes().get(0));
    }
    
    @Test
    void validarRegistroClienteNulo()
    {
        IllegalArgumentException excepcion = assertThrows( IllegalArgumentException.class, () -> gestor.registrarCliente(null));

        assertEquals("No se puede registrar: el cliente es nulo", excepcion.getMessage());

        assertEquals(0, gestor.obtenerTotalClientes());
    }
    
    @Test
    void validarRegistroClienteDuplicado()
    {
        gestor.registrarCliente(cliente);

        IllegalArgumentException excepcion = assertThrows( IllegalArgumentException.class, () -> gestor.registrarCliente(cliente));

        assertEquals("El cliente ya está registrado", excepcion.getMessage());

        assertEquals(1, gestor.obtenerTotalClientes());
    }
    
    @Test
    void validarConsultaClientesVacia()
    {
        assertTrue(gestor.obtenerClientes().isEmpty());
    }
    
    @Test
    void validarConsultaClientesRegistrados()
    {
        Cliente cliente2 = new Cliente("Javier", "Avila", 27, "javier@gmail.com", "0987654321");

        gestor.registrarCliente(cliente);
        gestor.registrarCliente(cliente2);

        assertEquals(2, gestor.obtenerClientes().size());
        assertSame(cliente, gestor.obtenerClientes().get(0));
        assertSame(cliente2, gestor.obtenerClientes().get(1));
    }
    
    @Test
    void validarProteccionListaOriginal()
    {
        gestor.registrarCliente(cliente);

        List<Cliente> copia = gestor.obtenerClientes();

        copia.clear();

        assertTrue(copia.isEmpty());
        assertEquals(1, gestor.obtenerTotalClientes());
    }
    
    @Test
    void validarBusquedaClientePorId()
    {
        gestor.registrarCliente(cliente);

        Cliente clienteEncontrado = gestor.buscarClientePorId(cliente.getId());

        assertSame(cliente, clienteEncontrado);
    }
    
    @Test
    void validarBusquedaClienteNoRegistrado()
    {
        Cliente cliente2 = new Cliente("Javier", "Avila", 27, "javier@gmail.com", "0987654321");

        gestor.registrarCliente(cliente);

        Cliente clienteEncontrado = gestor.buscarClientePorId(cliente2.getId());

        assertNull(clienteEncontrado);
    }
    
    @Test
    void validarBusquedaClienteListaVacia()
    {
        assertNull(gestor.buscarClientePorId(cliente.getId()));
    }
    
    @Test
    void validarNoExistenClientes()
    {
        assertFalse(gestor.existenClientes());
    }
    
    @Test
    void validarExistenClientes()
    {
        gestor.registrarCliente(cliente);

        assertTrue(gestor.existenClientes());
    }
    
    @Test
    void validarEliminacionClienteRegistrado()
    {
    	gestor.registrarCliente(cliente);
    	
    	assertTrue(gestor.eliminarCliente(cliente));
    	
    	assertEquals(0, gestor.obtenerTotalClientes());
    	
    	assertNull(gestor.buscarClientePorId(cliente.getId()));
    }
    
    @Test
    void validarEliminacionClienteNoRegistrado()
    {
        Cliente cliente2 = new Cliente("Javier", "Avila", 27, "javier@gmail.com", "0987654321");

        gestor.registrarCliente(cliente);

        assertFalse(gestor.eliminarCliente(cliente2));

        assertEquals(1, gestor.obtenerTotalClientes());

        assertSame(cliente, gestor.obtenerClientes().get(0));
    }
    
    @Test
    void validarEliminacionClienteNulo()
    {
        gestor.registrarCliente(cliente);

        IllegalArgumentException excepcion = assertThrows( IllegalArgumentException.class, () -> gestor.eliminarCliente(null));

        assertEquals("No se puede eliminar: el cliente es nulo", excepcion.getMessage());

        assertEquals(1, gestor.obtenerTotalClientes());
        
        assertSame(cliente, gestor.obtenerClientes().get(0));
    }
    
    @Test
    void validarModificacionNombre()
    {
        gestor.registrarCliente(cliente);

        gestor.modificarNombre(cliente, "Javier");

        assertEquals("Javier", cliente.getNombre());
    }
    
    @Test
    void validarModificacionNombreIncorrecto()
    {
        gestor.registrarCliente(cliente);

        assertThrows(IllegalArgumentException.class, () -> gestor.modificarNombre(cliente, "Javier123"));

        assertEquals("Pedro", cliente.getNombre());
    }
    
    @Test
    void validarModificacionNombreClienteNoRegistrado()
    {
        IllegalArgumentException excepcion = assertThrows( IllegalArgumentException.class, () -> gestor.modificarNombre(cliente, "Javier"));

        assertEquals("El cliente no está registrado", excepcion.getMessage());

        assertEquals("Pedro", cliente.getNombre());
    }
    
    @Test
    void validarModificacionNombreClienteNulo()
    {
        IllegalArgumentException excepcion = assertThrows( IllegalArgumentException.class, () -> gestor.modificarNombre(null, "Javier"));

        assertEquals("No se puede modificar el nombre: el cliente es nulo", excepcion.getMessage());
    }
    
    @Test
    void validarModificacionApellido()
    {
        gestor.registrarCliente(cliente);

        gestor.modificarApellido(cliente, "Avila");

        assertEquals("Avila", cliente.getApellido());
    }
    
    @Test
    void validarModificacionApellidoIncorrecto()
    {
        gestor.registrarCliente(cliente);

        assertThrows(IllegalArgumentException.class, () -> gestor.modificarApellido(cliente, "Avila123"));

        assertEquals("Lopez", cliente.getApellido());
    }
    
    @Test
    void validarModificacionApellidoClienteNoRegistrado()
    {
        IllegalArgumentException excepcion = assertThrows( IllegalArgumentException.class, () -> gestor.modificarApellido(cliente, "Avila"));

        assertEquals("El cliente no está registrado", excepcion.getMessage());

        assertEquals("Lopez", cliente.getApellido());
    }
    
    @Test
    void validarModificacionApellidoClienteNulo()
    {
        IllegalArgumentException excepcion = assertThrows( IllegalArgumentException.class, () -> gestor.modificarApellido(null, "Avila"));

        assertEquals("No se puede modificar el apellido: el cliente es nulo", excepcion.getMessage());
    }
    
    @Test
    void validarModificacionEdad()
    {
        gestor.registrarCliente(cliente);

        gestor.modificarEdad(cliente, 30);

        assertEquals(30, cliente.getEdad());
    }
    
    @Test
    void validarModificacionEdadIncorrecta()
    {
        gestor.registrarCliente(cliente);

        assertThrows(IllegalArgumentException.class, () -> gestor.modificarEdad(cliente, 17));

        assertEquals(25, cliente.getEdad());
    }
    
    @Test
    void validarModificacionEdadClienteNoRegistrado()
    {
        IllegalArgumentException excepcion = assertThrows( IllegalArgumentException.class, () -> gestor.modificarEdad(cliente, 30));

        assertEquals("El cliente no está registrado", excepcion.getMessage());

        assertEquals(25, cliente.getEdad());
    }
    
    @Test
    void validarModificacionEdadClienteNulo()
    {
        IllegalArgumentException excepcion = assertThrows( IllegalArgumentException.class, () -> gestor.modificarEdad(null, 30));

        assertEquals("No se puede modificar la edad: el cliente es nulo", excepcion.getMessage());
    }
    
    @Test
    void validarModificacionCorreo()
    {
        gestor.registrarCliente(cliente);

        gestor.modificarCorreo(cliente, "javier@gmail.com");

        assertEquals("javier@gmail.com", cliente.getCorreo());
    }
    
    @Test
    void validarModificacionCorreoIncorrecto()
    {
        gestor.registrarCliente(cliente);

        assertThrows(IllegalArgumentException.class, () -> gestor.modificarCorreo(cliente, "javier@@gmail.com"));

        assertEquals("pedro@gmail.com", cliente.getCorreo());
    }
    
    @Test
    void validarModificacionCorreoClienteNoRegistrado()
    {
        IllegalArgumentException excepcion = assertThrows( IllegalArgumentException.class, () -> gestor.modificarCorreo(cliente, "javier@gmail.com"));

        assertEquals("El cliente no está registrado", excepcion.getMessage());

        assertEquals("pedro@gmail.com", cliente.getCorreo());
    }
    
    @Test
    void validarModificacionCorreoClienteNulo()
    {
        IllegalArgumentException excepcion = assertThrows( IllegalArgumentException.class, () -> gestor.modificarCorreo(null, "javier@gmail.com"));

        assertEquals("No se puede modificar el correo: el cliente es nulo", excepcion.getMessage());
    }
    
    @Test
    void validarModificacionTelefono()
    {
        gestor.registrarCliente(cliente);

        gestor.modificarTelefono(cliente, "0987654321");

        assertEquals("0987654321", cliente.getTelefono());
    }
    
    @Test
    void validarModificacionTelefonoIncorrecto()
    {
        gestor.registrarCliente(cliente);

        assertThrows(IllegalArgumentException.class, () -> gestor.modificarTelefono(cliente, "123456789"));

        assertEquals("1234567890", cliente.getTelefono());
    }
    
    @Test
    void validarModificacionTelefonoClienteNoRegistrado()
    {
        IllegalArgumentException excepcion = assertThrows( IllegalArgumentException.class, () -> gestor.modificarTelefono(cliente, "0987654321"));

        assertEquals("El cliente no está registrado", excepcion.getMessage());

        assertEquals("1234567890", cliente.getTelefono());
    }
    
    @Test
    void validarModificacionTelefonoClienteNulo()
    {
        IllegalArgumentException excepcion = assertThrows( IllegalArgumentException.class, () -> gestor.modificarTelefono(null, "0987654321"));

        assertEquals("No se puede modificar el teléfono: el cliente es nulo", excepcion.getMessage());
    }
}
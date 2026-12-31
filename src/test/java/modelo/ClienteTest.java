package modelo;


import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClienteTest 
{

    @ParameterizedTest
    @ValueSource(ints = {18, 25, 120})
    void validarEdadCorrecta(int edad) 
    { 
    	assertDoesNotThrow(() -> Cliente.validarEdad(edad));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 17, 121})
    void validarEdadFueraDeRango(int edad) 
    {
        IllegalArgumentException excepcion = assertThrows( IllegalArgumentException.class, () -> Cliente.validarEdad(edad));

        assertEquals( "La edad debe estar entre 18 y 120 años", excepcion.getMessage());
    }
    
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void validarNombreNuloOVacio(String nombre)
    {
    	IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class, () -> Cliente.validarNombre(nombre));
    	
    	assertEquals("El nombre no puede ser nulo o vacío", excepcion.getMessage());
    }
    
    @ParameterizedTest
    @ValueSource(strings = {"Javier123", "123", "Javier@", "Juan--Carlos", "-Javier", "Javier-"})
    void validarNombreFormatoIncorrecto(String nombre)
    {
    	IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class, () -> Cliente.validarNombre(nombre));
    	
    	assertEquals("El nombre solo puede contener letras, espacios, guiones y apóstrofes correctamente ubicados", excepcion.getMessage());
    }
    
    @ParameterizedTest
    @ValueSource(strings = {"Javier", "Juan Carlos", "José", "Iñaki", "Jean-Pierre","D'Angelo", " Javier "})
    void validarNombreCorrecto(String nombre)
    {
    	assertDoesNotThrow(() -> Cliente.validarNombre(nombre));
    }
    
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void validarApellidoNuloOvacio(String apellido)
    {
    	IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class, () -> Cliente.validarApellido(apellido));
    	
    	assertEquals("El apellido no puede ser nulo o vacío", excepcion.getMessage());
    }
    
    @ParameterizedTest
    @ValueSource(strings = {"Felix123", "456", "Felix@" , "Felix--Uriarte", "-Felix", "Felix-"})
    void validarApellidoFormatoIncorrecto(String apellido)
    {
    	IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class, () -> Cliente.validarApellido(apellido));
    	
    	assertEquals("El apellido solo puede contener letras, espacios, guiones y apóstrofes correctamente ubicados", excepcion.getMessage());
    }
    
   @ParameterizedTest
   @ValueSource(strings = {"Felix", "Felix Aguirre", "Félix", "ñoño", "Felix-Aguilar", "D'Pierre", " Felix " })
   void validarApellidoCorrecto(String apellido)
   {
	   assertDoesNotThrow(() -> Cliente.validarApellido(apellido));
   }
   
   @ParameterizedTest
   @NullAndEmptySource
   @ValueSource(strings = {" ", "   "})
   void validarCorreoNuloOVacio(String correo)
   {
	  IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class, () -> Cliente.validarCorreo(correo));
	  
	  assertEquals("El correo no puede ser nulo o vacío", excepcion.getMessage());
   }
   
   @ParameterizedTest
   @ValueSource(strings = {"javiergmail.com", "javier@@gmail.com", "@gmail.com", "javier@", "javier@gmail", "javier..avila@gmail.com", "javier avila@gmail.com", "javier@-gmail.com"})
   void validarCorreoFormatoIncorrecto(String correo)
   {
	   IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class, () -> Cliente.validarCorreo(correo));
	   
	   assertEquals("El formato del correo electrónico no es válido", excepcion.getMessage());
   }
   
   @Test
   void validarCorreoLongitudLocalExcedida()
   {
       String correo = "a".repeat(65) + "@gmail.com";

       IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class, () -> Cliente.validarCorreo(correo));

       assertEquals("La parte anterior al @ no puede superar los 64 caracteres", excepcion.getMessage());
   }
   
   @Test
   void validarCorreoLongitudExcedida()
   {
	   String correo = "a".repeat(64) + "@" + "b".repeat(63) + "." + "c".repeat(63) + "." + "d".repeat(58) + ".com";

       IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class, () -> Cliente.validarCorreo(correo));

       assertEquals("El correo no puede superar los 254 caracteres", excepcion.getMessage());
   }
   
   
   
   @ParameterizedTest
   @ValueSource(strings = { "javier@gmail.com", "javier.avila@gmail.com", "javier123@gmail.com", "javier_avila@gmail.com", "javier+qa@gmail.com", "javier-avila@gmail.com",
		   					"javier@correo.gmail.com", " javier@gmail.com " })
   void validarCorreoCorrecto(String correo)
   {
	   assertDoesNotThrow(() -> Cliente.validarCorreo(correo));
   }
   
   @Test
   void validarCorreoLongitudLocalPermitida()
   {
	   String correo = "a".repeat(64) + "@gmail.com";
	   
	   assertDoesNotThrow(() -> Cliente.validarCorreo(correo));
   }
   
   @Test
   void validarCorreoLongitudTotalPermitida()
   {
	   String correo = "a".repeat(64) + "@" + "b".repeat(63) + "." + "c".repeat(63) + "." + "d".repeat(57) + ".com";
	   
	   assertDoesNotThrow(() -> Cliente.validarCorreo(correo));
   }
   
   @ParameterizedTest
   @NullAndEmptySource
   @ValueSource(strings = {" ", "   "})
   void validarTelefonoNuloOVacio(String telefono)
   {
	   IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class, () -> Cliente.validarTelefono(telefono));
	   
	   assertEquals("El teléfono no puede ser nulo o vacío", excepcion.getMessage());
   }
   
   @ParameterizedTest
   @ValueSource(strings = { "667418195s", "abcdefghij", "123-456789", "123 456789", "+123456789", "123456789@" })
   void validarTelefonoFormatoIncorrecto(String telefono)
   {
	   IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class, () -> Cliente.validarTelefono(telefono));
	   
	   assertEquals("El teléfono solo puede contener números", excepcion.getMessage());
   }
   
   @ParameterizedTest
   @ValueSource(strings = {"123456789", "12345678901"})
   void validarTelefonoLongitudIncorrecta(String telefono)
   {
       IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class, () -> Cliente.validarTelefono(telefono));

       assertEquals("El teléfono debe contener exactamente 10 dígitos", excepcion.getMessage());
   }
   
   @ParameterizedTest
   @ValueSource(strings = { "1234567890", "0123456789", " 1234567890 " })
   void validarTelefonoCorrecto(String telefono)
   {
       assertDoesNotThrow(() -> Cliente.validarTelefono(telefono));
   }
   
   @Test
   void validarSetNombre()
   {
	   Cliente cliente = new Cliente("Pedro", "Lopez", 25, "pedro@example.com", "1234567890");

	    cliente.setNombre(" Javier ");

	    assertEquals("Javier", cliente.getNombre());
   }
   
   @Test
   void validarSetNombreIncorrecto()
   {
	   Cliente cliente = new Cliente("Pedro", "Lopez", 25, "pedro@gmail.com","1234567890");
	   
	   assertThrows(IllegalArgumentException.class, () -> cliente.setNombre("Javier123"));
	   
	   assertEquals("Pedro", cliente.getNombre());
   }
   
   @Test
   void validarSetApellido()
   {
	   Cliente cliente = new Cliente("Pedro", "Lopez", 25, "pedro@example.com", "1234567890");

	    cliente.setApellido(" Felix ");

	    assertEquals("Felix", cliente.getApellido());
   }
   
   @Test
   void validarSetApellidoIncorrecto()
   {
	   Cliente cliente = new Cliente("Pedro", "Lopez", 25, "pedro@gmail.com","1234567890");
	   
	   assertThrows(IllegalArgumentException.class, () -> cliente.setApellido("Lopez123"));
	   
	   assertEquals("Lopez", cliente.getApellido());
   }   
   
   @Test
   void validarSetEdad()
   {
	   Cliente cliente = new Cliente("Pedro", "Lopez", 25, "pedro@gmail.com","1234567890");
	   
	   cliente.setEdad(18);
	   
	   assertEquals(18, cliente.getEdad());
	   
   }

   @Test
   void validarSetEdadIncorrecta()
   {
	   Cliente cliente = new Cliente("Pedro", "Lopez", 25, "pedro@gmail.com","1234567890");
	   
	   assertThrows(IllegalArgumentException.class, () -> cliente.setEdad(17));
	   
	   assertEquals(25, cliente.getEdad());
   }
   
   @Test
   void validarSetCorreo()
   {
       Cliente cliente = new Cliente("Pedro", "Lopez", 25, "pedro@gmail.com", "1234567890");

       cliente.setCorreo(" javier@gmail.com ");

       assertEquals("javier@gmail.com", cliente.getCorreo());
   }
   
   @Test
   void validarSetCorreoIncorrecto()
   {
       Cliente cliente = new Cliente("Pedro", "Lopez", 25, "pedro@gmail.com", "1234567890");

       assertThrows(IllegalArgumentException.class, () -> cliente.setCorreo("javier@@gmail.com"));

       assertEquals("pedro@gmail.com", cliente.getCorreo());
   }
   
   @Test
   void validarSetTelefono()
   {
       Cliente cliente = new Cliente("Pedro", "Lopez", 25, "pedro@gmail.com", "1234567890");

       cliente.setTelefono(" 0987654321 ");

       assertEquals("0987654321", cliente.getTelefono());
   }
   
   @Test
   void validarSetTelefonoIncorrecto()
   {
       Cliente cliente = new Cliente("Pedro", "Lopez", 25, "pedro@gmail.com", "1234567890");

       assertThrows(IllegalArgumentException.class, () -> cliente.setTelefono("123456789"));

       assertEquals("1234567890", cliente.getTelefono());
   }
   
   @Test
   void validarConstructorCorrecto()
   {
       Cliente cliente = new Cliente("Pedro", "Lopez", 25, "pedro@gmail.com", "1234567890");

       assertEquals("Pedro", cliente.getNombre());
       assertEquals("Lopez", cliente.getApellido());
       assertEquals(25, cliente.getEdad());
       assertEquals("pedro@gmail.com", cliente.getCorreo());
       assertEquals("1234567890", cliente.getTelefono());
   }
   
   @Test
   void validarConstructorNombreIncorrecto()
   {
       assertThrows(IllegalArgumentException.class, () -> new Cliente("Pedro123", "Lopez", 25, "pedro@gmail.com", "1234567890") );
   }
   
   @Test
   void validarConstructorApellidoIncorrecto()
   {
       assertThrows(IllegalArgumentException.class, () -> new Cliente("Pedro", "Lopez123", 25, "pedro@example.com", "1234567890") );
   }

   @Test
   void validarConstructorEdadIncorrecta()
   {
       assertThrows(IllegalArgumentException.class, () -> new Cliente("Pedro", "Lopez", 17, "pedro@example.com", "1234567890") );
   }

   @Test
   void validarConstructorCorreoIncorrecto()
   {
       assertThrows(IllegalArgumentException.class, () -> new Cliente("Pedro", "Lopez", 25, "pedro@@example.com", "1234567890") );
   }

   @Test
   void validarConstructorTelefonoIncorrecto()
   {
       assertThrows(IllegalArgumentException.class, () -> new Cliente("Pedro", "Lopez", 25, "pedro@example.com", "123456789") );
   }
   
   @Test
   void validarIdAutoincremental()
   {
       Cliente cliente1 = new Cliente("Pedro", "Lopez", 25, "pedro@example.com", "1234567890");

       Cliente cliente2 = new Cliente("Javier", "Avila", 27, "javier@example.com", "0987654321");

       assertEquals(cliente1.getId() + 2, cliente2.getId());
   }
   
   @Test
   void validarIdDespuesDeConstructorIncorrecto()
   {
       Cliente cliente1 = new Cliente("Pedro", "Lopez", 25, "pedro@example.com", "1234567890");

       assertThrows(IllegalArgumentException.class, () -> new Cliente("Pedro123", "Lopez", 25, "pedro@example.com", "1234567890") );

       Cliente cliente2 = new Cliente("Javier", "Avila", 27, "javier@example.com", "0987654321");

       assertEquals(cliente1.getId() + 1, cliente2.getId());
   }
}
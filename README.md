
# Sistema de Gestión de Clientes - Java

## Descripción

Aplicación de consola desarrollada en Java para administrar clientes mediante operaciones CRUD, aplicando conceptos de programación orientada a objetos, validación de datos, manejo de excepciones y reutilización de código.

## Objetivo

Desarrollar un sistema funcional que permita fortalecer los conocimientos de Java, aplicar buenas prácticas de programación y establecer una base para futuras implementaciones con bases de datos y servicios REST.

## Funcionalidades

- Registrar clientes.
- Consultar todos los clientes registrados.
- Buscar clientes mediante su ID.
- Modificar los datos de un cliente.
- Eliminar clientes con confirmación previa.
- Generar identificadores automáticamente.
- Validar los datos ingresados.
- Controlar entradas incorrectas mediante excepciones.

## Tecnologías utilizadas

- Java 21.
- Eclipse IDE.
- Java Collections Framework.
- Git y GitHub para el control de versiones.

## Estructura del proyecto

```text
Cliente/
├── src/
│   ├── app/
│   │   └── Main.java
│   ├── modelo/
│   │   └── Cliente.java
│   ├── servicio/
│   │   └── GestorCliente.java
│   └── vista/
│       └── Menu.java
├── README.md
└── .gitignore
```

## Conceptos aplicados

- Programación orientada a objetos (POO).
- Encapsulamiento.
- Clases, objetos y constructores.
- Getters y setters.
- Atributos y métodos estáticos.
- Uso de final.
- Manejo de excepciones.
- Expresiones regulares.
- Colecciones mediante List y ArrayList.
- Inyección de dependencias mediante constructor.
- Estructuras de control y ciclos.
- Principio DRY (Don't Repeat Yourself).

## Validaciones implementadas

| Campo | Validación |
|---|---|
| ID | Autoincremental y no modificable |
| Nombre | Obligatorio, letras y separadores permitidos |
| Apellido | Obligatorio, letras y separadores permitidos |
| Edad | Número entero entre 18 y 120 años |
| Correo | Formato y longitud permitidos |
| Teléfono | Exactamente 10 dígitos |

## Pruebas realizadas

Se realizaron pruebas funcionales y de regresión de forma manual, contemplando:

- Escenarios positivos y negativos.
- Validación de campos obligatorios.
- Valores fuera de rango.
- Entradas incorrectas.
- Búsqueda de clientes inexistentes.
- Modificación de datos.
- Confirmación y cancelación de eliminaciones.
- Navegación entre las opciones del menú.

## Instrucciones de ejecución

1. Contar con Java JDK 21.
2. Descargar o clonar el repositorio.
3. Importar el proyecto en Eclipse IDE.
4. Abrir la clase Main.java del paquete app.
5. Ejecutar como Java Application.

## Limitaciones actuales

- Los datos se almacenan temporalmente en memoria.
- La información se pierde al finalizar la aplicación.
- No cuenta con una base de datos.
- No cuenta con una interfaz gráfica.
- No se verifica la existencia real de los correos electrónicos.
- No se controla el fin inesperado de la entrada de consola (EOF).

## Mejoras futuras

- Refactorización del código.
- Separación de responsabilidades.
- Automatización de pruebas con JUnit.
- Persistencia de datos con PostgreSQL y JDBC.
- Desarrollo de una API REST con Spring Boot.

## Versión

V1.0.0 - Sistema CRUD de clientes en consola.

## Autor

Javier Avila

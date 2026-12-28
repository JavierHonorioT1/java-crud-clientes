
# Sistema de Gestión de Clientes - Java

![Java](https://img.shields.io/badge/Java-21-orange)
![Version](https://img.shields.io/badge/Version-1.1.0-blue)
![Estado](https://img.shields.io/badge/Estado-En%20desarrollo-green)

## Descripción

Aplicación de consola desarrollada en Java para administrar clientes mediante operaciones CRUD, aplicando programación orientada a objetos, validación de datos, manejo de excepciones, programación defensiva y separación de responsabilidades.

## Objetivo

Desarrollar un sistema funcional que permita fortalecer los conocimientos de Java, aplicar buenas prácticas de programación y establecer una base para futuras implementaciones con pruebas automatizadas, bases de datos y servicios REST.

## Funcionalidades

- Registrar clientes.
- Consultar todos los clientes registrados.
- Buscar clientes mediante su ID.
- Modificar los datos de un cliente.
- Eliminar clientes con confirmación previa.
- Generar identificadores automáticamente.
- Validar los datos ingresados.
- Controlar entradas incorrectas mediante excepciones.
- Permitir la recuperación ante entradas inválidas.
- Controlar el fin de la entrada de consola (EOF).
- Gestionar el cierre del recurso Scanner.

## Tecnologías utilizadas

- Java 21.
- Eclipse IDE.
- Java Collections Framework.
- Java Functional Interfaces.
- Git y GitHub para el control de versiones.
- Markdown para la documentación técnica.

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
│       ├── Menu.java
│       └── VistaCliente.java
├── docs/
│   └── testing/
│       ├── PRUEBAS.md
│       └── evidencias/
├── README.md
└── .gitignore
```

## Arquitectura y responsabilidades

| Clase | Responsabilidad |
|---|---|
| Main | Punto de entrada y control de finalización por EOF. |
| Menu | Presentación del menú, navegación y gestión del recurso Scanner. |
| VistaCliente | Captura de datos, interacción con el usuario y presentación de resultados. |
| GestorCliente | Administración de clientes y operaciones CRUD. |
| Cliente | Modelo de datos, encapsulamiento y validación de atributos. |

La arquitectura busca reducir el acoplamiento entre responsabilidades, facilitar el mantenimiento y favorecer la reutilización del código.

## Conceptos aplicados

- Programación orientada a objetos (POO).
- Encapsulamiento.
- Clases, objetos y constructores.
- Getters y setters.
- Atributos y métodos estáticos.
- Uso de final.
- Manejo y propagación de excepciones.
- Bloques try, catch y finally.
- Expresiones regulares.
- Colecciones mediante List y ArrayList.
- Inyección de dependencias mediante constructor.
- Interfaces funcionales mediante Consumer.
- Expresiones lambda.
- Referencias a métodos.
- Sobrecarga de métodos.
- Estructuras de control y ciclos.
- Programación defensiva.
- Principio Fail Fast.
- Principio DRY (Don't Repeat Yourself).
- Principio SRP (Single Responsibility Principle).

## Validaciones implementadas

| Campo | Validación |
|---|---|
| ID | Autoincremental y no modificable. |
| Nombre | Obligatorio, letras y separadores permitidos. |
| Apellido | Obligatorio, letras y separadores permitidos. |
| Edad | Número entero entre 18 y 120 años. |
| Correo | Validación de formato y longitud. |
| Teléfono | Exactamente 10 dígitos. |
| Opciones del menú | Números enteros dentro del rango permitido. |
| Confirmaciones | Respuestas Sí o No. |
| ID de búsqueda | Número entero mayor a cero. |

## Programación defensiva y manejo de excepciones

Se incorporaron mecanismos para proteger la integridad del sistema y controlar situaciones inesperadas:

- Validación de referencias nulas.
- Prevención del registro repetido de una misma instancia de Cliente.
- Validación de pertenencia del cliente antes de modificar sus datos.
- Protección de la estructura interna de la colección mediante una copia de la lista.
- Control de entradas numéricas incorrectas.
- Centralización de la lectura de datos.
- Propagación y manejo del fin de entrada de consola (EOF).
- Cierre del recurso Scanner mediante finally.

## Pruebas realizadas

Se realizaron pruebas funcionales y de regresión manuales, contemplando escenarios representativos de las siguientes funcionalidades:

- Registro de clientes.
- Validación de campos obligatorios.
- Entradas incorrectas y valores fuera de rango.
- Generación autoincremental de identificadores.
- Consulta de clientes.
- Búsqueda de clientes existentes e inexistentes.
- Modificación de datos.
- Confirmación y cancelación de eliminaciones.
- Integridad de los datos después de las operaciones CRUD.
- Navegación entre las opciones del menú.
- Finalización normal de la aplicación.

Los resultados de la regresión funcional se encuentran documentados junto con sus evidencias de ejecución.

**[Consultar informe de pruebas y evidencias](docs/testing/PRUEBAS.md)**

La cobertura documentada es representativa y no constituye una certificación exhaustiva del sistema.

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
- No se verifica la existencia real de los correos electrónicos ni de los números telefónicos.
- No se exige unicidad de correos electrónicos ni teléfonos.
- No cuenta actualmente con pruebas automatizadas.

## Mejoras futuras

- Implementación de pruebas unitarias con JUnit.
- Implementación de Mockito cuando existan dependencias que requieran simulación.
- Medición de cobertura de código.
- Automatización de pruebas mediante GitHub Actions.
- Persistencia de datos con PostgreSQL y JDBC.
- Desarrollo de una API REST con Spring Boot.
- Automatización de pruebas de servicios REST.

## Historial de versiones

### v1.1.0 - Refactorización y calidad del código

- Separación de responsabilidades mediante SRP.
- Incorporación de la clase VistaCliente.
- Reutilización de código mediante interfaces funcionales.
- Fortalecimiento de la programación defensiva.
- Mejoras en el manejo y propagación de excepciones.
- Control del fin de entrada de consola (EOF).
- Gestión del cierre del recurso Scanner.
- Revisión estática del código.
- Documentación de la regresión funcional con evidencias.

### v1.0.0 - Implementación inicial

- Sistema CRUD de clientes en consola.
- Validación de datos.
- Generación automática de identificadores.
- Almacenamiento mediante ArrayList.
- Manejo básico de excepciones.

## Autor

Javier Avila

# Sistema de Gestión de Clientes - Java

![Java](https://img.shields.io/badge/Java-21-orange)
![Version](https://img.shields.io/badge/Version-1.3.0-blue)
![Maven](https://img.shields.io/badge/Maven-build-blue)
![CI](https://github.com/JavierHonorioT1/java-crud-clientes/actions/workflows/ci.yml/badge.svg?branch=main)
![Estado](https://img.shields.io/badge/Estado-En%20desarrollo-green)
![JUnit](https://img.shields.io/badge/JUnit-5-green)
![Pruebas](https://img.shields.io/badge/Pruebas-132%2F132-brightgreen)
![Cobertura](https://img.shields.io/badge/Cobertura%20modelo%20y%20servicio-100%25-brightgreen)

## Descripción

Aplicación de consola desarrollada en Java para administrar clientes mediante operaciones CRUD, aplicando programación orientada a objetos, validación de datos, manejo de excepciones, programación defensiva, separación de responsabilidades, pruebas unitarias automatizadas e integración continua.

## Objetivo

Desarrollar un sistema funcional que permita fortalecer los conocimientos de Java, aplicar buenas prácticas de programación, implementar pruebas automatizadas y establecer una base para futuras implementaciones con bases de datos, servicios REST y pruebas de integración.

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
- JUnit 5 para pruebas unitarias automatizadas.
- JaCoCo para la medición de cobertura de código.
- EclEmma para el análisis visual de cobertura en Eclipse.
- Git y GitHub para el control de versiones.
- Apache Maven para la gestión de dependencias y construcción.
- Maven Surefire para la ejecución y reportes de pruebas.
- GitHub Actions y YAML para integración continua.
- Markdown para la documentación técnica.

## Estructura del proyecto

```text
java-crud-clientes/
├── .github/
│   └── workflows/
│       └── ci.yml
├── src/
│   ├── main/java/
│   │   ├── app/Main.java
│   │   ├── modelo/Cliente.java
│   │   ├── servicio/GestorCliente.java
│   │   └── vista/
│   │       ├── Menu.java
│   │       └── VistaCliente.java
│   └── test/java/
│       ├── modelo/ClienteTest.java
│       └── servicio/GestorClienteTest.java
├── docs/testing/
│   ├── PRUEBAS.md
│   ├── PRUEBAS_UNITARIAS.md
│   ├── INTEGRACION_CONTINUA.md
│   └── evidencias/
├── pom.xml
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
| ClienteTest | Pruebas unitarias del modelo y sus reglas de validación. |
| GestorClienteTest | Pruebas unitarias de las operaciones de gestión de clientes. |

La arquitectura busca reducir el acoplamiento entre responsabilidades, facilitar el mantenimiento y favorecer la reutilización del código.

Las pruebas automatizadas se mantienen separadas del código fuente de la aplicación.

## Conceptos aplicados

### Programación y arquitectura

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

### Automatización y calidad de software

- Pruebas unitarias con JUnit 5.
- Pruebas parametrizadas.
- Partición de equivalencia.
- Análisis de valores límite.
- Escenarios positivos y negativos.
- Patrón Arrange, Act, Assert (AAA).
- Aislamiento de pruebas mediante @BeforeEach.
- Validación de excepciones y mensajes de error.
- Comparación de valores y referencias de objetos.
- Verificación de la integridad de los datos.
- Medición de cobertura de instrucciones, ramas y líneas.

### Construcción e integración continua

- Gestión de dependencias y plugins mediante POM.
- Ciclo de vida de Maven.
- Workflows, jobs, runners y steps.
- Reportes automatizados y artefactos descargables.
- Verificaciones obligatorias y protección de ramas.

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

### Pruebas funcionales y de regresión manuales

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

**[Consultar informe de pruebas funcionales y evidencias](docs/testing/PRUEBAS.md)**

### Pruebas unitarias automatizadas

En la versión v1.2.0 se incorporaron pruebas unitarias mediante JUnit 5 para verificar el comportamiento de las clases Cliente y GestorCliente.

Las pruebas incluyen validaciones de atributos, constructores, identificadores autoincrementales, operaciones CRUD, manejo de excepciones y protección de la colección interna.

#### Distribución de pruebas

| Clase de pruebas | Pruebas |
|---|---:|
| ClienteTest | 98 |
| GestorClienteTest | 34 |
| **Total** | **132** |

#### Resultados de ejecución

| Indicador | Resultado |
|---|---:|
| Pruebas ejecutadas | 132 |
| Pruebas aprobadas | 132 |
| Pruebas fallidas | 0 |
| Errores | 0 |
| Porcentaje de aprobación | 100 % |
| Pruebas omitidas | 0 |

**Estado de ejecución: APROBADO.**

![Ejecución de pruebas JUnit](docs/testing/evidencias/EV-008-EjecucionJUnit.png)

### Cobertura de código

La cobertura actual se obtiene mediante JaCoCo y Maven. La versión anterior utilizó EclEmma en Eclipse.

| Paquete | Instrucciones | Ramas | Líneas |
|---|---:|---:|---:|
| modelo | 100 % | 100 % | 100 % |
| servicio | 100 % | 100 % | 100 % |

#### Cobertura acumulada dentro del alcance (Maven)

| Métrica | Elementos cubiertos | Cobertura |
|---|---:|---:|
| Instruction Coverage | 347/347 | 100 % |
| Branch Coverage | 40/40 | 100 % |
| Line Coverage | 103/103 | 100 % |

La cobertura general del código de producción es 36.26 % de instrucciones, 37.74 % de ramas y 33.44 % de líneas.

El 100 % de cobertura corresponde exclusivamente a los paquetes modelo y servicio.

Las clases Main, Menu y VistaCliente no forman parte del alcance de las pruebas unitarias automatizadas de esta versión.

El porcentaje de aprobación y la cobertura obtenida no garantizan la ausencia de defectos ni representan una validación exhaustiva de todos los escenarios posibles.

**[Consultar informe de pruebas unitarias, cobertura y evidencias](docs/testing/PRUEBAS_UNITARIAS.md)**

## Integración continua

El workflow `.github/workflows/ci.yml` ejecuta automáticamente `mvn -B clean verify` mediante GitHub Actions ante eventos `push` y `pull_request`, utilizando Java 21 en un runner Ubuntu.

Los reportes Surefire y JaCoCo se publican como artefactos descargables cuando están disponibles.

La rama `main` exige Pull Requests y verificaciones exitosas del job `build`. Se comprobó el bloqueo del merge mediante una prueba intencionalmente fallida y su desbloqueo tras restaurarla.

![Workflow exitoso](docs/testing/evidencias/EV-015-WorkflowExitoso.png)

**[Consultar informe de integración continua y evidencias](docs/testing/INTEGRACION_CONTINUA.md)**

## Instrucciones de ejecución

### Requisitos

- Java JDK 21.
- Apache Maven.
- Git (para clonar el repositorio).
- Eclipse IDE (opcional).

### Clonar y ejecutar la aplicación

```bash
git clone https://github.com/JavierHonorioT1/java-crud-clientes.git
cd java-crud-clientes
mvn -B compile
java -cp target/classes app.Main
```

En Eclipse, importar como Existing Maven Projects, seleccionar el proyecto y ejecutar `app.Main` como Java Application.

### Ejecutar pruebas unitarias

```bash
mvn -B clean test
```

### Construir y generar cobertura

```bash
mvn -B clean verify
```

Reportes generados:

- `target/surefire-reports/`: resultados TXT y XML.
- `target/site/jacoco/index.html`: reporte HTML de cobertura.
- `target/`: JAR generado durante package.

En Eclipse también es posible ejecutar JUnit y, si EclEmma está instalado, medir cobertura desde `src/test/java` mediante Coverage As > JUnit Test.

## Limitaciones actuales

- Los datos se almacenan temporalmente en memoria.
- La información se pierde al finalizar la aplicación.
- No cuenta con una base de datos.
- No cuenta con una interfaz gráfica.
- No se verifica la existencia real de los correos electrónicos ni de los números telefónicos.
- No se exige unicidad de correos electrónicos ni teléfonos.
- Las pruebas unitarias automatizadas se limitan a los paquetes modelo y servicio.
- No cuenta con pruebas automatizadas de la interfaz de consola.
- No cuenta con pruebas de integración.
- No se exige un porcentaje mínimo de cobertura.
- No se ha implementado despliegue continuo (CD).

## Mejoras futuras

- Implementación de Mockito cuando existan dependencias que requieran simulación.
- Persistencia de datos con PostgreSQL y JDBC.
- Desarrollo de una API REST con Spring Boot.
- Automatización de pruebas de servicios REST.
- Implementación de pruebas de integración.

## Historial de versiones

### v1.3.0 - Maven e integración continua

- Migración a la estructura estándar de Maven.
- Configuración de dependencias y plugins mediante pom.xml.
- Ejecución de las 132 pruebas mediante Maven y GitHub Actions.
- Generación automática de reportes Surefire y JaCoCo.
- Publicación de artefactos de ejecución.
- Protección de main mediante ruleset y verificaciones obligatorias.
- Validación del bloqueo y desbloqueo del merge.
- Documentación técnica y evidencias de integración continua.

### v1.2.0 - Automatización de pruebas unitarias

- Incorporación de JUnit 5.
- Creación de una estructura independiente para las pruebas.
- Implementación de ClienteTest con 98 pruebas.
- Implementación de GestorClienteTest con 34 pruebas.
- Aplicación de pruebas parametrizadas.
- Aplicación de técnicas de diseño de pruebas.
- Validación de excepciones e integridad de datos.
- Ejecución exitosa de 132 pruebas automatizadas.
- Incorporación de JaCoCo y EclEmma.
- Obtención del 100 % de cobertura de instrucciones, ramas y líneas en los paquetes modelo y servicio.
- Documentación técnica de las pruebas automatizadas.
- Incorporación de evidencias de ejecución y cobertura.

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

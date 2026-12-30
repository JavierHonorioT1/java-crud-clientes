
# Informe de pruebas unitarias automatizadas

## 1. Información general

- **Proyecto:** Sistema CRUD de clientes.
- **Versión:** v1.2.0.
- **Autor:** Javier Avila.
- **Fecha de ejecución:** 30 de diciembre de 2026.
- **Tipo de pruebas:** Pruebas unitarias automatizadas.

## 2. Objetivo

Implementar pruebas unitarias automatizadas para verificar el
correcto funcionamiento de las reglas de negocio, las validaciones
de datos y las operaciones de gestión de clientes.

La automatización permite detectar regresiones, comprobar el
comportamiento esperado del sistema y facilitar el mantenimiento
del código ante futuras modificaciones.

## 3. Alcance

Las pruebas se concentran en las siguientes clases:

| Clase | Paquete | Responsabilidad |
|---|---|---|
| Cliente | modelo | Validación y gestión de atributos del cliente |
| GestorCliente | servicio | Operaciones CRUD y gestión de clientes |

Las clases Main, Menu y VistaCliente quedan fuera del alcance
de esta suite de pruebas unitarias.

## 4. Herramientas utilizadas

- Java 21.
- Eclipse IDE.
- JUnit 5.
- EclEmma.
- JaCoCo.
- Git y GitHub.

## 5. Técnicas de diseño de pruebas

Durante la implementación se aplicaron las siguientes técnicas
y prácticas:

- Partición de equivalencia.
- Análisis de valores límite.
- Escenarios positivos y negativos.
- Validación de excepciones y mensajes de error.
- Validación de referencias de objetos.
- Verificación de la integridad de los datos.
- Pruebas parametrizadas.
- Aislamiento de escenarios mediante @BeforeEach.
- Patrón Arrange, Act, Assert (AAA).

### Anotaciones utilizadas

- @Test
- @ParameterizedTest
- @ValueSource
- @NullAndEmptySource
- @BeforeEach

### Aserciones utilizadas

- assertEquals
- assertThrows
- assertDoesNotThrow
- assertTrue
- assertFalse
- assertNull
- assertSame

## 6. Distribución de pruebas

### 6.1 ClienteTest

| Funcionalidad | Pruebas |
|---|---:|
| Validación de edad | 7 |
| Validación de nombre | 17 |
| Validación de apellido | 17 |
| Validación de correo electrónico | 24 |
| Validación de teléfono | 15 |
| Validación de setters y getters | 10 |
| Validación del constructor | 6 |
| Validación de ID autoincremental | 2 |
| **Total** | **98** |

### 6.2 GestorClienteTest

| Funcionalidad | Pruebas |
|---|---:|
| Registro de clientes | 3 |
| Consulta de clientes | 2 |
| Protección de la lista original | 1 |
| Existencia de clientes | 2 |
| Búsqueda de clientes | 3 |
| Eliminación de clientes | 3 |
| Modificación de nombre | 4 |
| Modificación de apellido | 4 |
| Modificación de edad | 4 |
| Modificación de correo | 4 |
| Modificación de teléfono | 4 |
| **Total** | **34** |

### 6.3 Resumen general

| Clase de pruebas | Total |
|---|---:|
| ClienteTest | 98 |
| GestorClienteTest | 34 |
| **Total de pruebas automatizadas** | **132** |

## 7. Resultados de ejecución

| Indicador | Resultado |
|---|---:|
| Pruebas ejecutadas | 132 |
| Pruebas aprobadas | 132 |
| Pruebas fallidas | 0 |
| Errores | 0 |
| Porcentaje de aprobación | 100 % |
| Tiempo de ejecución registrado | 0.35 segundos |

**Estado de ejecución: APROBADO.**

### Evidencia de ejecución

![Ejecución de pruebas unitarias](evidencias/EV-008-EjecucionJUnit.png)

## 8. Cobertura de código

La cobertura fue medida mediante EclEmma, utilizando JaCoCo
como motor de análisis.

Se evaluaron tres métricas:

- Instruction Coverage: cobertura de instrucciones.
- Branch Coverage: cobertura de ramas.
- Line Coverage: cobertura de líneas.

### 8.1 Cobertura de instrucciones

| Paquete | Cubiertas | Total | Cobertura |
|---|---:|---:|---:|
| modelo | 198 | 198 | 100 % |
| servicio | 149 | 149 | 100 % |
| **Total del alcance** | **347** | **347** | **100 %** |

![Cobertura de instrucciones](evidencias/EV-009-CoberturaInstrucciones.png)

### 8.2 Cobertura de ramas

| Paquete | Cubiertas | Total | Cobertura |
|---|---:|---:|---:|
| modelo | 28 | 28 | 100 % |
| servicio | 12 | 12 | 100 % |
| **Total del alcance** | **40** | **40** | **100 %** |

![Cobertura de ramas](evidencias/EV-010-CoberturaRamas.png)

### 8.3 Cobertura de líneas

| Paquete | Cubiertas | Total | Cobertura |
|---|---:|---:|---:|
| modelo | 60 | 60 | 100 % |
| servicio | 42 | 42 | 100 % |
| **Total del alcance** | **102** | **102** | **100 %** |

![Cobertura de líneas](evidencias/EV-011-CoberturaLineas.png)

### 8.4 Cobertura general del código fuente

| Métrica | Cobertura registrada en src |
|---|---:|
| Instrucciones | 34.7 % |
| Ramas | 37.7 % |
| Líneas | 31.5 % |

Estos resultados incluyen elementos que no forman parte del
alcance de las pruebas unitarias, así como código de prácticas
presente en el entorno local durante la medición.

El 100 % de cobertura obtenido corresponde exclusivamente a
los paquetes modelo y servicio, no a toda la aplicación.

## 9. Estructura de las pruebas

    test/
    ├── modelo/
    │   └── ClienteTest.java
    └── servicio/
        └── GestorClienteTest.java

Las pruebas se encuentran separadas del código fuente de la
aplicación para facilitar su organización y mantenimiento.

## 10. Instrucciones de ejecución

### Requisitos

- Java 21.
- Eclipse IDE.
- Biblioteca JUnit 5.
- EclEmma para el análisis de cobertura.

### Ejecutar las pruebas unitarias

1. Importar el proyecto en Eclipse.
2. Verificar que JUnit 5 esté configurado en el Java Build Path.
3. Localizar la carpeta test en Project Explorer.
4. Hacer clic derecho sobre la carpeta test.
5. Seleccionar Run As > JUnit Test.
6. Verificar los resultados en el panel JUnit.

### Ejecutar el análisis de cobertura

1. Hacer clic derecho sobre la carpeta test.
2. Seleccionar Coverage As > JUnit Test.
3. Abrir el panel Coverage.
4. Desplegar la carpeta src.
5. Consultar los paquetes modelo y servicio.
6. Seleccionar la métrica de cobertura correspondiente.

## 11. Limitaciones

- Las pruebas se concentran en la lógica de negocio.
- No se incluyen pruebas automatizadas de la interfaz de consola.
- No se incluyen pruebas de integración con bases de datos.
- No se incluyen pruebas de API ni de rendimiento.
- El tiempo de ejecución puede variar según el entorno.
- El 100 % de cobertura no garantiza la ausencia de defectos
  ni la validación de todos los escenarios posibles.

## 12. Conclusión

La implementación de pruebas unitarias automatizadas permitió
verificar satisfactoriamente el comportamiento de las clases
Cliente y GestorCliente.

Se ejecutaron 132 pruebas con un porcentaje de aprobación del
100 %, sin errores ni fallos.

Adicionalmente, se alcanzó el 100 % de cobertura de instrucciones,
ramas y líneas dentro del alcance definido.

Estos resultados establecen una base para la detección de
regresiones y la incorporación de futuras funcionalidades,
pruebas de integración y procesos de integración continua.

---

**Autor:** Javier Avila

**Versión:** v1.2.0

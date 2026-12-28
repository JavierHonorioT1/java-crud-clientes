# Informe de pruebas funcionales — v1.1.0

## Objetivo

Verificar las operaciones CRUD, las validaciones de entrada y la continuidad de los flujos después de la refactorización del sistema de gestión de clientes.

## Ambiente y alcance

- Java 21, Eclipse IDE, Windows.
- Rama: `refactor/v1.1.0`.
- Tipo: regresión funcional manual de aplicación de consola.
- Ejecuciones documentadas: 26 y 28 de diciembre de 2026.
- Almacenamiento en memoria; no se evalúa persistencia en base de datos.

## Resumen de resultados

| Funcionalidad | Escenarios observados | Estado |
|---|---|---|
| Registro | Datos válidos, dos registros consecutivos, ID incremental | Aprobado |
| Nombre y apellido | Entradas vacías, números, guiones consecutivos en nombre | Aprobado |
| Edad | Vacío, decimal, texto, 17 rechazado y 18 aceptado | Aprobado |
| Correo | Vacío y formatos incorrectos; formato válido aceptado | Aprobado |
| Teléfono | Vacío, longitud incorrecta y letras | Aprobado |
| Menú principal | Vacío, texto y opción fuera de rango | Aprobado |
| Consulta | Listado de dos clientes y consulta posterior a eliminación | Aprobado |
| Búsqueda | ID vacío, texto, inexistente y existente | Aprobado |
| Modificación | ID vacío e inexistente, cambio de nombre, conservación de otros datos | Aprobado |
| Submenú de modificación | Vacío, texto y opción fuera de rango | Aprobado |
| Eliminación | ID vacío e inexistente, cancelación y eliminación confirmada | Aprobado |
| Confirmaciones | Respuestas inválidas, afirmativas y negativas | Aprobado |
| Salida | Finalización normal mediante opción 6 | Aprobado |

## Evidencias de ejecución

### CP-001 — Registro exitoso

**Esperado:** registrar un cliente válido y asignar ID 1 en una ejecución nueva.

**Obtenido:** registro exitoso, ID 1 y total de un cliente.

![Registro exitoso](evidencias/CP-001.png)

### EV-001 — Validaciones de registro

**Esperado:** rechazar entradas incorrectas y solicitar nuevamente el campo sin terminar el programa.

**Obtenido:** se rechazan entradas inválidas de nombre, apellido, edad y correo; se aceptan el nombre con guion correctamente ubicado y la edad de 18 años.

![Validaciones de registro](evidencias/EV-001-ValidacionesRegistro.png)

### EV-002 — Registro consecutivo

**Esperado:** validar teléfono, registrar dos clientes con IDs distintos y rechazar confirmaciones y opciones inválidas.

**Obtenido:** registros con IDs 1 y 2; total de dos clientes; recuperación ante entradas incorrectas.

![Registro consecutivo](evidencias/EV-002-RegistroClientes.png)

### EV-003 — Consulta y búsqueda

**Esperado:** mostrar los clientes registrados y permitir reintentar una búsqueda incorrecta.

**Obtenido:** se muestran ambos clientes; se rechazan entradas vacías y no numéricas, se informa que el ID 5 no existe y se encuentra el ID 1.

![Consulta y búsqueda](evidencias/EV-003-ConsultaBusqueda.png)

### EV-004 — Búsqueda e inicio de modificación

**Esperado:** localizar el ID 2 y permitir modificar un cliente existente después de rechazar un ID inexistente.

**Obtenido:** búsqueda exitosa del ID 2, rechazo de ID vacío e inexistente e inicio del cambio de nombre.

![Búsqueda y modificación](evidencias/EV-004-BusquedaModificacion.png)

### EV-005 — Modificación de cliente

**Esperado:** rechazar opciones inválidas, guardar el nuevo nombre y conservar los demás datos.

**Obtenido:** el nombre del ID 2 cambia de pablo a felipe; se conservan ID, apellido, edad, correo y teléfono. Se muestra el mensaje de cambios guardados.

![Modificación de cliente](evidencias/EV-005-ModificacionCliente.png)

### EV-006 — Cancelación de eliminación

**Esperado:** rechazar un ID vacío o inexistente y conservar el cliente cuando se cancela la eliminación.

**Obtenido:** se rechazan las entradas incorrectas y se informa que la eliminación del ID 2 fue cancelada.

![Cancelación de eliminación](evidencias/EV-006-CancelacionEliminacion.png)

### EV-007 — Eliminación, consulta final y salida

**Esperado:** eliminar únicamente el cliente confirmado, conservar el otro y finalizar normalmente.

**Obtenido:** se elimina el ID 1; la consulta posterior muestra únicamente el ID 2 con el nombre modificado; la opción 6 termina el programa.

![Eliminación y salida](evidencias/EV-007-EliminacionSalida.png)

## Limitaciones de la cobertura documentada

Estas evidencias no demuestran todos los escenarios posibles. Quedan sin evidencia en este informe los límites de edad 120 y 121, los cambios efectivos de apellido, edad, correo y teléfono, las operaciones con lista vacía, el fin de entrada (EOF) y las validaciones defensivas directas de las clases. No se afirma cobertura exhaustiva ni automatizada.

## Conclusión

Las operaciones principales del CRUD fueron ejercitadas satisfactoriamente en los escenarios documentados. No se observaron defectos funcionales en las capturas revisadas. La aplicación permitió recuperarse de entradas incorrectas y conservar los datos esperados durante la ejecución.

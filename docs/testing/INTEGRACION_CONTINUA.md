

\# Integración Continua - Versión 1.3.0



\## 1. Información general



\- Proyecto: Sistema de Gestión de Clientes.

\- Versión: 1.3.0.

\- Fecha de validación: 30 de diciembre de 2026.

\- Autor: Javier Avila.

\- Rama de desarrollo: feature/v1.3.0.

\- Rama principal: main.

\- Pull Request: #3.



\## 2. Objetivo



Implementar un proceso de integración continua que permita compilar el

proyecto, ejecutar pruebas unitarias automatizadas, generar reportes

de resultados y cobertura de código, y proteger la rama principal

ante cambios que incumplan las verificaciones establecidas.



\## 3. Tecnologías utilizadas



| Tecnología | Propósito |

|---|---|

| Java 21 | Lenguaje de programación |

| Apache Maven | Gestión de dependencias y construcción |

| JUnit 5 | Pruebas unitarias automatizadas |

| Maven Surefire | Ejecución y generación de reportes de pruebas |

| JaCoCo | Análisis de cobertura de código |

| Git | Control de versiones |

| GitHub | Repositorio remoto |

| GitHub Actions | Integración continua |

| YAML | Configuración del workflow |

| Ubuntu | Entorno de ejecución remoto |



\## 4. Migración a Maven



Se realizó la migración del proyecto a la estructura estándar de Maven,

centralizando la configuración de dependencias y plugins mediante

el archivo pom.xml.



\### Estructura del proyecto



&#x20;   java-crud-clientes/

&#x20;   ├── .github/

&#x20;   │   └── workflows/

&#x20;   │       └── ci.yml

&#x20;   ├── docs/

&#x20;   │   └── testing/

&#x20;   ├── src/

&#x20;   │   ├── main/

&#x20;   │   │   └── java/

&#x20;   │   │       ├── app/

&#x20;   │   │       ├── modelo/

&#x20;   │   │       ├── servicio/

&#x20;   │   │       └── vista/

&#x20;   │   └── test/

&#x20;   │       └── java/

&#x20;   │           ├── modelo/

&#x20;   │           └── servicio/

&#x20;   ├── .gitignore

&#x20;   ├── pom.xml

&#x20;   └── README.md



\### Plugins configurados



| Plugin | Versión |

|---|---|

| Maven Compiler Plugin | 3.13.0 |

| Maven Surefire Plugin | 3.6.1 |

| JaCoCo Maven Plugin | 0.8.13 |



La migración permite ejecutar las pruebas sin depender directamente

de Eclipse IDE.



\## 5. Ejecución local



Para compilar, ejecutar las pruebas, empaquetar el proyecto y generar

los reportes de cobertura, se utiliza el siguiente comando:



&#x20;   mvn -B clean verify



\### Resultados



| Indicador | Resultado |

|---|---:|

| Pruebas ejecutadas | 132 |

| Pruebas aprobadas | 132 |

| Fallos | 0 |

| Errores | 0 |

| Pruebas omitidas | 0 |

| Porcentaje de aprobación | 100% |

| Estado de construcción | BUILD SUCCESS |



\### Evidencia



!\[Ejecución local con Maven](evidencias/EV-012-EjecucionMaven.png)



\## 6. Configuración de integración continua



Se implementó un workflow mediante GitHub Actions, ubicado en:



&#x20;   .github/workflows/ci.yml



El workflow se activa mediante los eventos:



\- push

\- pull\_request



\### Etapas del pipeline



1\. Preparación del Runner con Ubuntu.

2\. Descarga del código fuente.

3\. Configuración de Java 21 mediante Eclipse Temurin.

4\. Compilación y ejecución de pruebas mediante Maven.

5\. Almacenamiento de los reportes de Surefire.

6\. Almacenamiento de los reportes de JaCoCo.



\### Actions utilizadas



| Action | Versión |

|---|---|

| actions/checkout | v5 |

| actions/setup-java | v5 |

| actions/upload-artifact | v6 |



Se actualizaron las versiones de las Actions para resolver las

advertencias relacionadas con la obsolescencia de Node.js 20.



\## 7. Resultados de ejecución remota



Las pruebas unitarias fueron ejecutadas correctamente mediante

un Runner de GitHub Actions.



| Clase de pruebas | Ejecutadas | Aprobadas | Fallidas |

|---|---:|---:|---:|

| ClienteTest | 98 | 98 | 0 |

| GestorClienteTest | 34 | 34 | 0 |

| Total | 132 | 132 | 0 |



\### Evidencia



!\[Ejecución de pruebas en GitHub Actions](evidencias/EV-013-EjecucionGitHubActions.png)



\## 8. Cobertura de código



JaCoCo genera automáticamente un reporte de cobertura durante

la fase verify de Maven, cuando la construcción alcanza dicha fase.



\### Cobertura por paquete



| Paquete | Instrucciones | Ramas | Líneas |

|---|---:|---:|---:|

| modelo | 100% | 100% | 100% |

| servicio | 100% | 100% | 100% |

| vista | 0% | 0% | 0% |

| app | 0% | No aplica | 0% |



\### Cobertura general



| Indicador | Cubiertas | Totales | Cobertura |

|---|---:|---:|---:|

| Instrucciones | 347 | 957 | 36.26% |

| Ramas | 40 | 106 | 37.74% |

| Líneas | 103 | 308 | 33.44% |



El alcance de las pruebas unitarias corresponde a los paquetes

modelo y servicio.



Los paquetes app y vista no forman parte del alcance actual

de automatización.



Una cobertura del 100% no garantiza la ausencia de defectos

ni la validación de todos los escenarios posibles.



\### Evidencia



!\[Cobertura generada en GitHub Actions](evidencias/EV-014-CoberturaGitHubActions.png)



\## 9. Generación de artefactos



GitHub Actions almacena los reportes generados durante la ejecución

del pipeline como artefactos descargables.



| Artefacto | Contenido |

|---|---|

| reporte-surefire | Resultados de pruebas en formatos TXT y XML |

| reporte-jacoco | Reportes de cobertura de código |



Los reportes pueden consultarse desde el historial de ejecuciones

de GitHub Actions durante su periodo de retención.



\### Evidencia



!\[Workflow exitoso y artefactos](evidencias/EV-015-WorkflowExitoso.png)



\## 10. Protección de la rama principal



Se configuró un ruleset denominado Proteccion rama main.



\### Reglas implementadas



\- Restricción de eliminación de la rama principal.

\- Bloqueo de force pushes.

\- Pull Request obligatorio antes de realizar un merge.

\- Verificación obligatoria del job build.

\- Actualización de la rama antes de realizar el merge.



Se establecieron cero aprobaciones humanas obligatorias debido

a que el proyecto es desarrollado individualmente.



\## 11. Validación negativa del pipeline



\### Objetivo



Comprobar que un cambio con pruebas unitarias fallidas no pueda

integrarse mediante un Pull Request a la rama principal.



\### Procedimiento



Se modificó intencionalmente la aserción del método

validarIdAutoincremental de ClienteTest.



Aserción original:



&#x20;   assertEquals(cliente1.getId() + 1, cliente2.getId());



Aserción modificada:



&#x20;   assertEquals(cliente1.getId() + 2, cliente2.getId());



Posteriormente se realizó un commit y push a la rama de desarrollo.



\### Resultados



| Indicador | Resultado |

|---|---|

| Pruebas ejecutadas | 132 |

| Pruebas aprobadas | 131 |

| Pruebas fallidas | 1 |

| Errores | 0 |

| Pruebas omitidas | 0 |

| Estado de construcción | BUILD FAILURE |

| Estado del pipeline | Failure |

| Merge del Pull Request | Bloqueado |



\### Evidencia



!\[Bloqueo del merge ante pruebas fallidas](evidencias/EV-016-BloqueoMerge.png)



\## 12. Validación de recuperación del pipeline



Se restauró la aserción original y se ejecutaron nuevamente

las pruebas mediante Maven.



Posteriormente se realizó un nuevo commit y push para comprobar

la recuperación del pipeline.



\### Resultados



| Indicador | Resultado |

|---|---|

| Pruebas ejecutadas | 132 |

| Pruebas aprobadas | 132 |

| Pruebas fallidas | 0 |

| Errores | 0 |

| Pruebas omitidas | 0 |

| Estado de construcción | BUILD SUCCESS |

| Verificación push | Aprobada |

| Verificación pull\_request | Aprobada |

| Merge del Pull Request | Habilitado |



\### Evidencia



!\[Desbloqueo del merge después de restaurar la prueba](evidencias/EV-017-DesbloqueoMerge.png)



\## 13. Trazabilidad de la validación



| Commit | Descripción |

|---|---|

| 5654424 | Migración del proyecto a Maven |

| e9f559d | Configuración de GitHub Actions |

| 76efa97 | Actualización de Actions |

| e7e54e5 | Actualización de upload-artifact a v6 |

| 3b7d2db | Fallo intencional de prueba unitaria |

| 8c6e29a | Restauración de prueba unitaria |



Pull Request:



https://github.com/JavierHonorioT1/java-crud-clientes/pull/3



\## 14. Limitaciones actuales



\- No se cuenta con pruebas automatizadas de la interfaz de consola.

\- No se han implementado pruebas de integración con bases de datos.

\- No se han implementado pruebas automatizadas de APIs.

\- No se ha configurado un porcentaje mínimo obligatorio de cobertura.

\- No se ha implementado despliegue continuo (CD).

\- Los reportes de cobertura pueden no generarse cuando Maven

&#x20; interrumpe la construcción durante la fase test.

\- Los eventos push y pull\_request pueden generar ejecuciones

&#x20; independientes para un mismo cambio.



\## 15. Conclusión



La implementación de integración continua permite verificar

automáticamente los cambios realizados en el proyecto.



Se comprobó satisfactoriamente la ejecución de las 132 pruebas

unitarias, la generación de reportes, el análisis de cobertura

y el bloqueo del merge ante una prueba fallida.



Asimismo, se verificó que la restauración de la prueba permite

recuperar el estado exitoso del pipeline y habilitar nuevamente

la integración de cambios.



La versión 1.3.0 establece una base para incorporar futuras

pruebas de integración, persistencia de datos y automatización

de servicios.




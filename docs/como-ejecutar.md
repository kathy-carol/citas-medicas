# ▶️ Cómo Ejecutar el Proyecto

Este proyecto es una implementación Java 21 + Maven de las 5 Historias de Usuario
documentadas en `docs/` y `sprints/`. No usa frameworks externos (sin Spring, sin base
de datos real) para poder compilarse y ejecutarse con el mínimo de dependencias:
solo JUnit 5 (pruebas unitarias / TDD) y Cucumber (escenarios BDD) como dependencias
de test — el código de producción (`src/main/java`) no tiene dependencias externas.

## Requisitos

- JDK 21 o superior
- Maven 3.9+ (o usa el wrapper si lo agregas: `./mvnw`)

## Comandos principales

| Comando | Qué hace |
|---|---|
| `mvn compile` | Compila el código de producción (`src/main/java`) |
| `mvn test` | Ejecuta **todas** las pruebas unitarias (JUnit5/TDD) y los escenarios BDD (Cucumber) |
| `mvn test -Dtest=GestorCitasTest` | Ejecuta solo las pruebas TDD de HU-03 |
| `mvn test -Dtest=RegresionBugsTest` | Ejecuta solo la suite de regresión de los 5 bugs cerrados |
| `mvn compile exec:java` | Ejecuta `DemoApp`, el recorrido completo de los 4 Sprints en consola |
| `mvn package` | Genera `target/sistema-citas-medicas.jar` (ejecutable) |
| `java -jar target/sistema-citas-medicas.jar` | Ejecuta el JAR empaquetado (equivalente a `exec:java`) |
| `mvn verify` | `test` + genera el reporte de cobertura JaCoCo en `target/site/jacoco/index.html` |

## ¿Qué hace `DemoApp`?

`DemoApp` (`src/main/java/com/citasmedicas/app/DemoApp.java`) simula, en el mismo orden
que los Sprints documentados, un recorrido real de negocio:

1. **Sprint 1**: registra una paciente, confirma que el login se bloquea sin confirmar
   correo (BUG-002), confirma el correo, inicia sesión, y confirma el bloqueo tras 3
   intentos fallidos (CA-2 de HU-02).
2. **Sprint 2**: agenda una cita (HU-03), confirma que un segundo intento en el mismo
   horario es rechazado (BUG-001), y confirma que un horario a menos de 2 horas es
   rechazado (CA-4).
3. **Sprint 3**: lista las citas activas del paciente (CA-1 de HU-04), reprograma la
   cita, y confirma que el horario original queda liberado (BUG-004).
4. **Sprint 4**: consulta la agenda del médico y confirma que refleja la cita
   reprogramada, confirma la actualización en tiempo real sin refrescar manualmente
   (BUG-005), y marca la cita como "Atendida" (CA-3 de HU-05).

Al finalizar imprime un resumen con el conteo de verificaciones aprobadas y termina con
código de salida `0` si todas pasaron (`1` en caso contrario), lo que permite usarlo
también como un smoke test end-to-end dentro del pipeline de CI/CD.

## Mapeo Código ↔ Documentación

| Documento | Clase(s) de código correspondiente(s) |
|---|---|
| `sprints/sprint-1-acceso-sistema.md` (HU-01, HU-02) | `sprint1/RegistroService.java`, `sprint1/AutenticacionService.java` |
| `sprints/sprint-2-agendamiento-citas.md` (HU-03) | `sprint2/GestorCitas.java` |
| `sprints/sprint-3-cancelacion-reprogramacion.md` (HU-04) | `sprint3/GestionCitasPacienteService.java` |
| `sprints/sprint-4-agenda-medico.md` (HU-05) | `sprint4/AgendaMedicaService.java` |
| `testing/atdd-bdd-tdd.md` | `src/test/java/.../sprint2/GestorCitasTest.java` (TDD) + `src/test/resources/features/hu03_agendamiento.feature` (BDD, texto Gherkin idéntico al documentado) |
| `testing/shift-left-right-testing.md` | `eventos/CitaEventListener.java` + `eventos/CitaEventPublisher.java` (mecanismo que sustenta el Shift Right de HU-05/BUG-005) |
| `bugs/BUG-001.md` a `BUG-005.md` (Shift Left, cerrados) | `src/test/java/.../bugs/RegresionBugsTest.java` — un test de regresión por cada uno |
| `bugs/BUG-006.md` a `BUG-009.md` (Shift Right, en seguimiento) | No implementados en código: son defectos de producción (latencia, logs, email, formulario) fuera del alcance de este proyecto de referencia in-memory. Ver su ficha individual para el detalle. |
| `git/*.md` | Historial de commits, ramas y tags del propio repositorio Git (ver `git log`, `git branch -a`, `git tag`) |

## Estructura de paquetes

```
com.citasmedicas
├── dominio          Entidades: Paciente, Medico, Cita, EstadoCita
├── excepciones       Una excepción de negocio por cada regla violada (CA)
├── repositorio       Repositorios en memoria (sustituibles por JPA/BD real)
├── notificaciones    Abstracción del envío de correos (interfaz + implementación de consola)
├── seguridad         PasswordEncoder (hash), RelojSistema (reloj inyectable para pruebas)
├── eventos           Patrón Observer: sincronización en tiempo real (corrige BUG-005)
├── sprint1           HU-01 (RegistroService), HU-02 (AutenticacionService)
├── sprint2           HU-03 (GestorCitas)
├── sprint3           HU-04 (GestionCitasPacienteService)
├── sprint4           HU-05 (AgendaMedicaService)
└── app               DemoApp — punto de entrada ejecutable
```

## ¿Por qué no usa una base de datos real ni un framework web?

Este proyecto prioriza que **cualquier persona pueda clonar el repositorio y ejecutarlo
de inmediato** con un único requisito (JDK 21 + Maven), sin necesidad de levantar una
base de datos, sin variables de entorno ni configuración adicional. Los repositorios en
memoria (`repositorio/`) están diseñados con una interfaz de métodos equivalente a la que
tendría un repositorio Spring Data JPA, por lo que sustituirlos por una implementación
respaldada por PostgreSQL/MySQL en un entorno productivo no requeriría cambiar la lógica
de negocio de los servicios (`sprint1`..`sprint4`), solo la capa de persistencia.

---
⬅️ [Volver al README](../README.md)

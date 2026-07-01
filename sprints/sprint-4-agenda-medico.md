# Sprint 4 — Agenda Diaria del Médico

**Historia:** HU-05 (Ver agenda diaria del médico)
**Release:** `v2.0.0` (sistema completo)

## Objetivo
Habilitar la vista operativa del médico sobre su agenda diaria.

> **¿POR QUÉ?** Esta historia depende de que existan citas creadas (HU-03) y de que puedan cambiar de estado (HU-04); por eso se ubica al final del roadmap, una vez que el ciclo de vida completo de la cita (crear, cancelar, reprogramar) ya está implementado y estable.
>
> **¿PARA QUÉ?** Para que el médico cuente con una vista operativa confiable de su jornada, reduciendo la necesidad de coordinación manual con el personal administrativo y cerrando el círculo completo de la Product Vision (también beneficia al personal médico, no solo al paciente).

---

## 🔁 Flujo visual Kanban — Paso a paso

| Paso | Columna Kanban | Qué significa (para principiantes) | Actividad realizada | Responsable | Resultado |
|---|---|---|---|---|---|
| 1 | **PENDIENTE** | "Fila de espera" del tablero: la tarea ya fue identificada pero el equipo todavía no comenzó a trabajar en ella. | Análisis de requisitos de la agenda diaria del médico. Preguntas: ¿marcar cita como atendida? ¿mostrar motivo de consulta? ¿actualización en tiempo real? | QA + Product Owner | Requisitos clarificados: estados Atendida/No asistió, actualización automática ante cambios de HU-03 y HU-04 |
| 2 | **EN DESARROLLO** | El equipo de desarrollo está escribiendo el código que construye la funcionalidad. | Implementación del módulo de agenda (vista de calendario diario), detalle de cita, estado de la cita, actualización en tiempo real y filtro de fecha. | Desarrollador (Dev-04) | Funcionalidad de agenda diaria implementada |
| 3 | **DESARROLLO FINALIZADO** | El código ya está escrito, revisado entre compañeros y compila correctamente. | Code review realizado. Doble integración verificada: con HU-03 (creación de citas) y HU-04 (cancelación/reprogramación). Build exitoso en entorno de desarrollo. | Dev + Tech Lead | Código aprobado, listo para pruebas QA |
| 4 | **EN QA** | QA prueba la funcionalidad contra los criterios de aceptación. | Ejecución de TC-1, TC-2, TC-3. Verificación de criterios CA-1 a CA-5. Detección de BUG-005. | QA Engineer | BUG-005 detectado: la agenda no se actualiza automáticamente al reprogramar, requiere refrescar manualmente |
| 5 | **EN PROCESO** | La tarjeta regresa para que el desarrollador corrija el bug y se repitan las pruebas. | Corrección de BUG-005: actualización en tiempo real de la agenda mediante notificación push. Re-ejecución de todos los casos de prueba. | Dev-04 + QA | BUG-005 cerrado. Todos los TCs en PASSED |
| 6 | **UAT** | Personas reales (pacientes, médicos) y el Product Owner verifican que la funcionalidad resuelve su necesidad. | Pruebas con médico y paciente reales en entorno staging, incluyendo una condición de uso concurrente (cancelación mientras el médico tiene la agenda abierta). Validación del Product Owner. | PO + Usuarios finales | Todos los usuarios validan la funcionalidad correctamente |
| 7 | **APROBADO** | El Product Owner y QA dan el visto bueno final. | Historia revisada y aprobada por QA y Product Owner. Todos los criterios CA-1 a CA-5 verificados. | QA + Product Owner | HU-05 formalmente aprobada |
| 8 | **FINALIZADO** | La funcionalidad queda incluida en el incremento de producto entregado en este Sprint. | Tarjeta movida a columna Finalizado. Funcionalidad disponible como parte del incremento Sprint 4 (release `v2.0.0` — sistema completo, las 5 historias de usuario integradas). | Scrum Master | HU-05 incluida en el incremento final del producto |

> **¿POR QUÉ?** Integrar el flujo Kanban paso a paso dentro de cada Sprint conecta visualmente el tablero con el detalle técnico de Integración Continua, evitando que ambos documentos se vean como fuentes separadas.
>
> **¿PARA QUÉ?** Para que cualquier persona, incluso sin experiencia previa en Scrum o Kanban, entienda en una sola tabla por qué la tarjeta pasó por cada columna del tablero y qué se logró en cada una.

---

## Paso 1 — Análisis (Pendiente → En Desarrollo)

| HU | Requisitos funcionales | Preguntas al cliente/PO | Resultado del análisis |
|---|---|---|---|
| HU-05 | El médico visualiza la lista de citas del día con el nombre del paciente, el horario y el motivo de consulta | ¿El médico puede marcar una cita como atendida?; ¿Se debe mostrar el motivo de consulta si está disponible?; ¿La agenda debe actualizarse en tiempo real ante cambios de los pacientes? | El médico puede marcar cada cita como "Atendida" o "No asistió"; la agenda se actualiza automáticamente ante cancelaciones o reprogramaciones |

> **¿POR QUÉ?** La pregunta sobre actualización en tiempo real es clave porque define una decisión técnica importante (websocket vs. polling) que condiciona el diseño del componente; se resuelve en análisis para no rediseñar a mitad del desarrollo.
>
> **¿PARA QUÉ?** Para que el equipo no inicie codificación con ambigüedades, reduciendo retrabajo y defectos tardíos (Shift Left).

## Paso 2 — Desarrollo (Componentes técnicos)

| HU | Componente | Descripción técnica |
|---|---|---|
| HU-05 | Módulo de agenda | Vista de calendario diario con las citas ordenadas cronológicamente |
| HU-05 | Detalle de cita | Nombre del paciente, horario y motivo de consulta |
| HU-05 | Estado de la cita | Opciones para marcar la cita como "Atendida" o "No asistió" |
| HU-05 | Actualización en tiempo real | Sincronización automática ante cambios provenientes de HU-03 y HU-04 |
| HU-05 | Filtro de fecha | Selector de día para consultar la agenda de fechas distintas a la actual |

> **¿POR QUÉ?** La actualización en tiempo real es el componente técnicamente más complejo del sprint porque exige escuchar eventos generados por otras dos historias (HU-03 y HU-04); se construye al final cuando esos eventos ya son estables y predecibles.
>
> **¿PARA QUÉ?** Para construir componentes pequeños, verificables y versionables mediante commits atómicos en Git.

## Paso 3 — Desarrollo Finalizado (Revisión de código)

| HU | Verificación | Estado |
|---|---|---|
| HU-05 | Código revisado por par (Code Review) | ✅ Completado |
| HU-05 | Integración con módulo de agendamiento (HU-03) | ✅ Completado |
| HU-05 | Integración con módulo de cancelación/reprogramación (HU-04) | ✅ Completado |
| HU-05 | Build exitoso en entorno de desarrollo | ✅ Completado |

> **¿POR QUÉ?** Verificar la doble integración (HU-03 y HU-04) antes de pasar a QA confirma que la agenda refleja correctamente tanto las altas como las bajas/modificaciones de citas, cerrando el ciclo de vida completo del dato.
>
> **¿PARA QUÉ?** Para garantizar que nada avanza a QA sin Code Review y build exitoso (primera puerta de calidad del CI).

## Paso 4 — En QA: Criterios de Aceptación

| HU | # | Criterio de Aceptación |
|---|---|---|
| HU-05 | CA-1 | El médico debe ver únicamente las citas asignadas a su propia agenda |
| HU-05 | CA-2 | Las citas deben mostrarse ordenadas cronológicamente |
| HU-05 | CA-3 | El médico puede marcar una cita como "Atendida" o "No asistió" |
| HU-05 | CA-4 | La agenda debe actualizarse automáticamente cuando un paciente cancela o reprograma una cita |
| HU-05 | CA-5 | El médico puede consultar la agenda de cualquier fecha mediante el filtro |

> **¿POR QUÉ?** El primer criterio (citas propias únicamente) es un criterio de seguridad y privacidad: evita que un médico vea la agenda de otro, un requisito no negociable en un sistema de salud.
>
> **¿PARA QUÉ?** Para fijar la Definición de 'Terminado' compartida entre negocio, desarrollo y QA (ATDD).

### Escenarios Given-When-Then (BDD)

| HU | Escenario | Given (Dado) | When (Cuando) | Then (Entonces) |
|---|---|---|---|---|
| HU-05 | Exitoso | El médico tiene citas programadas para el día actual | Accede a su agenda diaria | Visualiza todas las citas del día ordenadas por hora |
| HU-05 | Actualización en tiempo real | Un paciente cancela una cita previamente agendada | El médico consulta su agenda | La cita cancelada ya no aparece en la lista |
| HU-05 | Cambio de estado | El médico finalizó la atención de un paciente | Marca la cita como "Atendida" | El estado de la cita se actualiza en el sistema |

> **¿POR QUÉ?** El escenario de actualización en tiempo real es el que valida de extremo a extremo la integración entre HU-04 (el paciente cancela) y HU-05 (el médico ve el resultado), demostrando que el sistema funciona como un todo y no como módulos aislados.
>
> **¿PARA QUÉ?** Para que cualquier integrante comprenda el comportamiento esperado antes de automatizar la prueba (BDD).

### Casos de Prueba

| HU | Caso | Objetivo | Pasos | Resultado Esperado |
|---|---|---|---|---|
| HU-05 | TC-1 | Validar visualización correcta de la agenda | 1. Iniciar sesión como médico 2. Acceder a la agenda diaria | Citas del día mostradas en orden cronológico |
| HU-05 | TC-2 | Validar actualización tras cancelación | 1. Cancelar una cita como paciente 2. Consultar la agenda como médico | La cita cancelada no aparece en la agenda |
| HU-05 | TC-3 | Validar cambio de estado de la cita | 1. Seleccionar una cita en la agenda 2. Marcar como "Atendida" | Estado de la cita actualizado a "Atendida" |

> **¿POR QUÉ?** TC-2 es deliberadamente un caso de prueba inter-historia (involucra al rol paciente y al rol médico) porque valida el comportamiento integrado del sistema completo, no solo la funcionalidad aislada de HU-05.
>
> **¿PARA QUÉ?** Para que QA ejecute pruebas reproducibles con pasos y resultados definidos de antemano.

### Gestión de Defectos (QA)

| HU | ID Bug | Descripción | Severidad | Acción |
|---|---|---|---|---|
| HU-05 | [BUG-005](../bugs/BUG-005.md) | La agenda no se actualiza automáticamente cuando un paciente reprograma una cita; requiere refrescar la página manualmente | Media | La tarjeta regresa a la columna En Desarrollo |

> **¿POR QUÉ?** Este bug evidencia que la sincronización en tiempo real solo se había implementado para cancelaciones y no para reprogramaciones; el defecto exige revisar la cobertura de eventos, no solo el código de un único caso.
>
> **¿PARA QUÉ?** Para mantener trazabilidad entre defecto, historia origen, rama bugfix y commit asociado en Git.

## Paso 5 — En Proceso: Corrección y Re-validación

| HU | Corrección aplicada | Re-ejec. TC-1 | Re-ejec. TC-2 | Re-ejec. TC-3 |
|---|---|---|---|---|
| HU-05 | Se implementa actualización en tiempo real de la agenda mediante notificación push al módulo del médico | Visualización de agenda — PASSED | Actualización tras cancelación — PASSED | Cambio de estado de la cita — PASSED |

> **¿POR QUÉ?** Tras adoptar notificaciones push como mecanismo definitivo de tiempo real, se repiten los tres casos de prueba para confirmar que tanto cancelaciones como reprogramaciones disparan correctamente la actualización de la agenda.
>
> **¿PARA QUÉ?** Para confirmar mediante regresión que la corrección no introdujo un nuevo defecto antes de pasar a UAT.

## Paso 6 — UAT: Pruebas de Aceptación de Usuario

| HU | Actividad | Resultado |
|---|---|---|
| HU-05 | Revisar la agenda del día y verificar el orden de las citas | Aprobado — agenda mostrada correctamente |
| HU-05 | Marcar una cita como "Atendida" | Aprobado — estado actualizado correctamente |
| HU-05 | Cancelar una cita mientras el médico tiene la agenda abierta | Aprobado — agenda del médico se actualizó automáticamente |

> **¿POR QUÉ?** El último escenario de UAT simula una condición de uso concurrente real (paciente y médico interactuando al mismo tiempo), la prueba más representativa del valor que aporta esta historia al negocio.
>
> **¿PARA QUÉ?** Para validar con usuarios reales y el Product Owner que el sistema resuelve el problema de negocio.

## Pasos 7-8 — Aprobado y Finalizado / Daily Scrum

**HU-05 — APROBADA Y FINALIZADA.** Todos los criterios verificados, defectos cerrados, UAT satisfactorio.

| HU | ¿Qué hice ayer? | ¿Qué haré hoy? | ¿Tengo impedimentos? |
|---|---|---|---|
| HU-05 | Implementé la vista de agenda diaria con el detalle de cada cita y el filtro de fecha | Integraré el cambio de estado de la cita y la actualización en tiempo real ante cancelaciones | Necesito definir con el equipo el mecanismo de notificación en tiempo real (websocket vs. polling) |

> **¿POR QUÉ?** El Daily Scrum sincroniza al equipo y expone impedimentos lo antes posible.
>
> **¿PARA QUÉ?** Para que el Scrum Master gestione activamente los bloqueos y el Sprint avance hacia su objetivo.

## Control de Etapas — Finalizadas y Pendientes

| HU | Etapa | Estado | Detalle |
|---|---|---|---|
| HU-05 | Análisis | Finalizada | Reglas de estado de cita y actualización en tiempo real definidas |
| HU-05 | Desarrollo | Finalizada | Agenda, detalle de cita, estado y filtro de fecha implementados |
| HU-05 | Desarrollo Finalizado | Finalizada | Code review y build exitoso completados |
| HU-05 | En QA | Finalizada | CA-1 a CA-5, 3 escenarios Gherkin y TC-1 a TC-3 ejecutados |
| HU-05 | En Proceso (corrección) | Finalizada | BUG-005 corregido y validado mediante notificación push |
| HU-05 | UAT | Finalizada | Aprobado por médico, paciente y Product Owner |
| HU-05 | Aprobado | Finalizada | Todos los criterios verificados |
| HU-05 | Finalizado | Finalizada | Incluido en release v2.0.0 (sistema completo) |

**No quedan etapas pendientes:** todas las historias completaron el recorrido completo del tablero Kanban (8/8 etapas).

> **¿POR QUÉ?** Registrar el estado de cada una de las 8 etapas por historia distingue entre "Finalizada" funcionalmente y el seguimiento que sigue abierto en producción.
>
> **¿PARA QUÉ?** Para que cualquier stakeholder audite, etapa por etapa, qué está completamente cerrado y qué sigue en curso.

---

## 🌳 Control de Versiones (Git) — Sprint 4

| Tipo de rama | Nombre(s) |
|---|---|
| Feature | `feature/sprint4-HU-05` |
| Bugfix | `bugfix/BUG-005-agenda-sin-actualizar` |
| Release | `release/sprint4` |
| Tags de versión | `v2.0.0`, `v2.0.1-BUG-005` |

### Commit messages (Conventional Commits)

```
feat(agenda): visualización agenda diaria médico [HU-05]
feat(agenda): filtro por fecha agenda médico [HU-05]
feat(agenda): marcar cita como Atendida o No asistió [HU-05]
test(agenda): TC-1 TC-2 TC-3 agenda diaria [HU-05]
fix(agenda): push notification tiempo real agenda [BUG-005]
release: Sprint 4 — HU-05 — Sistema Completo v2.0.0
```

### Resultado del Pipeline CI/CD

| HU | Unit Tests | Integration Tests | BDD | Security | Static | Resultado CI |
|---|---|---|---|---|---|---|
| HU-05 | 48/48 PASA | 16/16 PASA | 3 escenarios BDD | 18 checks OK | 52 reglas OK | 🟢 VERDE — PR Aprobado |

> **¿POR QUÉ?** El tag `v2.0.0` marca un incremento de versión MAYOR (no menor) porque, con HU-05, el conjunto de las 5 historias de usuario del backlog queda completo: es la primera versión del sistema funcionalmente íntegra de extremo a extremo.
>
> **¿PARA QUÉ?** Para que el control de versiones documente con precisión qué código corresponde a qué historia o defecto.

---
⬅️ [Sprint 3 — Cancelación y Reprogramación](sprint-3-cancelacion-reprogramacion.md) · ➡️ [Bugs Consolidados](../bugs/bugs-consolidados.md)

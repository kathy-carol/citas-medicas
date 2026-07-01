# Sprint 3 — Cancelación y Reprogramación de Citas

**Historia:** HU-04 (Cancelar o reprogramar cita)
**Release:** `v1.2.0-sprint3`

## Objetivo
Dar flexibilidad al paciente para gestionar sus citas ya agendadas.

> **¿POR QUÉ?** Una vez que el paciente puede agendar (Sprint 2), la siguiente necesidad natural del negocio es poder modificar lo agendado: los planes cambian y el sistema debe acompañar esa realidad sin generar llamadas telefónicas adicionales, que es precisamente el objetivo de la Product Vision.
>
> **¿PARA QUÉ?** Para reducir cancelaciones "invisibles" (pacientes que simplemente no asisten) y permitir reprogramaciones controladas que liberan el horario para otros pacientes, mejorando la utilización de la agenda médica.

---

## 🔁 Flujo visual Kanban — Paso a paso

| Paso | Columna Kanban | Qué significa (para principiantes) | Actividad realizada | Responsable | Resultado |
|---|---|---|---|---|---|
| 1 | **PENDIENTE** | "Fila de espera" del tablero: la tarea ya fue identificada pero el equipo todavía no comenzó a trabajar en ella. | Análisis de requisitos de cancelación y reprogramación. Preguntas: ¿anticipación mínima sin penalización? ¿se notifica al médico? ¿límite de reprogramaciones? | QA + Product Owner | Requisitos clarificados: ventana de 3 horas, notificación automática al médico, máximo 2 reprogramaciones por cita |
| 2 | **EN DESARROLLO** | El equipo de desarrollo está escribiendo el código que construye la funcionalidad. | Implementación del listado de citas activas, acción de cancelar, acción de reprogramar, regla de anticipación de 3 horas y módulo de notificación al médico. | Desarrollador B (Dev-02) | Funcionalidad de cancelación y reprogramación implementada |
| 3 | **DESARROLLO FINALIZADO** | El código ya está escrito, revisado entre compañeros y compila correctamente. | Code review realizado. Integración con el módulo de agendamiento HU-03 verificada (mismo recurso: la cita). Build exitoso en entorno de desarrollo. | Dev + Tech Lead | Código aprobado, listo para pruebas QA |
| 4 | **EN QA** | QA prueba la funcionalidad contra los criterios de aceptación. | Ejecución de TC-1, TC-2, TC-3. Verificación de criterios CA-1 a CA-5. Detección de BUG-004. | QA Engineer | BUG-004 detectado: al reprogramar, el sistema no libera el horario original |
| 5 | **EN PROCESO** | La tarjeta regresa para que el desarrollador corrija el bug y se repitan las pruebas. | Corrección de BUG-004: liberación del horario original en base de datos al confirmar la reprogramación. Re-ejecución de todos los casos de prueba. | Dev-02 + QA | BUG-004 cerrado. Todos los TCs en PASSED |
| 6 | **UAT** | Personas reales (pacientes, médicos) y el Product Owner verifican que la funcionalidad resuelve su necesidad. | Pruebas con paciente y médico real en entorno staging: cancelar, reprogramar y verificar la notificación al médico. Validación del Product Owner. | PO + Usuarios finales | Todos los usuarios validan la funcionalidad correctamente |
| 7 | **APROBADO** | El Product Owner y QA dan el visto bueno final. | Historia revisada y aprobada por QA y Product Owner. Todos los criterios CA-1 a CA-5 verificados. | QA + Product Owner | HU-04 formalmente aprobada |
| 8 | **FINALIZADO** | La funcionalidad queda incluida en el incremento de producto entregado en este Sprint. | Tarjeta movida a columna Finalizado. Funcionalidad disponible como parte del incremento Sprint 3 (release `v1.2.0-sprint3` + hotfix `v1.2.1-BUG-004`). | Scrum Master | HU-04 incluida en el incremento de producto |

> **¿POR QUÉ?** Integrar el flujo Kanban paso a paso dentro de cada Sprint conecta visualmente el tablero con el detalle técnico de Integración Continua, evitando que ambos documentos se vean como fuentes separadas.
>
> **¿PARA QUÉ?** Para que cualquier persona, incluso sin experiencia previa en Scrum o Kanban, entienda en una sola tabla por qué la tarjeta pasó por cada columna del tablero y qué se logró en cada una.

---

## Paso 1 — Análisis (Pendiente → En Desarrollo)

| HU | Requisitos funcionales | Preguntas al cliente/PO | Resultado del análisis |
|---|---|---|---|
| HU-04 | El paciente visualiza sus citas agendadas y puede cancelarlas o reprogramarlas a un nuevo horario disponible | ¿Con cuánta anticipación se puede cancelar o reprogramar sin penalización?; ¿Se notifica al médico cuando se cancela o reprograma una cita?; ¿Existe un límite de reprogramaciones permitidas por cita? | Cancelación o reprogramación permitida hasta 3 horas antes de la cita; notificación automática al médico; máximo 2 reprogramaciones por cita |

> **¿POR QUÉ?** Definir la ventana de 3 horas y el límite de reprogramaciones en la etapa de análisis evita ambigüedad en el desarrollo y previene abuso del flujo (reprogramaciones indefinidas) antes de que el código exista.
>
> **¿PARA QUÉ?** Para que el equipo no inicie codificación con ambigüedades, reduciendo retrabajo y defectos tardíos (Shift Left).

## Paso 2 — Desarrollo (Componentes técnicos)

| HU | Componente | Descripción técnica |
|---|---|---|
| HU-04 | Módulo de gestión de citas | Listado de citas activas del paciente con opciones de acción |
| HU-04 | Acción de cancelar | Botón de cancelación con ventana de confirmación |
| HU-04 | Acción de reprogramar | Selección de un nuevo horario disponible para la misma especialidad y médico |
| HU-04 | Regla de anticipación | Restricción: no se permite modificar la cita con menos de 3 horas de anticipación |
| HU-04 | Módulo de notificación | Envío automático de aviso al médico cuando se cancela o reprograma una cita |

> **¿POR QUÉ?** HU-04 reutiliza y depende de HU-03 (módulo de agendamiento) y del módulo de notificaciones; desarrollarla después de Sprint 2 permite construir sobre una base ya probada en producción, reduciendo riesgo de integración.
>
> **¿PARA QUÉ?** Para construir componentes pequeños, verificables y versionables mediante commits atómicos en Git.

## Paso 3 — Desarrollo Finalizado (Revisión de código)

| HU | Verificación | Estado |
|---|---|---|
| HU-04 | Código revisado por par (Code Review) | ✅ Completado |
| HU-04 | Integración con módulo de agendamiento (HU-03) | ✅ Completado |
| HU-04 | Integración con módulo de notificaciones | ✅ Completado |
| HU-04 | Build exitoso en entorno de desarrollo | ✅ Completado |

> **¿POR QUÉ?** Verificar explícitamente la integración con HU-03 es crítico porque HU-04 modifica el mismo recurso (la cita) que HU-03 crea; un error de integración aquí podría reabrir el riesgo de doble agendamiento ya corregido en BUG-001.
>
> **¿PARA QUÉ?** Para garantizar que nada avanza a QA sin Code Review y build exitoso (primera puerta de calidad del CI).

## Paso 4 — En QA: Criterios de Aceptación

| HU | # | Criterio de Aceptación |
|---|---|---|
| HU-04 | CA-1 | El paciente debe poder ver el listado de sus citas activas |
| HU-04 | CA-2 | El paciente puede cancelar una cita hasta 3 horas antes de la hora programada |
| HU-04 | CA-3 | El paciente puede reprogramar una cita seleccionando un nuevo horario disponible |
| HU-04 | CA-4 | El sistema debe notificar al médico cuando se cancela o reprograma una cita |
| HU-04 | CA-5 | No se permiten más de 2 reprogramaciones para la misma cita |

> **¿POR QUÉ?** Estos criterios cuantifican exactamente las reglas de negocio acordadas (3 horas, 2 reprogramaciones) para que no queden sujetas a interpretación durante el desarrollo o la prueba.
>
> **¿PARA QUÉ?** Para fijar la Definición de 'Terminado' compartida entre negocio, desarrollo y QA (ATDD).

### Escenarios Given-When-Then (BDD)

| HU | Escenario | Given (Dado) | When (Cuando) | Then (Entonces) |
|---|---|---|---|---|
| HU-04 | Exitoso – Cancelación | El paciente tiene una cita agendada con más de 3 horas de anticipación | Selecciona cancelar la cita | La cita se cancela y se notifica al médico |
| HU-04 | Exitoso – Reprogramación | El paciente tiene una cita agendada y existe un nuevo horario disponible | Selecciona reprogramar y elige el nuevo horario | La cita se actualiza al nuevo horario y se notifica al médico |
| HU-04 | Error – Fuera de tiempo | La cita está a menos de 3 horas de su hora programada | El paciente intenta cancelar o reprogramar la cita | Se muestra: "No es posible modificar la cita con menos de 3 horas de anticipación" |

> **¿POR QUÉ?** Se documentan explícitamente tanto los caminos felices (cancelar, reprogramar) como el camino de error (fuera de tiempo), garantizando que QA valide tanto el comportamiento esperado como las restricciones de negocio.
>
> **¿PARA QUÉ?** Para que cualquier integrante comprenda el comportamiento esperado antes de automatizar la prueba (BDD).

### Casos de Prueba

| HU | Caso | Objetivo | Pasos | Resultado Esperado |
|---|---|---|---|---|
| HU-04 | TC-1 | Validar cancelación exitosa | 1. Seleccionar una cita activa 2. Presionar Cancelar cita 3. Confirmar la acción | Cita cancelada y médico notificado |
| HU-04 | TC-2 | Validar reprogramación exitosa | 1. Seleccionar una cita activa 2. Presionar Reprogramar 3. Elegir nuevo horario disponible | Cita actualizada al nuevo horario y médico notificado |
| HU-04 | TC-3 | Validar restricción de tiempo mínimo | 1. Seleccionar una cita a menos de 3 horas de su hora 2. Intentar cancelar o reprogramar | Mensaje: "No es posible modificar la cita" |

> **¿POR QUÉ?** Los tres casos cubren los criterios de aceptación CA-2, CA-3 y CA-5, asegurando cobertura de prueba completa sobre las reglas de tiempo y notificación antes de pasar a QA formal.
>
> **¿PARA QUÉ?** Para que QA ejecute pruebas reproducibles con pasos y resultados definidos de antemano.

### Gestión de Defectos (QA)

| HU | ID Bug | Descripción | Severidad | Acción |
|---|---|---|---|---|
| HU-04 | [BUG-004](../bugs/BUG-004.md) | Al reprogramar una cita, el sistema no libera el horario original, dejándolo bloqueado erróneamente | Alta | La tarjeta regresa a la columna En Desarrollo |

> **¿POR QUÉ?** Este defecto es de severidad Alta porque afecta directamente la disponibilidad de horarios para otros pacientes: un horario "fantasma" bloqueado reduce la capacidad real de atención médica.
>
> **¿PARA QUÉ?** Para mantener trazabilidad entre defecto, historia origen, rama bugfix y commit asociado en Git.

## Paso 5 — En Proceso: Corrección y Re-validación

| HU | Corrección aplicada | Re-ejec. TC-1 | Re-ejec. TC-2 | Re-ejec. TC-3 |
|---|---|---|---|---|
| HU-04 | Se libera el horario original en base de datos al confirmar la reprogramación | Cancelación exitosa — PASSED | Reprogramación exitosa — PASSED | Restricción de tiempo mínimo — PASSED |

> **¿POR QUÉ?** Se vuelve a ejecutar la suite completa de TC-1 a TC-3 para confirmar que la liberación del horario no rompió la regla de las 3 horas ni la notificación al médico.
>
> **¿PARA QUÉ?** Para confirmar mediante regresión que la corrección no introdujo un nuevo defecto antes de pasar a UAT.

## Paso 6 — UAT: Pruebas de Aceptación de Usuario

| HU | Actividad | Resultado |
|---|---|---|
| HU-04 | Cancelar una cita con más de 3 horas de anticipación | Aprobado — cita cancelada correctamente |
| HU-04 | Reprogramar una cita a un nuevo horario disponible | Aprobado — cita actualizada correctamente |
| HU-04 | Verificar la notificación de cancelación/reprogramación | Aprobado — notificación recibida correctamente |

> **¿POR QUÉ?** El UAT incluye al médico como usuario final porque es quien recibe directamente el impacto de la notificación; validar desde su perspectiva confirma que el flujo es útil en la práctica clínica real.
>
> **¿PARA QUÉ?** Para validar con usuarios reales y el Product Owner que el sistema resuelve el problema de negocio.

## Pasos 7-8 — Aprobado y Finalizado / Daily Scrum

**HU-04 — APROBADA Y FINALIZADA.** Todos los criterios verificados, defectos cerrados, UAT satisfactorio.

| HU | ¿Qué hice ayer? | ¿Qué haré hoy? | ¿Tengo impedimentos? |
|---|---|---|---|
| HU-04 | Implementé el listado de citas activas y la acción de cancelación con su regla de anticipación | Integraré la acción de reprogramación y el módulo de notificación al médico | Ninguno por el momento |

> **¿POR QUÉ?** El Daily Scrum sincroniza al equipo y expone impedimentos lo antes posible.
>
> **¿PARA QUÉ?** Para que el Scrum Master gestione activamente los bloqueos y el Sprint avance hacia su objetivo.

## Control de Etapas — Finalizadas y Pendientes

| HU | Etapa | Estado | Detalle |
|---|---|---|---|
| HU-04 | Análisis | Finalizada | Reglas de cancelación, reprogramación y límite de 2 reprogramaciones definidas |
| HU-04 | Desarrollo | Finalizada | Listado, cancelar, reprogramar, regla de 3h y notificación al médico implementados |
| HU-04 | Desarrollo Finalizado | Finalizada | Code review y build exitoso completados |
| HU-04 | En QA | Finalizada | CA-1 a CA-5, 3 escenarios Gherkin y TC-1 a TC-3 ejecutados |
| HU-04 | En Proceso (corrección) | Finalizada | BUG-004 corregido y validado |
| HU-04 | UAT | Finalizada | Aprobado por paciente, médico y Product Owner |
| HU-04 | Aprobado | Finalizada | Todos los criterios verificados |
| HU-04 | Finalizado | Finalizada | Incluido en release v1.2.0-sprint3 |

**No quedan etapas pendientes:** todas las historias completaron el recorrido completo del tablero Kanban (8/8 etapas).

> **¿POR QUÉ?** Registrar el estado de cada una de las 8 etapas por historia distingue entre "Finalizada" funcionalmente y el seguimiento que sigue abierto en producción.
>
> **¿PARA QUÉ?** Para que cualquier stakeholder audite, etapa por etapa, qué está completamente cerrado y qué sigue en curso.

---

## 🌳 Control de Versiones (Git) — Sprint 3

| Tipo de rama | Nombre(s) |
|---|---|
| Feature | `feature/sprint3-HU-04` |
| Bugfix | `bugfix/BUG-004-horario-no-liberado` |
| Release | `release/sprint3` |
| Tags de versión | `v1.2.0-sprint3`, `v1.2.1-BUG-004` |

### Commit messages (Conventional Commits)

```
feat(appointments): listado citas activas paciente [HU-04]
feat(appointments): acción cancelar con confirmación [HU-04]
feat(appointments): reprogramar a nuevo horario [HU-04]
feat(appointments): restricción 3h anticipación [HU-04]
feat(notifications): aviso médico al cancelar/reprogramar [HU-04]
test(appointments): TC-1 TC-2 TC-3 cancelación [HU-04]
fix(appointments): liberar horario original en BD [BUG-004]
release: Sprint 3 — HU-04 Cancelación y Reprogramación
```

### Resultado del Pipeline CI/CD

| HU | Unit Tests | Integration Tests | BDD | Security | Static | Resultado CI |
|---|---|---|---|---|---|---|
| HU-04 | 72/72 PASA | 22/22 PASA | 3 escenarios BDD | 18 checks OK | 52 reglas OK | 🟢 VERDE — PR Aprobado |

> **¿POR QUÉ?** El tag `v1.2.1-BUG-004` documenta que el hotfix del horario no liberado se publicó como una versión incremental sobre `v1.2.0-sprint3`, permitiendo distinguir en el historial qué cambios pertenecen al alcance planificado del sprint y cuáles son correcciones reactivas.
>
> **¿PARA QUÉ?** Para que el control de versiones documente con precisión qué código corresponde a qué historia o defecto.

---
⬅️ [Sprint 2 — Agendamiento de Citas](sprint-2-agendamiento-citas.md) · ➡️ [Sprint 4 — Agenda del Médico](sprint-4-agenda-medico.md)

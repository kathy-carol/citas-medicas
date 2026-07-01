# Sprint 2 — Agendamiento de Citas Médicas

**Historia:** HU-03 (Agendar cita médica)
**Release:** `v1.1.0-sprint2`

## Objetivo
Entregar la funcionalidad principal de negocio: agendamiento de citas médicas.

> **¿POR QUÉ?** HU-03 es la historia de mayor prioridad e impacto de negocio: representa el corazón de la Product Vision (permitir agendar citas en línea). Se desarrolla justo después de tener resuelto el acceso (Sprint 1) porque requiere que el paciente ya esté autenticado.
>
> **¿PARA QUÉ?** Para entregar al negocio el valor central del producto — la posibilidad de que un paciente agende una cita médica en línea sin llamadas telefónicas — habilitando además, por su criticidad, la aplicación completa de prácticas avanzadas de calidad: ATDD, BDD, TDD y Shift Testing.

---

## 🔁 Flujo visual Kanban — Paso a paso

| Paso | Columna Kanban | Qué significa (para principiantes) | Actividad realizada | Responsable | Resultado |
|---|---|---|---|---|---|
| 1 | **PENDIENTE** | "Fila de espera" del tablero: la tarea ya fue identificada pero el equipo todavía no comenzó a trabajar en ella. | Análisis de requisitos. Preguntas: ¿más de 1 cita activa? ¿mínimo de anticipación? ¿correo de confirmación? | QA + Product Owner | Requisitos clarificados: mínimo 2 horas de anticipación, correo de confirmación obligatorio |
| 2 | **EN DESARROLLO** | El equipo de desarrollo está escribiendo el código que construye la funcionalidad. | Implementación de la selección de especialidad, médico y horario. Validaciones de disponibilidad y anticipación. Módulo de notificación por correo. | Desarrollador B | Funcionalidad de agendamiento implementada |
| 3 | **DESARROLLO FINALIZADO** | El código ya está escrito, revisado entre compañeros y compila correctamente. | Code review realizado. Integración con HU-02 (login) verificada. Build exitoso en entorno de desarrollo. | Dev + Tech Lead | Código aprobado, listo para pruebas QA |
| 4 | **EN QA** | QA prueba la funcionalidad contra los criterios de aceptación. | Ejecución de TC-1, TC-2, TC-3. Verificación de criterios CA-1 a CA-5. Detección de BUG-001 (mediante pruebas de integración del pipeline CI/CD). | QA Engineer | BUG-001 detectado: doble agendamiento permitido para el mismo paciente y horario |
| 5 | **EN PROCESO** | La tarjeta regresa para que el desarrollador corrija el bug y se repitan las pruebas. | Corrección de BUG-001: validación de unicidad de cita por paciente y horario en base de datos. Re-ejecución de todos los casos de prueba. | Desarrollador B + QA | BUG-001 cerrado. Todos los TCs en PASSED (pipeline pasó de ROJO a VERDE) |
| 6 | **UAT** | Personas reales (pacientes, médicos) y el Product Owner verifican que la funcionalidad resuelve su necesidad. | Pruebas con pacientes y médicos reales en entorno staging, incluyendo verificación de que la cita aparece en la futura agenda del médico (HU-05). Validación del Product Owner. | PO + Usuarios finales | Todos los usuarios validan la funcionalidad correctamente |
| 7 | **APROBADO** | El Product Owner y QA dan el visto bueno final. | Historia revisada y aprobada por QA y Product Owner. Todos los criterios CA-1 a CA-5 verificados. | QA + Product Owner | HU-03 formalmente aprobada |
| 8 | **FINALIZADO** | La funcionalidad queda incluida en el incremento de producto entregado en este Sprint. | Tarjeta movida a columna Finalizado. Funcionalidad disponible como parte del incremento Sprint 2 (release `v1.1.0-sprint2`). Quedan pendientes actividades de Shift Right (canary, hotfixes de observabilidad). | Scrum Master | HU-03 incluida en el incremento de producto |

> **¿POR QUÉ?** Integrar el flujo Kanban paso a paso dentro de cada Sprint conecta visualmente el tablero con el detalle técnico de Integración Continua, evitando que ambos documentos se vean como fuentes separadas.
>
> **¿PARA QUÉ?** Para que cualquier persona, incluso sin experiencia previa en Scrum o Kanban, entienda en una sola tabla por qué la tarjeta pasó por cada columna del tablero y qué se logró en cada una.

---

## Paso 1 — Análisis (Pendiente → En Desarrollo)

| HU | Requisitos funcionales | Preguntas al cliente/PO | Resultado del análisis |
|---|---|---|---|
| HU-03 | El paciente selecciona especialidad, médico y horario disponible | ¿Puede un paciente tener más de una cita activa simultáneamente?; ¿Con cuántas horas de anticipación se puede agendar?; ¿Se envía confirmación por correo al paciente? | Mínimo 2 horas de anticipación; confirmación por correo obligatoria |

> **¿POR QUÉ?** El equipo decide explícitamente que un paciente NO puede tener más de una cita activa simultánea; esta decisión de negocio, tomada en análisis, es la que luego se traduce en la regla de unicidad que previene el doble agendamiento (BUG-001).
>
> **¿PARA QUÉ?** Para que el equipo no inicie codificación con ambigüedades, reduciendo retrabajo y defectos tardíos (Shift Left).

## Paso 2 — Desarrollo (Componentes técnicos)

| HU | Componente | Descripción técnica |
|---|---|---|
| HU-03 | Módulo de selección | Pantalla para elegir especialidad, médico y horario disponible |
| HU-03 | Validación de horario | Verificación en base de datos de disponibilidad del médico |
| HU-03 | Regla de anticipación | Restricción: no se permiten citas con menos de 2 horas de anticipación |
| HU-03 | Módulo de notificación | Envío automático de correo de confirmación al paciente |
| HU-03 | Resumen de cita | Pantalla con detalle de la cita confirmada (médico, fecha, hora, lugar) |

> **¿POR QUÉ?** El módulo de validación de horario se construye como un componente independiente y testeable (clase `GestorCitas`) precisamente para poder aplicarle TDD: escribir primero la prueba unitaria que define el comportamiento esperado, y luego el código mínimo que la satisface.
>
> **¿PARA QUÉ?** Para construir componentes pequeños, verificables y versionables mediante commits atómicos en Git.

## Paso 3 — Desarrollo Finalizado (Revisión de código)

| HU | Verificación | Estado |
|---|---|---|
| HU-03 | Código revisado por par (Code Review) | ✅ Completado |
| HU-03 | Integración con módulo de login (HU-02) | ✅ Completado |
| HU-03 | Integración con base de datos de médicos | ✅ Completado |
| HU-03 | Build exitoso en entorno de desarrollo | ✅ Completado |

> **¿POR QUÉ?** La integración con HU-02 se verifica explícitamente porque agendar una cita requiere conocer la identidad del paciente autenticado; sin esa integración correcta, la cita no podría asociarse al paciente correcto.
>
> **¿PARA QUÉ?** Para garantizar que nada avanza a QA sin Code Review y build exitoso (primera puerta de calidad del CI).

## Paso 4 — En QA: Criterios de Aceptación

| HU | # | Criterio de Aceptación |
|---|---|---|
| HU-03 | CA-1 | El paciente debe seleccionar especialidad, médico y fecha/hora disponible |
| HU-03 | CA-2 | No se puede agendar una cita en un horario ya ocupado |
| HU-03 | CA-3 | El sistema debe enviar notificación de confirmación al paciente |
| HU-03 | CA-4 | No se puede agendar con menos de 2 horas de anticipación |
| HU-03 | CA-5 | Si el agendamiento es exitoso, se muestra el resumen de la cita |

> **¿POR QUÉ?** Estos cinco criterios (CA-1 a CA-5) son la base formal sobre la que se construyen, en este mismo sprint, tanto los escenarios BDD como las pruebas unitarias TDD: todo el flujo de calidad de HU-03 deriva de aquí.
>
> **¿PARA QUÉ?** Para fijar la Definición de 'Terminado' compartida entre negocio, desarrollo y QA (ATDD).

### Escenarios Given-When-Then (BDD)

| HU | Escenario | Given (Dado) | When (Cuando) | Then (Entonces) |
|---|---|---|---|---|
| HU-03 | Exitoso | El paciente ha iniciado sesión y hay horarios disponibles | Selecciona especialidad, médico y horario disponible | El sistema registra la cita y envía confirmación al paciente |
| HU-03 | Error – Horario ocupado | El paciente ha iniciado sesión en el sistema | Selecciona un horario ya ocupado por otro paciente | Se muestra: "El horario seleccionado no está disponible" |
| HU-03 | Error – Anticipación | El paciente ha iniciado sesión en el sistema | Selecciona un horario dentro de las próximas 2 horas | Se muestra: "Anticipación insuficiente. Mínimo 2 horas" |

> **¿POR QUÉ?** Estos tres escenarios Given-When-Then son los mismos que, en el flujo ATDD/BDD/TDD, se convierten literalmente en el Feature de Gherkin y en las pruebas unitarias, demostrando la trazabilidad directa entre BDD y TDD.
>
> **¿PARA QUÉ?** Para que cualquier integrante comprenda el comportamiento esperado antes de automatizar la prueba (BDD).

### Casos de Prueba

| HU | Caso | Objetivo | Pasos | Resultado Esperado |
|---|---|---|---|---|
| HU-03 | TC-1 | Validar agendamiento exitoso | 1. Seleccionar especialidad 2. Elegir médico y horario disponible 3. Presionar Confirmar cita | Cita registrada y notificación enviada |
| HU-03 | TC-2 | Validar horario ya ocupado | 1. Seleccionar especialidad 2. Elegir horario ya reservado 3. Presionar Confirmar cita | Mensaje: "Horario no disponible" |
| HU-03 | TC-3 | Validar anticipación insuficiente | 1. Seleccionar horario dentro de las próximas 2 horas 2. Presionar Confirmar cita | Mensaje: "Anticipación insuficiente" |

> **¿POR QUÉ?** Estos casos funcionales de QA se complementan —no se sustituyen— con las pruebas unitarias TDD de la clase `GestorCitas`: los TC validan el comportamiento end-to-end visible para el usuario, mientras que TDD valida la lógica interna aislada.
>
> **¿PARA QUÉ?** Para que QA ejecute pruebas reproducibles con pasos y resultados definidos de antemano.

### Gestión de Defectos (QA)

| HU | ID Bug | Descripción | Severidad | Acción |
|---|---|---|---|---|
| HU-03 | [BUG-001](../bugs/BUG-001.md) | El sistema permite agendar dos citas al mismo paciente en el mismo horario | Alta | La tarjeta regresa a la columna En Desarrollo |

> **¿POR QUÉ?** BUG-001 es el defecto más relevante de todo el proyecto: de severidad Alta y prioridad P1, fue detectado por las pruebas de integración del pipeline de CI/CD (no manualmente), lo que demuestra el valor de automatizar la integración continua.
>
> **¿PARA QUÉ?** Para mantener trazabilidad entre defecto, historia origen, rama bugfix y commit asociado en Git.

## Paso 5 — En Proceso: Corrección y Re-validación

| HU | Corrección aplicada | Re-ejec. TC-1 | Re-ejec. TC-2 | Re-ejec. TC-3 |
|---|---|---|---|---|
| HU-03 | Se agrega validación de unicidad de cita por paciente y horario en base de datos | Agendamiento exitoso — PASSED | Horario ocupado — PASSED | Anticipación insuficiente — PASSED |

> **¿POR QUÉ?** Tras agregar la restricción de unicidad en base de datos, se repite todo el pipeline de CI/CD (no solo el test que falló) para confirmar que la corrección no degrada ninguna otra regla de negocio ya validada.
>
> **¿PARA QUÉ?** Para confirmar mediante regresión que la corrección no introdujo un nuevo defecto antes de pasar a UAT.

## Paso 6 — UAT: Pruebas de Aceptación de Usuario

| HU | Actividad | Resultado |
|---|---|---|
| HU-03 | Agendar cita seleccionando especialidad Cardiología, Dr. Ramírez, 14:00 | Aprobado — cita confirmada y correo recibido |
| HU-03 | Intentar agendar en horario ya ocupado | Aprobado — mensaje de error correcto |
| HU-03 | Verificar que la cita aparece en su agenda diaria (HU-05) | Aprobado — cita visible en agenda |

> **¿POR QUÉ?** El UAT de HU-03 valida también su efecto en HU-05 (agenda del médico), aun cuando HU-05 todavía no se había desarrollado formalmente en este sprint; esto demuestra que el equipo diseñó la prueba pensando en la integración futura del sistema completo.
>
> **¿PARA QUÉ?** Para validar con usuarios reales y el Product Owner que el sistema resuelve el problema de negocio.

## Pasos 7-8 — Aprobado y Finalizado / Daily Scrum

**HU-03 — APROBADA Y FINALIZADA.** Todos los criterios verificados, defectos cerrados, UAT satisfactorio.

| HU | ¿Qué hice ayer? | ¿Qué haré hoy? | ¿Tengo impedimentos? |
|---|---|---|---|
| HU-03 | Implementé la validación de horario disponible y la restricción de 2 horas de anticipación | Integraré el módulo de notificación por correo y moveré la tarjeta a Desarrollo Finalizado | Necesito acceso a las credenciales del servidor para el envío de correos |

> **¿POR QUÉ?** El Daily Scrum sincroniza al equipo y expone impedimentos lo antes posible.
>
> **¿PARA QUÉ?** Para que el Scrum Master gestione activamente los bloqueos y el Sprint avance hacia su objetivo.

## Control de Etapas — Finalizadas y Pendientes

| HU | Etapa | Estado | Detalle |
|---|---|---|---|
| HU-03 | Análisis | Finalizada | Reglas de anticipación y unicidad de cita definidas con el PO |
| HU-03 | Desarrollo | Finalizada | Selección, validación de horario, regla de anticipación y notificación implementados |
| HU-03 | Desarrollo Finalizado | Finalizada | Code review y build exitoso completados |
| HU-03 | En QA | Finalizada | CA-1 a CA-5, escenarios ATDD/BDD y TC-1 a TC-3 ejecutados; ciclo TDD aplicado a GestorCitas |
| HU-03 | En Proceso (corrección) | Finalizada | BUG-001 corregido y validado (pipeline pasó de ROJO a VERDE) |
| HU-03 | UAT | Finalizada | Aprobado por paciente, médico y Product Owner |
| HU-03 | Aprobado | Finalizada | Todos los criterios verificados |
| HU-03 | Finalizado | Finalizada | Incluido en release v1.1.0-sprint2 |

### Etapas adicionales aún PENDIENTES al cierre de este Sprint

| HU | Etapa pendiente | Estado | Detalle |
|---|---|---|---|
| HU-03 | Shift Right — Canary Release Fase 3 (70%) | Pendiente | En Curso: tasa de error 0.5% bajo el umbral, a la espera de completar 24 horas para avanzar a Fase 4 |
| HU-03 | Shift Right — Canary Release Fase 4 (100%) | Pendiente | Pendiente de iniciar tras superar la Fase 3 |
| HU-03 | Hotfix BUG-006 (Observabilidad) | Pendiente | Abierto — Pendiente de Pull Request |
| HU-03 | Hotfix BUG-007 (Latencia) | Pendiente | En Análisis por el equipo de DevOps |
| HU-03 | Hotfix BUG-008 (Email lento) | Pendiente | En Corrección por Backend Dev |
| HU-03 | Hotfix BUG-009 (Formulario) | Pendiente | En Corrección por Frontend Dev |

> **¿POR QUÉ?** Registrar el estado de cada una de las 8 etapas por historia distingue entre "Finalizada" funcionalmente y el seguimiento que sigue abierto en producción.
>
> **¿PARA QUÉ?** Para que cualquier stakeholder audite, etapa por etapa, qué está completamente cerrado y qué sigue en curso.

---

## 🧪 ATDD — Criterios y Pruebas de Aceptación (HU-03)

| # | Criterio de Aceptación | Verificado en |
|---|---|---|
| CA-1 | El paciente debe seleccionar especialidad, médico y fecha/hora disponible. | Escenario 1 (BDD/ATDD) |
| CA-2 | No se puede agendar una cita en un horario ya ocupado. | Escenario 2 (BDD/ATDD) |
| CA-3 | El sistema debe enviar una notificación de confirmación al paciente. | Escenario 1 (BDD/ATDD) |
| CA-4 | No se puede agendar con menos de 2 horas de anticipación. | Escenario 3 (BDD/ATDD) |
| CA-5 | Si el agendamiento es exitoso, se muestra el resumen de la cita. | Escenario 1 (BDD/ATDD) |

| Escenario | Given | When | Then |
|---|---|---|---|
| Escenario 1: Agendamiento exitoso | El paciente ha iniciado sesión y existe un horario disponible con el Dr. Ramírez a las 14:00 | El paciente selecciona especialidad, médico y horario | El agendamiento es aprobado y se envía confirmación por correo al paciente |
| Escenario 2: Horario ya ocupado | El horario de las 14:00 con el Dr. Ramírez ya está reservado por otro paciente | El paciente intenta agendar una cita en ese mismo horario | El agendamiento es rechazado y se muestra: "El horario seleccionado no está disponible" |
| Escenario 3: Anticipación insuficiente | La hora actual es las 13:00 | El paciente intenta agendar una cita a las 14:00 (1 hora de anticipación) | El agendamiento es rechazado y se muestra: "Anticipación insuficiente. Mínimo 2 horas" |

> **¿POR QUÉ?** ATDD obliga a definir criterios verificables en lenguaje de negocio antes de programar.
>
> **¿PARA QUÉ?** Para enlazar formalmente cada criterio de aceptación a un escenario de prueba concreto.

## 🥒 BDD — Feature y Escenarios Gherkin (HU-03)

```gherkin
Feature: Agendamiento de citas médicas
  Como paciente del sistema de citas médicas
  Quiero agendar una cita con un médico disponible
  Para recibir atención médica en el horario que me convenga

  Scenario: Agendamiento exitoso
    Given el paciente ha iniciado sesión y existe un horario disponible
    When el paciente selecciona especialidad, médico y horario
    Then el agendamiento es aprobado
    And se envía una confirmación por correo al paciente

  Scenario: Agendamiento en horario ocupado
    Given el horario seleccionado ya está reservado por otro paciente
    When el paciente intenta agendar la cita en ese horario
    Then el agendamiento es rechazado
    And se muestra el mensaje "El horario seleccionado no está disponible"

  Scenario: Agendamiento con anticipación insuficiente
    Given el horario seleccionado está dentro de las próximas 2 horas
    When el paciente intenta agendar la cita
    Then el agendamiento es rechazado
    And se muestra el mensaje "Anticipación insuficiente. Mínimo 2 horas"
```

> **¿POR QUÉ?** Gherkin es el estándar para especificaciones ejecutables: legible por negocio y automatizable.
>
> **¿PARA QUÉ?** Para automatizar estos escenarios como pruebas de regresión dentro del pipeline de CI.

## 🔴🟢🔵 TDD — Casos de Prueba Unitarios (clase `GestorCitas`)

| Caso de Prueba | Objetivo | Resultado Esperado | Estado |
|---|---|---|---|
| `deberiaPermitirAgendarCitaConHorarioDisponible` | Validar que se pueda agendar una cita cuando el horario está disponible y cumple la anticipación mínima | `agendarCita()` retorna `true`; `getCantidadCitas()` = 1 | ✅ PASSED |
| `noDeberiaPermitirAgendarEnHorarioOcupado` | Validar que no se pueda agendar dos veces el mismo horario con el mismo médico | `agendarCita()` retorna `false`; `getCantidadCitas()` permanece en 1 | ✅ PASSED |
| `noDeberiaPermitirAnticipacionInsuficiente` | Validar que se rechace un agendamiento con menos de 2 horas de anticipación | `agendarCita()` retorna `false` | ✅ PASSED |

> **¿POR QUÉ?** TDD invierte el orden tradicional: prueba (Red) → código mínimo (Green) → mejora (Refactor).
>
> **¿PARA QUÉ?** Para detectar errores de lógica (como BUG-001) en segundos dentro del entorno de desarrollo.

### Relación ATDD - BDD - TDD

| Fase | Resultado |
|---|---|
| ATDD | Define qué espera el negocio mediante criterios de aceptación sobre el agendamiento de citas. |
| BDD | Describe el comportamiento esperado del agendamiento en lenguaje comprensible para todos. |
| TDD | Implementa la solución de agendamiento mediante pruebas unitarias antes del código. |

Ver detalle ampliado en [`testing/atdd-bdd-tdd.md`](../testing/atdd-bdd-tdd.md).

---

## ⬅️➡️ Shift Left Testing — Preguntas resueltas en Sprint Planning

| # | Pregunta del QA al PO | Decisión tomada | Impacto en el requisito |
|---|---|---|---|
| 1 | ¿Puede un paciente tener más de una cita activa al mismo tiempo? | No, solo una cita activa por paciente | Se añade regla de exclusividad a los criterios de aceptación |
| 2 | ¿Con cuántas horas de anticipación se puede agendar una cita? | Mínimo 2 horas de anticipación | Validación de tiempo mínimo añadida como criterio de aceptación |
| 3 | ¿Se envía confirmación por correo al paciente? | Sí, por email y/o SMS al confirmar | Servicio de notificaciones añadido al flujo de la HU-03 |
| 4 | ¿Qué ocurre si el médico cancela disponibilidad después de confirmar? | Se notifica al paciente y se ofrece reprogramación | Nuevo flujo de contingencia añadido al backlog (HU-04) |

| Etapa CI/CD | Actividad | Pruebas | Fallas | Resultado | Observación |
|---|---|---|---|---|---|
| Unit Tests | Pruebas unitarias del módulo de citas | 320 pruebas | 0 | Aprobado | Lógica de agendamiento validada |
| Integration Tests | Integración citas ↔ disponibilidad médicos | 85 pruebas | 2 fallas | Build bloqueado | BUG-001 detectado (doble agendamiento) |
| Static Analysis | Análisis de código del Sprint | 52 reglas verificadas | 0 | Aprobado | Sin vulnerabilidades detectadas |
| Security Scan | Escaneo de seguridad del módulo | 18 checks | 0 | Aprobado | Acceso validado por sesión activa |

> **¿POR QUÉ?** Adelantar las preguntas de QA al Sprint Planning resuelve ambigüedades antes de escribir código.
>
> **¿PARA QUÉ?** Para que el pipeline de CI detecte fallas como BUG-001 en minutos durante el propio sprint.

## ➡️➡️ Shift Right Testing — Producción (Post Sprint 2)

| Segmento | % Pacientes | Acceso | Métricas monitoreadas |
|---|---|---|---|
| Pacientes generales | 90% | Agendamiento telefónico (flujo anterior) | Comportamiento de referencia (baseline) |
| Pacientes piloto | 10% | Agendamiento en línea activado | Errores, tiempo de confirmación, citas exitosas |

### Fases Canary Release

| Fase | Pacientes | Duración | Criterio de avance | Error Máx. | Estado |
|---|---|---|---|---|---|
| Fase 1 – Piloto | 10% | 48 horas | Tasa de error < 1% en agendamiento | 1% | ✅ Superado |
| Fase 2 – Expansión | 30% | 48 horas | Citas confirmadas correctamente > 95% | 0.8% | ✅ Superado |
| Fase 3 – Mayoría | 70% | 24 horas | Sin degradación de rendimiento del sistema | 0.5% | 🔄 En Curso |
| Fase 4 – Total | 100% | Permanente | Todas las métricas dentro del umbral aceptable | 0.3% | ⏳ Pendiente |

> **¿POR QUÉ?** Feature Toggle y Canary Release exponen la funcionalidad a un % creciente de pacientes reales, conteniendo riesgo.
>
> **¿PARA QUÉ?** Para validar comportamiento bajo carga real de forma segura, con rollback inmediato si se supera el umbral.

### Métricas en producción

| Métrica | Umbral | Valor actual | Herramienta | Estado |
|---|---|---|---|---|
| Tasa de error en agendamiento | < 1% | 0.3% | Datadog | Normal |
| Tiempo de confirmación end-to-end | < 3 segundos | 1.8 seg | Grafana | Normal |
| Doble agendamiento (BUG-001) | 0 incidentes | 0 incidentes | PagerDuty | Normal |
| Notificaciones no enviadas | < 0.5% de citas | 0.1% | New Relic | Normal |
| Citas agendadas exitosamente | > 95% de intentos válidos | 97.2% | Prometheus | Normal |
| Uptime del sistema | > 99.5% | 99.8% | Grafana | Normal |

### Pruebas sintéticas (Synthetic Testing)

| ID | Prueba sintética | Frecuencia | Resultado |
|---|---|---|---|
| ST-01 | Flujo completo: login → selección → confirmación de cita | Cada 15 min | PASA — 1.6 seg |
| ST-02 | Intentar agendar en horario ya ocupado | Cada 30 min | PASA — 0.9 seg |
| ST-03 | Intentar agendar con < 2 horas de anticipación | Cada 30 min | PASA — 0.7 seg |
| ST-04 | Verificar notificación de confirmación enviada | Cada 60 min | PASA — 1.1 min |
| ST-05 | Verificar agenda del médico actualizada tras cita | Cada 60 min | PASA — 2.1 seg |

> **¿POR QUÉ?** Monitoreo continuo y pruebas sintéticas cada 15-60 min detectan degradación en minutos.
>
> **¿PARA QUÉ?** Para mantener observabilidad permanente incluso sin tráfico real suficiente para detectar anomalías.

### A/B Testing — Agendamiento telefónico vs. en línea

| Variable medida | Grupo A (Telefónico) | Grupo B (En línea) | Variación | Decisión |
|---|---|---|---|---|
| Tiempo para agendar una cita | 8 minutos promedio | 2 minutos promedio | -75% | Continuar |
| Tasa de abandono del proceso | 25% abandonan la llamada | 9% abandonan el formulario | -64% | Continuar |
| Satisfacción del paciente (NPS) | 38 puntos base | 51 puntos | +13 puntos | Continuar |
| Citas canceladas / reprogramadas | 12% de citas agendadas | 8% de citas agendadas | -33% | Continuar |

### Observabilidad

| Pilar | Qué se recopila | Herramienta |
|---|---|---|
| Logs | Intentos de agendamiento, errores de validación, paciente_id, médico_id, horario, resultado, timestamp | ELK Stack / Datadog |
| Métricas | Citas/hora, tasa de error por endpoint, latencia módulo disponibilidad, notificaciones enviadas | Prometheus + Grafana |
| Trazas distribuidas | Flujo: Frontend → API Gateway → Servicio Citas → BD Disponibilidad → Servicio Notificaciones → Respuesta | Jaeger / AWS X-Ray |

> **¿POR QUÉ?** El A/B testing compara objetivamente el nuevo flujo contra el proceso telefónico con datos reales.
>
> **¿PARA QUÉ?** Para decidir, con evidencia (-75% tiempo, +13 NPS), continuar la expansión del agendamiento en línea.

### Hotfixes Post-Producción (Shift Right — HU-03)

| ID Bug | Descripción | Severidad | Origen | Rama Git | Estado |
|---|---|---|---|---|---|
| [BUG-006](../bugs/BUG-006.md) | Log no registra motivo de rechazo cuando anticipación es insuficiente | Baja | Observabilidad Producción | `hotfix/BUG-006-log-motivo-rechazo` | Abierto — Pendiente PR |
| [BUG-007](../bugs/BUG-007.md) | Latencia módulo disponibilidad sube a 4.2 seg en horas pico 7–9 AM | Media | Monitoreo Producción | `hotfix/BUG-007-latencia-pico` | En Análisis |
| [BUG-008](../bugs/BUG-008.md) | Email confirmación llega en 4.5 min superando límite de 2 minutos | Media | Synthetic Testing ST-04 | `hotfix/BUG-008-email-lento` | En Corrección |
| [BUG-009](../bugs/BUG-009.md) | Formulario agendamiento no guarda especialidad al retroceder | Media | A/B Testing | `hotfix/BUG-009-formulario-estado` | En Corrección |

> **¿POR QUÉ?** Estos defectos sólo eran detectables en producción (tráfico real, latencia de proveedores externos).
>
> **¿PARA QUÉ?** Para demostrar el valor complementario del Shift Right frente al Shift Left.

Ver detalle ampliado en [`testing/shift-left-right-testing.md`](../testing/shift-left-right-testing.md).

---

## 🌳 Control de Versiones (Git) — Sprint 2

| Tipo de rama | Nombre(s) |
|---|---|
| Feature | `feature/sprint2-HU-03` |
| Bugfix | `bugfix/BUG-001-doble-agendamiento` |
| Release | `release/sprint2` |
| Tags de versión | `v1.1.0-sprint2`, `v1.1.1-BUG-001`, `v1.1.0-canary-10`, `v1.1.0-canary-30`, `v1.1.0-canary-70` |

### Commit messages (Conventional Commits)

```
feat(appointments): selección especialidad médico horario [HU-03]
feat(appointments): validación disponibilidad horarios [HU-03]
feat(appointments): regla anticipación mínima 2h [HU-03]
feat(appointments): notificación email confirmación [HU-03]
ci(pipeline): integration tests citas-disponibilidad [HU-03]
fix(appointments): validación unicidad paciente-horario [BUG-001]
test(appointments): TC-1 TC-2 TC-3 agendamiento [HU-03]
release: Sprint 2 — HU-03 Agendamiento de Citas
```

### Resultado del Pipeline CI/CD

| HU | Unit Tests | Integration Tests | BDD | Security | Static | Resultado CI |
|---|---|---|---|---|---|---|
| HU-03 | 320/320 PASA | 83/85 — BUG-001 | 3 escenarios BDD | 18 checks OK | 52 reglas OK | 🔴 ROJO — BUILD BLOQUEADO |
| HU-03 (fix BUG-001) | 320/320 PASA | 85/85 PASA | 3 escenarios BDD | 18 checks OK | 52 reglas OK | 🟢 VERDE — PR Aprobado |

> **¿POR QUÉ?** Sprint 2 es el único que genera, además del tag de release y del tag de hotfix, tres tags adicionales de tipo canary (10%, 30%, 70%): esto documenta en el propio repositorio el avance progresivo del despliegue en producción mediante Shift Right Testing, algo que no ocurre en los demás sprints porque HU-03 es la única historia liberada de forma gradual.
>
> **¿PARA QUÉ?** Para que el control de versiones documente con precisión qué código corresponde a qué historia o defecto.

---
⬅️ [Sprint 1 — Acceso al Sistema](sprint-1-acceso-sistema.md) · ➡️ [Sprint 3 — Cancelación y Reprogramación](sprint-3-cancelacion-reprogramacion.md)

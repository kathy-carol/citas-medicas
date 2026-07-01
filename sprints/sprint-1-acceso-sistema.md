# Sprint 1 — Acceso al Sistema

**Historias:** HU-01 (Registro de paciente), HU-02 (Inicio de sesión)
**Release:** `v1.0.0-sprint1`

## Objetivo
Construir la base de acceso al sistema: registro e inicio de sesión de pacientes.

> **¿POR QUÉ?** Antes de poder agendar, cancelar o visualizar cualquier cita, el sistema necesita saber quién es el usuario. El registro (HU-01) y el inicio de sesión (HU-02) son la base de identidad y seguridad sobre la cual se apoyan todas las demás funcionalidades; por eso se priorizan como Alta y se desarrollan en el primer sprint.
>
> **¿PARA QUÉ?** Para entregar, desde el primer incremento, un producto mínimo viable que permita a un paciente crear una cuenta y autenticarse, habilitando así el desarrollo seguro de las funcionalidades de negocio (agendar, cancelar, ver agenda) en los sprints siguientes.

---

## 🔁 Flujo visual Kanban — Paso a paso

> Para principiantes: el tablero Kanban tiene 8 columnas que representan el camino que recorre cada tarjeta (Historia de Usuario) desde que se identifica hasta que se entrega. Aquí se muestra ese recorrido completo aplicado a HU-01 y HU-02.

| Paso | Columna Kanban | Qué significa (para principiantes) | Actividad realizada | Responsable | Resultado |
|---|---|---|---|---|---|
| 1 | **PENDIENTE** | Es la "fila de espera" del tablero. La tarea ya fue identificada pero el equipo todavía no comenzó a trabajar en ella. | Análisis de requisitos de registro (HU-01) e inicio de sesión (HU-02). Preguntas: ¿verificación de correo? ¿política de contraseña? ¿bloqueo por intentos fallidos? | QA + Product Owner | Requisitos clarificados: verificación de correo obligatoria, contraseña mínimo 8 caracteres, bloqueo tras 3 intentos fallidos |
| 2 | **EN DESARROLLO** | El equipo de desarrollo está escribiendo el código que construye la funcionalidad. | Implementación del formulario de registro, validaciones, verificación de duplicados y módulo de verificación por correo (HU-01); módulo de autenticación, control de intentos y recuperación de contraseña (HU-02). | Desarrollador A | Funcionalidad de registro e inicio de sesión implementada |
| 3 | **DESARROLLO FINALIZADO** | El código ya está escrito. Se revisa entre compañeros (Code Review) y se confirma que compila (build) antes de pasar a pruebas. | Code review realizado para HU-01 y HU-02. Integración entre ambos módulos verificada. Build exitoso en entorno de desarrollo. | Dev + Tech Lead | Código aprobado, listo para pruebas QA |
| 4 | **EN QA** | El equipo de Calidad (QA) prueba la funcionalidad contra los criterios de aceptación, buscando errores antes de que el usuario final los vea. | Ejecución de TC-1, TC-2, TC-3 de HU-01 y HU-02. Verificación de criterios CA-1 a CA-5. Detección de BUG-002 y BUG-003. | QA Engineer | BUG-002: login sin confirmar correo. BUG-003: contador de intentos fallidos no se reinicia |
| 5 | **EN PROCESO** | Si QA encontró un error (bug), la tarjeta regresa aquí para que el desarrollador lo corrija y se repitan las pruebas. | Corrección de BUG-002 (bloqueo de login hasta confirmar correo) y BUG-003 (reinicio del contador tras login exitoso). Re-ejecución de todos los casos de prueba. | Desarrollador A + QA | BUG-002 y BUG-003 cerrados. Todos los TCs en PASSED |
| 6 | **UAT** | "User Acceptance Testing" (Pruebas de Aceptación de Usuario): personas reales (pacientes, médicos) y el Product Owner verifican que la funcionalidad resuelve su necesidad. | Pruebas con pacientes reales en entorno staging: registro y posterior inicio de sesión. Validación del Product Owner. | PO + Usuarios finales | Todos los usuarios validan el registro y el inicio de sesión correctamente |
| 7 | **APROBADO** | El Product Owner y QA dan el visto bueno final: la historia cumple todos los criterios y está lista para entregarse. | Historias revisadas y aprobadas por QA y Product Owner. Todos los criterios CA-1 a CA-5 de HU-01 y HU-02 verificados. | QA + Product Owner | HU-01 y HU-02 formalmente aprobadas |
| 8 | **FINALIZADO** | La tarjeta se mueve a la última columna: la funcionalidad queda incluida en el incremento de producto entregado en este Sprint. | Tarjetas movidas a la columna Finalizado. Funcionalidad disponible como parte del incremento Sprint 1 (release `v1.0.0-sprint1`). | Scrum Master | HU-01 y HU-02 incluidas en el incremento de producto |

> **¿POR QUÉ?** Integrar el flujo Kanban paso a paso dentro de cada Sprint conecta visualmente el tablero con el detalle técnico de Integración Continua (pruebas, código y control de versiones), evitando que ambos documentos se vean como fuentes separadas.
>
> **¿PARA QUÉ?** Para que cualquier persona, incluso sin experiencia previa en Scrum o Kanban, entienda en una sola tabla por qué la tarjeta pasó por cada columna del tablero y qué se logró en cada una.

---

## Paso 1 — Análisis (Pendiente → En Desarrollo)

| HU | Requisitos funcionales | Preguntas al cliente/PO | Resultado del análisis |
|---|---|---|---|
| HU-01 | El paciente ingresa nombre completo, correo electrónico, contraseña, teléfono y número de documento de identidad | ¿Se requiere verificación del correo electrónico antes de activar la cuenta?; ¿Qué nivel de seguridad se exige para la contraseña?; ¿Se permite el registro mediante cuentas de redes sociales? | Verificación de correo obligatoria antes de activar la cuenta; contraseña con mínimo 8 caracteres incluyendo letras y números; registro con redes sociales queda fuera del alcance inicial |
| HU-02 | El paciente ingresa correo y contraseña para autenticarse y acceder a su cuenta | ¿Cuántos intentos fallidos se permiten antes de bloquear la cuenta?; ¿Se requiere una opción de "recordar sesión"?; ¿Existe un mecanismo de recuperación de contraseña? | Máximo 3 intentos fallidos consecutivos antes de un bloqueo temporal de 15 minutos; opción "Olvidé mi contraseña" obligatoria; sesión expira tras 30 minutos de inactividad |

> **¿POR QUÉ?** El análisis se realiza antes de escribir una sola línea de código (principio de Shift Left Testing) porque el costo de corregir una ambigüedad de requisitos es mínimo en esta etapa y crece exponencialmente si se detecta en producción. El QA participa desde la Sprint Planning para anticipar reglas de negocio.
>
> **¿PARA QUÉ?** Para que el equipo no inicie codificación con ambigüedades, reduciendo retrabajo y defectos tardíos (Shift Left).

## Paso 2 — Desarrollo (Componentes técnicos)

| HU | Componente | Descripción técnica |
|---|---|---|
| HU-01 | Formulario de registro | Pantalla con campos: nombre completo, correo, contraseña, teléfono y documento de identidad |
| HU-01 | Validación de datos | Verificación de formato de correo y cumplimiento de la política de contraseña segura |
| HU-01 | Verificación de duplicados | Consulta en base de datos para evitar registrar un correo ya existente |
| HU-01 | Módulo de verificación | Envío de correo con enlace de activación de cuenta |
| HU-01 | Confirmación de registro | Pantalla de éxito indicando que debe confirmar su correo para activar la cuenta |
| HU-02 | Módulo de autenticación | Pantalla de inicio de sesión con campos de correo y contraseña |
| HU-02 | Validación de credenciales | Verificación contra la base de datos con contraseñas almacenadas de forma encriptada |
| HU-02 | Control de intentos fallidos | Bloqueo temporal de la cuenta tras 3 intentos fallidos consecutivos |
| HU-02 | Recuperación de contraseña | Envío de enlace de restablecimiento de contraseña al correo del paciente |
| HU-02 | Gestión de sesión | Generación de token de sesión con expiración por inactividad |

> **¿POR QUÉ?** Cada componente se implementa como una unidad verificable de forma independiente (single responsibility), lo que facilita las pruebas unitarias (TDD) y el control de versiones por commit atómico en Git, manteniendo trazabilidad entre código y requisito.
>
> **¿PARA QUÉ?** Para construir componentes pequeños, verificables y versionables mediante commits atómicos en Git.

## Paso 3 — Desarrollo Finalizado (Revisión de código)

| HU | Verificación | Estado |
|---|---|---|
| HU-01 | Código revisado por par (Code Review) | ✅ Completado |
| HU-01 | Integración con base de datos de usuarios | ✅ Completado |
| HU-01 | Integración con servicio de envío de correos | ✅ Completado |
| HU-01 | Build exitoso en entorno de desarrollo | ✅ Completado |
| HU-02 | Código revisado por par (Code Review) | ✅ Completado |
| HU-02 | Integración con módulo de registro (HU-01) | ✅ Completado |
| HU-02 | Integración con módulo de seguridad y encriptación | ✅ Completado |
| HU-02 | Build exitoso en entorno de desarrollo | ✅ Completado |

> **¿POR QUÉ?** El Code Review y el build automático conforman la primera puerta de calidad del pipeline de Integración Continua: ningún cambio avanza a QA si no compila y no ha sido revisado por al menos un par, evitando que errores evidentes lleguen a etapas costosas de prueba.
>
> **¿PARA QUÉ?** Para garantizar que nada avanza a QA sin Code Review y build exitoso (primera puerta de calidad del CI).

## Paso 4 — En QA: Criterios de Aceptación

| HU | # | Criterio de Aceptación |
|---|---|---|
| HU-01 | CA-1 | El paciente debe completar todos los campos obligatorios del formulario de registro |
| HU-01 | CA-2 | El sistema debe validar que el correo electrónico no esté previamente registrado |
| HU-01 | CA-3 | La contraseña debe cumplir la política de seguridad (mínimo 8 caracteres, letras y números) |
| HU-01 | CA-4 | El sistema debe enviar un correo de verificación al paciente tras el registro |
| HU-01 | CA-5 | La cuenta no se activa hasta que el paciente confirme su correo electrónico |
| HU-02 | CA-1 | El paciente debe ingresar un correo y una contraseña válidos para acceder al sistema |
| HU-02 | CA-2 | El sistema debe bloquear la cuenta temporalmente tras 3 intentos fallidos consecutivos |
| HU-02 | CA-3 | El sistema debe ofrecer la opción "Olvidé mi contraseña" |
| HU-02 | CA-4 | Las contraseñas deben almacenarse y transmitirse de forma encriptada |
| HU-02 | CA-5 | Al iniciar sesión exitosamente, el paciente debe acceder a su panel principal |

> **¿POR QUÉ?** Los criterios de aceptación (ATDD) traducen la necesidad de negocio en condiciones verificables y objetivas de "terminado" (Definition of Done), de modo que QA, desarrollo y Product Owner compartan el mismo entendimiento antes de iniciar las pruebas.
>
> **¿PARA QUÉ?** Para fijar la Definición de 'Terminado' compartida entre negocio, desarrollo y QA (ATDD).

### Escenarios Given-When-Then (BDD)

| HU | Escenario | Given (Dado) | When (Cuando) | Then (Entonces) |
|---|---|---|---|---|
| HU-01 | Exitoso | El paciente completa el formulario con datos válidos y un correo no registrado | Envía el formulario de registro | El sistema crea la cuenta en estado inactivo y envía un correo de verificación |
| HU-01 | Error – Correo duplicado | Existe una cuenta registrada con ese correo | El paciente intenta registrarse usando ese mismo correo | Se muestra: "Este correo ya está registrado" |
| HU-01 | Error – Contraseña débil | El paciente ingresa una contraseña que no cumple la política de seguridad | Envía el formulario de registro | Se muestra: "La contraseña debe tener al menos 8 caracteres, incluyendo letras y números" |
| HU-02 | Exitoso | El paciente está registrado y tiene credenciales válidas | Ingresa el correo y la contraseña correctos | El sistema lo autentica y muestra su panel principal |
| HU-02 | Error – Credenciales incorrectas | El paciente ingresa una contraseña incorrecta | Intenta iniciar sesión | Se muestra: "Correo o contraseña incorrectos" |
| HU-02 | Error – Cuenta bloqueada | El paciente ha fallado 3 intentos de inicio de sesión consecutivos | Intenta iniciar sesión nuevamente | Se muestra: "Cuenta bloqueada temporalmente. Intente nuevamente en 15 minutos" |

> **¿POR QUÉ?** Los escenarios Given-When-Then (BDD) describen el comportamiento esperado en lenguaje natural y comprensible para todo el equipo (negocio, desarrollo y QA), sirviendo como puente entre el criterio de aceptación abstracto y el caso de prueba ejecutable.
>
> **¿PARA QUÉ?** Para que cualquier integrante comprenda el comportamiento esperado antes de automatizar la prueba (BDD).

### Casos de Prueba

| HU | Caso | Objetivo | Pasos | Resultado Esperado |
|---|---|---|---|---|
| HU-01 | TC-1 | Validar registro exitoso | 1. Completar formulario con datos válidos 2. Presionar Registrarse | Cuenta creada en estado inactivo y correo de verificación enviado |
| HU-01 | TC-2 | Validar correo duplicado | 1. Ingresar un correo ya registrado 2. Presionar Registrarse | Mensaje: "Este correo ya está registrado" |
| HU-01 | TC-3 | Validar contraseña débil | 1. Ingresar una contraseña de 4 caracteres 2. Presionar Registrarse | Mensaje de error de política de contraseña |
| HU-02 | TC-1 | Validar inicio de sesión exitoso | 1. Ingresar correo y contraseña válidos 2. Presionar Iniciar sesión | Acceso concedido y panel principal mostrado |
| HU-02 | TC-2 | Validar bloqueo por intentos fallidos | 1. Ingresar contraseña incorrecta 3 veces consecutivas | Mensaje: "Cuenta bloqueada temporalmente" |
| HU-02 | TC-3 | Validar recuperación de contraseña | 1. Seleccionar "Olvidé mi contraseña" 2. Ingresar el correo registrado | Correo con enlace de restablecimiento enviado |

> **¿POR QUÉ?** Diseñar los casos de prueba antes o durante el desarrollo (no después) permite que QA esté listo para validar desde el primer commit, acortando el ciclo de retroalimentación y evitando cuellos de botella al final del sprint.
>
> **¿PARA QUÉ?** Para que QA ejecute pruebas reproducibles con pasos y resultados definidos de antemano.

### Gestión de Defectos (QA)

| HU | ID Bug | Descripción | Severidad | Acción |
|---|---|---|---|---|
| HU-01 | [BUG-002](../bugs/BUG-002.md) | El sistema permite iniciar sesión con una cuenta sin confirmar el correo electrónico | Media | La tarjeta regresa a la columna En Desarrollo |
| HU-02 | [BUG-003](../bugs/BUG-003.md) | El contador de intentos fallidos no se reinicia tras un inicio de sesión exitoso, provocando bloqueos prematuros | Media | La tarjeta regresa a la columna En Desarrollo |

> **¿POR QUÉ?** La gestión formal de defectos (ID, severidad, acción, estado) garantiza trazabilidad completa: cada bug queda vinculado a la historia que lo originó y al commit que lo corrige, lo que es indispensable para auditar la calidad del incremento.
>
> **¿PARA QUÉ?** Para mantener trazabilidad entre defecto, historia origen, rama bugfix y commit asociado en Git.

## Paso 5 — En Proceso: Corrección y Re-validación

| HU | Corrección aplicada | Re-ejec. TC-1 | Re-ejec. TC-2 | Re-ejec. TC-3 |
|---|---|---|---|---|
| HU-01 | Se agrega bloqueo de inicio de sesión hasta que el paciente confirme su correo electrónico | Registro exitoso — PASSED | Correo duplicado — PASSED | Contraseña débil — PASSED |
| HU-02 | Se reinicia el contador de intentos fallidos al autenticarse correctamente | Inicio de sesión exitoso — PASSED | Bloqueo por intentos fallidos — PASSED | Recuperación de contraseña — PASSED |

> **¿POR QUÉ?** Re-ejecutar la batería completa de casos de prueba tras cada corrección (regresión) asegura que el arreglo del defecto no introdujo nuevos problemas, cerrando el ciclo de calidad antes de avanzar a UAT.
>
> **¿PARA QUÉ?** Para confirmar mediante regresión que la corrección no introdujo un nuevo defecto antes de pasar a UAT.

## Paso 6 — UAT: Pruebas de Aceptación de Usuario

| HU | Actividad | Resultado |
|---|---|---|
| HU-01 | Registrarse con datos válidos | Aprobado — cuenta creada y correo de verificación recibido |
| HU-01 | Intentar registrarse con un correo ya utilizado | Aprobado — mensaje de error correcto |
| HU-02 | Iniciar sesión con credenciales correctas | Aprobado — acceso concedido al panel principal |
| HU-02 | Intentar iniciar sesión con datos incorrectos repetidamente | Aprobado — bloqueo temporal funcionando correctamente |

> **¿POR QUÉ?** El UAT involucra a usuarios reales (pacientes, médicos) y al Product Owner para validar que el producto resuelve el problema de negocio desde la perspectiva del usuario final, no solo desde la perspectiva técnica de QA.
>
> **¿PARA QUÉ?** Para validar con usuarios reales y el Product Owner que el sistema resuelve el problema de negocio.

## Pasos 7-8 — Aprobado y Finalizado / Daily Scrum

**HU-01, HU-02 — APROBADA(S) Y FINALIZADA(S).** Todos los criterios verificados, defectos cerrados, UAT satisfactorio.

### Ejemplo de Daily Scrum

| HU | ¿Qué hice ayer? | ¿Qué haré hoy? | ¿Tengo impedimentos? |
|---|---|---|---|
| HU-02 | Implementé la validación de credenciales y el control de intentos fallidos | Integraré la recuperación de contraseña y moveré la tarjeta a Desarrollo Finalizado | Ninguno por el momento |

> **¿POR QUÉ?** El Daily Scrum sincroniza al equipo y expone impedimentos lo antes posible.
>
> **¿PARA QUÉ?** Para que el Scrum Master gestione activamente los bloqueos y el Sprint avance hacia su objetivo.

## Control de Etapas — Finalizadas y Pendientes

| HU | Etapa | Estado | Detalle |
|---|---|---|---|
| HU-01 | Análisis | Finalizada | Requisitos y reglas de registro definidos con el PO |
| HU-01 | Desarrollo | Finalizada | Formulario, validaciones, verificación de duplicados y envío de correo implementados |
| HU-01 | Desarrollo Finalizado | Finalizada | Code review y build exitoso completados |
| HU-01 | En QA | Finalizada | CA-1 a CA-5, 3 escenarios Gherkin y TC-1 a TC-3 ejecutados |
| HU-01 | En Proceso (corrección) | Finalizada | BUG-002 corregido y validado |
| HU-01 | UAT | Finalizada | Aprobado por paciente y Product Owner |
| HU-01 | Aprobado | Finalizada | Todos los criterios verificados |
| HU-01 | Finalizado | Finalizada | Incluido en release v1.0.0-sprint1 |
| HU-02 | Análisis | Finalizada | Reglas de bloqueo e intentos fallidos definidas con el PO |
| HU-02 | Desarrollo | Finalizada | Autenticación, control de intentos, recuperación y sesión implementados |
| HU-02 | Desarrollo Finalizado | Finalizada | Code review y build exitoso completados |
| HU-02 | En QA | Finalizada | CA-1 a CA-5, 3 escenarios Gherkin y TC-1 a TC-3 ejecutados |
| HU-02 | En Proceso (corrección) | Finalizada | BUG-003 corregido y validado |
| HU-02 | UAT | Finalizada | Aprobado por paciente y Product Owner |
| HU-02 | Aprobado | Finalizada | Todos los criterios verificados |
| HU-02 | Finalizado | Finalizada | Incluido en release v1.0.0-sprint1 |

**No quedan etapas pendientes:** todas las historias completaron el recorrido completo del tablero Kanban (8/8 etapas).

> **¿POR QUÉ?** Registrar el estado de cada una de las 8 etapas por historia distingue entre "Finalizada" funcionalmente y el seguimiento que sigue abierto en producción.
>
> **¿PARA QUÉ?** Para que cualquier stakeholder audite, etapa por etapa, qué está completamente cerrado y qué sigue en curso.

---

## 🌳 Control de Versiones (Git) — Sprint 1

| Tipo de rama | Nombre(s) |
|---|---|
| Feature | `feature/sprint1-HU-01`, `feature/sprint1-HU-02` |
| Bugfix | `bugfix/BUG-002-login-sin-confirmar`, `bugfix/BUG-003-contador-intentos` |
| Release | `release/sprint1` |
| Tags de versión | `v1.0.0-sprint1`, `v1.0.1-BUG-002`, `v1.0.2-BUG-003` |

### Commit messages (Conventional Commits)

```
feat(auth): formulario registro paciente [HU-01]
feat(auth): validación correo y contraseña [HU-01]
feat(auth): verificación duplicados correo [HU-01]
feat(auth): envío email activación cuenta [HU-01]
test(auth): TC-1 TC-2 TC-3 registro paciente [HU-01]
fix(auth): bloquear login sin confirmar correo [BUG-002]
feat(auth): módulo autenticación login [HU-02]
feat(auth): control intentos fallidos y bloqueo [HU-02]
feat(auth): recuperación contraseña por email [HU-02]
test(auth): TC-1 TC-2 TC-3 inicio sesión [HU-02]
fix(auth): reiniciar contador tras login exitoso [BUG-003]
release: Sprint 1 — HU-01 + HU-02 entregadas
```

### Resultado del Pipeline CI/CD

| HU | Unit Tests | Integration Tests | BDD | Security | Static | Resultado CI |
|---|---|---|---|---|---|---|
| HU-01 | 64/64 PASA | 17/17 PASA | 3 escenarios BDD | 18 checks OK | 52 reglas OK | 🟢 VERDE — PR Aprobado |
| HU-02 | 58/58 PASA | 15/15 PASA | 3 escenarios BDD | 18 checks OK | 52 reglas OK | 🟢 VERDE — PR Aprobado |

> **¿POR QUÉ?** Cada historia de usuario se desarrolla en su propia rama feature, partiendo de develop, lo que aísla el trabajo en curso y evita que código inestable afecte a otros desarrolladores. Los bugs se corrigen en ramas bugfix de muy corta duración, separadas del feature, para mantener un historial limpio y permitir reversiones puntuales sin afectar la funcionalidad completa. El tag de versión (v1.0.0-sprint1) marca el punto exacto de release entregado al negocio, sirviendo como referencia inmutable para auditoría y rollback.
>
> **¿PARA QUÉ?** Para que el control de versiones documente con precisión qué código corresponde a qué historia o defecto.

---
⬅️ [Tablero Kanban](../docs/kanban-board.md) · ➡️ [Sprint 2 — Agendamiento de Citas](sprint-2-agendamiento-citas.md)

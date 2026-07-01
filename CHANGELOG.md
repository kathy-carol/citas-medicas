# Changelog

Todas las versiones notables de este proyecto se documentan en este archivo.
El formato está basado en [Keep a Changelog](https://keepachangelog.com/es-ES/1.0.0/) y este proyecto usa [Versionado Semántico](https://semver.org/lang/es/).

## [v2.0.1-BUG-005] — Sprint 4 (hotfix)
### Corregido
- BUG-005: la agenda del médico no se actualizaba automáticamente al reprogramar una cita; se implementó notificación push en tiempo real.

## [v2.0.0] — Sprint 4 — Sistema Completo
### Agregado
- HU-05: Vista de agenda diaria del médico (calendario, detalle de cita, estado Atendida/No asistió, filtro de fecha, actualización en tiempo real).
- Integración completa con HU-03 (creación de citas) y HU-04 (cancelación/reprogramación).

> Primera versión funcionalmente íntegra de extremo a extremo — las 5 historias de usuario del backlog quedan completas. Incremento MAYOR de versión.

## [v1.2.1-BUG-004] — Sprint 3 (hotfix)
### Corregido
- BUG-004: al reprogramar una cita, el horario original no se liberaba en base de datos.

## [v1.2.0-sprint3] — Sprint 3 — Cancelación y Reprogramación
### Agregado
- HU-04: Listado de citas activas, acción de cancelar, acción de reprogramar, regla de anticipación de 3 horas, notificación automática al médico, límite de 2 reprogramaciones por cita.

## [v1.1.0-canary-70] — Post Sprint 2 (Shift Right)
### En curso
- Canary Release Fase 3: 70% de pacientes con agendamiento en línea activado. Tasa de error 0.5%, bajo el umbral.

## [v1.1.0-canary-30] — Post Sprint 2 (Shift Right)
### Superado
- Canary Release Fase 2: 30% de pacientes. Citas confirmadas correctamente > 95%.

## [v1.1.0-canary-10] — Post Sprint 2 (Shift Right)
### Superado
- Canary Release Fase 1: 10% de pacientes piloto. Tasa de error < 1%.

## [v1.1.1-BUG-001] — Sprint 2 (hotfix)
### Corregido
- BUG-001: el sistema permitía agendar dos citas al mismo paciente en el mismo horario (doble agendamiento). Detectado por pruebas de integración del pipeline CI/CD.

## [v1.1.0-sprint2] — Sprint 2 — Agendamiento de Citas Médicas
### Agregado
- HU-03: Selección de especialidad/médico/horario, validación de disponibilidad, regla de anticipación mínima (2 horas), notificación de confirmación por correo, resumen de cita.
- Aplicación completa de ATDD, BDD y TDD (clase `GestorCitas`).

## [v1.0.2-BUG-003] — Sprint 1 (hotfix)
### Corregido
- BUG-003: el contador de intentos fallidos no se reiniciaba tras un inicio de sesión exitoso.

## [v1.0.1-BUG-002] — Sprint 1 (hotfix)
### Corregido
- BUG-002: el sistema permitía iniciar sesión con una cuenta sin confirmar el correo electrónico.

## [v1.0.0-sprint1] — Sprint 1 — Acceso al Sistema
### Agregado
- HU-01: Registro de paciente (formulario, validaciones, verificación de duplicados, verificación por correo).
- HU-02: Inicio de sesión (autenticación, control de intentos fallidos, recuperación de contraseña, gestión de sesión).

---

## 🚧 En seguimiento (Shift Right — sin versión liberada aún)

| ID Bug | Descripción | Estado |
|---|---|---|
| BUG-006 | Log no registra motivo de rechazo por anticipación insuficiente | Abierto — Pendiente de PR |
| BUG-007 | Latencia del módulo de disponibilidad en horas pico (4.2s) | En Análisis |
| BUG-008 | Email de confirmación lento (4.5 min, límite 2 min) | En Corrección |
| BUG-009 | Formulario de agendamiento no conserva estado al retroceder | En Corrección |

Ver detalle: [`bugs/bugs-consolidados.md`](bugs/bugs-consolidados.md)

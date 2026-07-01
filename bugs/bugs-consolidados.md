# 🐛 Consolidado de Defectos — Todas las Etapas y Sprints

Totalidad de los **9 defectos** identificados: **5 vía Shift Left** (QA y pipeline CI/CD durante los Sprints) y **4 vía Shift Right** (monitoreo, pruebas sintéticas, A/B testing y observabilidad en producción, posteriores al Sprint 2).

## Tabla maestra

| ID Bug | HU | Sprint | Descripción | Severidad | Prioridad | Origen | Fase de detección | Etapa Kanban | Rama Git | Tag versión | Estado final |
|---|---|---|---|---|---|---|---|---|---|---|---|
| [BUG-001](BUG-001.md) | HU-03 | Sprint 2 | Doble agendamiento para el mismo paciente y horario | Alta | P1 | Shift Left | CI/CD — Integration Tests (83/85 pruebas pasaron) | En QA → En Proceso | `bugfix/BUG-001-doble-agendamiento` | v1.1.1-BUG-001 | 🟢 Cerrado |
| [BUG-002](BUG-002.md) | HU-01 | Sprint 1 | Permite iniciar sesión sin confirmar el correo electrónico | Media | P2 | Shift Left | QA Paso 4 — Casos de prueba | En QA → En Proceso | `bugfix/BUG-002-login-sin-confirmar` | v1.0.1-BUG-002 | 🟢 Cerrado |
| [BUG-003](BUG-003.md) | HU-02 | Sprint 1 | Contador de intentos fallidos no se reinicia tras login exitoso | Media | P2 | Shift Left | QA Paso 4 — Casos de prueba | En QA → En Proceso | `bugfix/BUG-003-contador-intentos` | v1.0.2-BUG-003 | 🟢 Cerrado |
| [BUG-004](BUG-004.md) | HU-04 | Sprint 3 | Al reprogramar, no se libera el horario original | Alta | P1 | Shift Left | QA Paso 4 — Casos de prueba | En QA → En Proceso | `bugfix/BUG-004-horario-no-liberado` | v1.2.1-BUG-004 | 🟢 Cerrado |
| [BUG-005](BUG-005.md) | HU-05 | Sprint 4 | Agenda no se actualiza automáticamente al reprogramar | Media | P2 | Shift Left | QA Paso 4 — Casos de prueba | En QA → En Proceso | `bugfix/BUG-005-agenda-sin-actualizar` | v2.0.1-BUG-005 | 🟢 Cerrado |
| [BUG-006](BUG-006.md) | HU-03 | Post Sprint 2 | Log no registra motivo de rechazo por anticipación insuficiente | Baja | P3 | Shift Right | Observabilidad en Producción (Paso 6) | Producción (post-Finalizado) | `hotfix/BUG-006-log-motivo-rechazo` | — | 🟡 Abierto — Pendiente de PR |
| [BUG-007](BUG-007.md) | HU-03 | Post Sprint 2 | Latencia del módulo de disponibilidad sube a 4.2s en horas pico | Media | P2 | Shift Right | Monitoreo en Producción (Grafana) | Producción (post-Finalizado) | `hotfix/BUG-007-latencia-pico` | — | 🟡 En Análisis |
| [BUG-008](BUG-008.md) | HU-03 | Post Sprint 2 | Email de confirmación llega en 4.5 min (límite: 2 min) | Media | P2 | Shift Right | Synthetic Testing — ST-04 | Producción (post-Finalizado) | `hotfix/BUG-008-email-lento` | — | 🟡 En Corrección |
| [BUG-009](BUG-009.md) | HU-03 | Post Sprint 2 | Formulario no guarda especialidad al retroceder | Media | P2 | Shift Right | A/B Testing | Producción (post-Finalizado) | `hotfix/BUG-009-formulario-estado` | — | 🟡 En Corrección |

## Resumen consolidado

| Origen | Cantidad | Cerrados | En seguimiento (abierto/análisis/corrección) |
|---|---|---|---|
| Shift Left (Sprints 1-4) | 5 | 5 | 0 |
| Shift Right (Post Sprint 2) | 4 | 0 | 4 |
| **TOTAL** | **9** | **5** | **4** |

> **¿POR QUÉ?** Consolidar todos los defectos —cerrados en Shift Left y en seguimiento en Shift Right— evita la falsa impresión de un proyecto sin defectos pendientes tras el cierre formal del Sprint.
>
> **¿PARA QUÉ?** Para que mantenimiento y el Product Owner tengan, en un único lugar, el estado real y completo de la calidad en producción.

---
⬅️ [Shift Left / Right Testing](../testing/shift-left-right-testing.md) · ➡️ [Estrategia Git Flow](../git/git-flow-estrategia.md)

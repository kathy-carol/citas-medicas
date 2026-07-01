# 🏷️ Tags y Versiones — Versionado Semántico

Patrón **MAYOR.MENOR.PARCHE** (Semantic Versioning):
- **MAYOR**: cambia con hitos grandes (ej. backlog completo: `v2.0.0`)
- **MENOR**: nuevas funcionalidades — releases de Sprint (ej. `v1.1.0-sprint2`)
- **PARCHE**: correcciones — hotfix (ej. `v1.0.1-BUG-002`)

## Resumen de tags

| Tipo de tag | Cantidad | Descripción |
|---|---|---|
| release | 4 | Un release por cada Sprint completado (Sprint 1–4) |
| hotfix | 5 | Un hotfix por cada bug Shift Left cerrado (BUG-001..005) |
| canary | 3 | Fases de despliegue progresivo HU-03 en producción |

## Línea de tiempo completa de tags

| Tag | Tipo | Sprint / Contexto | Descripción |
|---|---|---|---|
| `v1.0.0-sprint1` | release | Sprint 1 | HU-01 + HU-02 entregadas — Acceso al sistema |
| `v1.0.1-BUG-002` | hotfix (bugfix) | Sprint 1 | Corrección: login sin confirmar correo |
| `v1.0.2-BUG-003` | hotfix (bugfix) | Sprint 1 | Corrección: contador de intentos fallidos |
| `v1.1.0-sprint2` | release | Sprint 2 | HU-03 entregada — Agendamiento de citas |
| `v1.1.1-BUG-001` | hotfix (bugfix) | Sprint 2 | Corrección: doble agendamiento |
| `v1.1.0-canary-10` | canary | Post Sprint 2 | Fase 1 — 10% de pacientes piloto |
| `v1.1.0-canary-30` | canary | Post Sprint 2 | Fase 2 — 30% de pacientes |
| `v1.1.0-canary-70` | canary | Post Sprint 2 | Fase 3 — 70% de pacientes (en curso) |
| `v1.2.0-sprint3` | release | Sprint 3 | HU-04 entregada — Cancelación y reprogramación |
| `v1.2.1-BUG-004` | hotfix (bugfix) | Sprint 3 | Corrección: horario no liberado |
| `v2.0.0` | release (MAYOR) | Sprint 4 | HU-05 entregada — Sistema completo (5/5 historias) |
| `v2.0.1-BUG-005` | hotfix (bugfix) | Sprint 4 | Corrección: agenda sin actualizar en tiempo real |

> **¿POR QUÉ?** Sprint 2 es el único que genera, además del tag de release y del tag de hotfix, tres tags adicionales de tipo canary (10%, 30%, 70%): esto documenta en el propio repositorio el avance progresivo del despliegue en producción mediante Shift Right Testing, algo que no ocurre en los demás sprints porque HU-03 es la única historia liberada de forma gradual.
>
> **¿POR QUÉ (versionado semántico)?** Los releases incrementan MINOR, los hotfix incrementan PATCH, y `v2.0.0` incrementa MAJOR porque cierra el backlog completo (5/5 historias).
>
> **¿PARA QUÉ?** Para que cualquier versión sea un punto de referencia inmutable al que volver (rollback) ante un incidente grave.

---
⬅️ [Convenciones de Commits](convenciones-commits.md) · ➡️ [KPIs de Git](kpis-git.md)

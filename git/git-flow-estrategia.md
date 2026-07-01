# 🌳 Control de Versiones Git — Visión Global del Proyecto

**Estrategia:** Git Flow Adaptado. 5 historias de usuario, 4 Sprints, 9 bugs gestionados en ramas dedicadas.

## Resumen por Historia de Usuario

| Historia de Usuario | Sprint | Rama Feature | Rama Bugfix | Bug | Severidad | Tag Release |
|---|---|---|---|---|---|---|
| HU-01: Registro de Paciente | Sprint 1 | `feature/sprint1-HU-01` | `bugfix/BUG-002-login-sin-confirmar` | BUG-002 | Media / P2 | `v1.0.0-sprint1` |
| HU-02: Inicio de Sesión | Sprint 1 | `feature/sprint1-HU-02` | `bugfix/BUG-003-contador-intentos` | BUG-003 | Media / P2 | `v1.0.0-sprint1` |
| HU-03: Agendar Cita Médica | Sprint 2 | `feature/sprint2-HU-03` | `bugfix/BUG-001-doble-agendamiento` | BUG-001 | Alta / P1 | `v1.1.0-sprint2` |
| HU-04: Cancelar/Reprogramar Cita | Sprint 3 | `feature/sprint3-HU-04` | `bugfix/BUG-004-horario-no-liberado` | BUG-004 | Alta / P1 | `v1.2.0-sprint3` |
| HU-05: Ver Agenda Diaria Médico | Sprint 4 | `feature/sprint4-HU-05` | `bugfix/BUG-005-agenda-sin-actualizar` | BUG-005 | Media / P2 | `v2.0.0` |

## Ramas de larga duración

| Rama | Propósito | Protección | Quién hace merge |
|---|---|---|---|
| `main` | Código en producción estable. Cada merge = release. | Obligatoria (2 aprobaciones + CI) | Tech Lead + PO |
| `develop` | Integración continua de features. Base de Sprints. | Obligatoria (1 aprobación + CI) | Devs (vía PR aprobado) |

> **¿POR QUÉ?** `main` y `develop` son ramas protegidas porque representan el código en producción y la integración estable.
>
> **¿PARA QUÉ?** Para que ningún cambio llegue a producción sin PR, aprobación y CI en verde.

## Ramas de corta duración

| Tipo | Patrón de nombre | Origen | Destino | Duración |
|---|---|---|---|---|
| Feature (HU) | `feature/sprint{N}-HU-{ID}` | `develop` | `develop` | Duración del Sprint |
| Bugfix Shift Left | `bugfix/BUG-{ID}-{desc}` | `develop` | `develop` | < 48 horas |
| Hotfix Producción | `hotfix/BUG-{ID}-{desc}` | `main` | `main` + `develop` | < 24 horas urgente |
| Release Sprint | `release/sprint{N}` | `develop` | `main` + `develop` | 24–48 horas |
| QA / Testing | `qa/sprint{N}-HU-{ID}` | `feature/*` | `develop` (post-QA) | Fase QA Kanban |

> **¿POR QUÉ?** Cada tipo de rama tiene origen/destino predefinidos según su propósito (feature/bugfix desde develop, hotfix desde main).
>
> **¿PARA QUÉ?** Para que cualquiera identifique, solo por el nombre, qué historia, bug o sprint contiene.

## Diagrama del flujo de ramas

```
main     ●─────────────●─────●─────●─────●───────────●──▶
          \           / \   / \   / \   /             \
           \  hotfix /   \ /   \ /   \ /               \
            \  BUG-006-009 (post Sprint 2, en curso)     \
develop  ●───●───●───●───●───●───●───●───●───●───●───●──▶
          \ feature  \ bugfix \ feature\ bugfix \ feature
           HU-01,02   BUG-002/3 HU-03   BUG-001  HU-04...
```

Cada release (`release/sprint{N}`) reúne el trabajo integrado en `develop` y lo publica simultáneamente hacia `main` y de vuelta hacia `develop`, manteniendo ambas ramas sincronizadas.

---
⬅️ [Bugs Consolidados](../bugs/bugs-consolidados.md) · ➡️ [Convenciones de Commits](convenciones-commits.md)

# 🏥 Sistema de Citas Médicas — Integración Continua Completa

> Scrum + Kanban + ATDD/BDD/TDD + Shift Left/Right Testing + Git Flow + Pipeline CI/CD

[![Estado](https://img.shields.io/badge/estado-v2.0.0%20release-brightgreen)]()
[![Sprints](https://img.shields.io/badge/sprints-4%2F4%20completados-blue)]()
[![Historias](https://img.shields.io/badge/historias-5%2F5%20entregadas-blue)]()
[![Bugs](https://img.shields.io/badge/bugs-5%20cerrados%20%7C%204%20en%20seguimiento-yellow)]()
[![Cobertura](https://img.shields.io/badge/cobertura%20CI-95%25-success)]()
[![Build](https://img.shields.io/badge/build-Maven%20%2B%20JDK%2021-orange)]()
[![Tests](https://img.shields.io/badge/tests-JUnit5%20%2B%20Cucumber%20BDD-orange)]()

## ▶️ Código fuente ejecutable

Además de la documentación, este repositorio incluye una **implementación Java completa
y ejecutable** de las 5 Historias de Usuario, con pruebas unitarias (TDD), escenarios BDD
(Cucumber/Gherkin) y una aplicación de consola (`DemoApp`) que recorre los 4 Sprints de
punta a punta e imprime un resumen ✅/❌ por cada criterio de aceptación y cada bug corregido.

```bash
# Compilar y ejecutar las pruebas unitarias (TDD) + escenarios BDD (Cucumber)
mvn test

# Ejecutar la aplicación de demostración end-to-end (Sprint 1 → Sprint 4)
mvn compile exec:java

# Generar el JAR ejecutable
mvn package
java -jar target/sistema-citas-medicas.jar
```

Ver el detalle completo de la implementación en [`docs/como-ejecutar.md`](docs/como-ejecutar.md).

## 📌 Sobre este proyecto

Este repositorio documenta de forma **completa y trazable** el ciclo de vida del Sistema de Citas Médicas: desde el Product Backlog hasta el despliegue en producción, pasando por cada Sprint, cada Historia de Usuario, cada práctica de calidad (ATDD, BDD, TDD, Shift Left/Right) y cada movimiento de control de versiones (Git Flow, commits, ramas, tags).

El contenido está consolidado a partir de 6 fuentes originales del proyecto:

1. `Sistema_Citas_Medicas_SCRUM.docx`
2. `Kanban_SistemaCitasMedicas.docx`
3. `Kanban_SistemaCitasMedicas_Completo.xlsx`
4. `SistemaCitasMedicas.xlsx` (TDD-BDD-ATDD)
5. `Sistema_Citas_Medicas_Shift_Testing.xlsx`
6. `SistemaCitasMedicas_GitVersionControl.xlsx`

### Objetivo

Mostrar la integración continua completa del proyecto: cómo cada Historia de Usuario recorre el ciclo **análisis → desarrollo → pruebas → control de versiones → despliegue**, explicando en cada paso el **por qué** y el **para qué**.

> 🆕 **¿Sin experiencia previa en Scrum/Kanban/CI-CD?** Empieza por [`docs/glosario-principiantes.md`](docs/glosario-principiantes.md), donde se explica cada término técnico en lenguaje simple.

---

## 🗂️ Estructura del repositorio

```
.
├── README.md                          ← Estás aquí
├── pom.xml                            ← Proyecto Maven (Java 21)
├── src/
│   ├── main/java/com/citasmedicas/
│   │   ├── dominio/                   ← Paciente, Medico, Cita, EstadoCita
│   │   ├── excepciones/               ← Una excepción por regla de negocio violada
│   │   ├── repositorio/               ← Repositorios en memoria (Paciente, Medico, Cita)
│   │   ├── notificaciones/            ← NotificacionService (envío de correos simulado)
│   │   ├── seguridad/                 ← PasswordEncoder, RelojSistema
│   │   ├── eventos/                   ← Observer pattern: actualización en tiempo real (BUG-005)
│   │   ├── sprint1/                   ← RegistroService (HU-01), AutenticacionService (HU-02)
│   │   ├── sprint2/                   ← GestorCitas (HU-03)
│   │   ├── sprint3/                   ← GestionCitasPacienteService (HU-04)
│   │   ├── sprint4/                   ← AgendaMedicaService (HU-05)
│   │   └── app/DemoApp.java           ← Punto de entrada ejecutable (recorrido completo)
│   └── test/
│       ├── java/com/citasmedicas/
│       │   ├── sprint1/ sprint2/ sprint3/ sprint4/  ← Pruebas unitarias JUnit5 (TDD)
│       │   ├── bugs/RegresionBugsTest.java          ← Regresión consolidada BUG-001..005
│       │   └── bdd/                                  ← CucumberTestRunner + step definitions
│       └── resources/features/        ← 5 archivos .feature (Gherkin) — uno por HU
├── docs/
│   ├── glosario-principiantes.md      ← Glosario de términos (Scrum, Kanban, ATDD, BDD, TDD, CI/CD...)
│   ├── product-backlog.md             ← Backlog priorizado y planificación de Sprints
│   └── kanban-board.md                ← Tablero Kanban de 8 columnas y su evolución por Sprint
├── sprints/
│   ├── sprint-1-acceso-sistema.md     ← HU-01, HU-02 (Registro e Inicio de sesión)
│   ├── sprint-2-agendamiento-citas.md ← HU-03 (Agendar cita médica)
│   ├── sprint-3-cancelacion-reprogramacion.md ← HU-04 (Cancelar / Reprogramar cita)
│   └── sprint-4-agenda-medico.md      ← HU-05 (Agenda diaria del médico)
├── testing/
│   ├── atdd-bdd-tdd.md                ← Prácticas ATDD, BDD y TDD aplicadas (foco HU-03)
│   └── shift-left-right-testing.md    ← Shift Left (pre-producción) y Shift Right (producción)
├── bugs/
│   ├── bugs-consolidados.md           ← Tabla maestra de los 9 defectos del proyecto
│   └── BUG-001.md ... BUG-009.md      ← Ficha individual de cada bug
├── git/
│   ├── git-flow-estrategia.md         ← Estrategia de ramas (Git Flow adaptado)
│   ├── convenciones-commits.md        ← Conventional Commits usados en el proyecto
│   ├── tags-versiones.md              ← Versionado semántico y tags por Sprint
│   └── kpis-git.md                    ← KPIs de control de versiones
├── CHANGELOG.md                       ← Historial de versiones (Keep a Changelog)
└── CONCLUSIONES.md                    ← Conclusiones de integración continua de extremo a extremo
```

---

## 🧭 Product Vision

Permitir que un **paciente** gestione sus citas médicas en línea de extremo a extremo (registro, login, agendamiento, cancelación/reprogramación) y que el **médico** disponga de una vista operativa confiable de su agenda diaria — reduciendo llamadas telefónicas y coordinación manual.

## 📋 Historias de Usuario (Product Backlog)

| ID | Historia de Usuario | Prioridad | Sprint |
|----|----------------------|-----------|--------|
| HU-01 | Como paciente quiero **registrarme** en el sistema para poder acceder a los servicios de citas médicas | Alta | Sprint 1 |
| HU-02 | Como paciente quiero **iniciar sesión** para acceder a mi cuenta | Alta | Sprint 1 |
| HU-03 | Como paciente quiero **agendar una cita** con un médico disponible para recibir atención médica en el horario que me convenga | Alta | Sprint 2 |
| HU-04 | Como paciente quiero **cancelar o reprogramar** una cita agendada para ajustar mi disponibilidad cuando sea necesario | Media | Sprint 3 |
| HU-05 | Como médico quiero **ver mi agenda diaria** de citas programadas para organizar mi jornada de atención | Baja | Sprint 4 |

Detalle completo de la priorización y justificación de cada Sprint: [`docs/product-backlog.md`](docs/product-backlog.md)

## 🛤️ Roadmap de Sprints

| Sprint | Objetivo | Historias | Release |
|--------|----------|-----------|---------|
| Sprint 1 | Construir la base de acceso al sistema | HU-01, HU-02 | `v1.0.0-sprint1` |
| Sprint 2 | Entregar la funcionalidad principal de negocio | HU-03 | `v1.1.0-sprint2` |
| Sprint 3 | Dar flexibilidad al paciente para gestionar sus citas | HU-04 | `v1.2.0-sprint3` |
| Sprint 4 | Habilitar la vista operativa del médico | HU-05 | `v2.0.0` (sistema completo) |

## 🪧 Tablero Kanban (8 columnas)

```
PENDIENTE → EN DESARROLLO → DESARROLLO FINALIZADO → EN QA → EN PROCESO → UAT → APROBADO → FINALIZADO
```

Ver la evolución completa por Sprint en [`docs/kanban-board.md`](docs/kanban-board.md).

## 🐛 Gestión de defectos

**9 defectos totales**: 5 detectados vía **Shift Left** (QA y pipeline CI/CD durante los Sprints, todos cerrados) y 4 vía **Shift Right** (monitoreo, pruebas sintéticas, A/B testing y observabilidad en producción, en seguimiento).

| Resumen | Cantidad | Cerrados | En seguimiento |
|---------|----------|----------|-----------------|
| Shift Left (Sprints 1-4) | 5 | 5 | 0 |
| Shift Right (Post Sprint 2) | 4 | 0 | 4 |
| **TOTAL** | **9** | **5** | **4** |

Ver detalle completo: [`bugs/bugs-consolidados.md`](bugs/bugs-consolidados.md)

## 🌳 Control de versiones (Git Flow adaptado)

- **`main`** → código en producción estable (protegida, 2 aprobaciones + CI)
- **`develop`** → integración continua de features (protegida, 1 aprobación + CI)
- **`feature/sprint{N}-HU-{ID}`** → desarrollo de una Historia de Usuario
- **`bugfix/BUG-{ID}-{desc}`** → corrección de defectos Shift Left (< 48h)
- **`hotfix/BUG-{ID}-{desc}`** → corrección de defectos Shift Right en producción (< 24h)
- **`release/sprint{N}`** → preparación de la versión oficial de cada Sprint

Ver estrategia completa: [`git/git-flow-estrategia.md`](git/git-flow-estrategia.md)

## 🧪 Prácticas de calidad aplicadas

- **ATDD** (Acceptance Test-Driven Development): criterios de aceptación definidos antes de programar.
- **BDD** (Behavior-Driven Development): escenarios Given-When-Then en Gherkin.
- **TDD** (Test-Driven Development): ciclo Rojo-Verde-Refactor, aplicado en profundidad a la clase `GestorCitas` (HU-03).
- **Shift Left Testing**: pruebas adelantadas a análisis/desarrollo.
- **Shift Right Testing**: validación continua en producción (canary releases, feature toggles, synthetic testing, A/B testing, observabilidad).

Ver detalle: [`testing/atdd-bdd-tdd.md`](testing/atdd-bdd-tdd.md) y [`testing/shift-left-right-testing.md`](testing/shift-left-right-testing.md)

## 📈 KPIs globales de control de versiones

| KPI | Objetivo | Resultado | Estado |
|-----|----------|-----------|--------|
| Ramas feature creadas | 5 | 5 | ✅ CUMPLIDO |
| Ramas bugfix/hotfix creadas | 5 (Shift Left) | 5 cerradas | ✅ CUMPLIDO |
| Pull Requests mergeados | 10 | 10/10 | ✅ CUMPLIDO |
| Tags de versión creados | ≥ 4 (1 por Sprint) | 9 tags | ✅ CUMPLIDO |
| Bugs llegados a `main` sin CI | 0 | 0 | ✅ CUMPLIDO |
| Rollbacks en producción | < 2 por Sprint | 0 | ✅ CUMPLIDO |
| Cobertura de pruebas en CI | > 80% | 95% estimado | ✅ CUMPLIDO |
| UAT aprobado por PO | 5/5 | 5/5 | ✅ CUMPLIDO |

## 🚀 Cómo navegar este repositorio

1. Si eres nuevo en estas metodologías, comienza por el [Glosario para principiantes](docs/glosario-principiantes.md).
2. Revisa el [Product Backlog](docs/product-backlog.md) para entender el "qué" y el "por qué" de la priorización.
3. Entra a cada Sprint en orden (`sprints/sprint-1-...md` → `sprint-4-...md`) para ver el recorrido paso a paso de cada Historia de Usuario por las 8 columnas del Kanban.
4. Consulta `bugs/` para el detalle de cada defecto y su trazabilidad con commits/ramas.
5. Consulta `git/` para entender la convención de ramas, commits y tags usada en todo el proyecto.
6. Lee [`CONCLUSIONES.md`](CONCLUSIONES.md) para una síntesis de cómo todas las prácticas se refuerzan entre sí.

## 📄 Licencia

Este proyecto se distribuye bajo licencia MIT — ver [`LICENSE`](LICENSE).

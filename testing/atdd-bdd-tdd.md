# 🧪 ATDD, BDD y TDD — Prácticas de Calidad Aplicadas

Este documento consolida la aplicación en profundidad de **ATDD**, **BDD** y **TDD** al proyecto, tomando como caso principal **HU-03 (Agendamiento de citas médicas)** — la historia de mayor criticidad de negocio, donde estas tres prácticas se aplicaron de forma completa y demuestran su trazabilidad mutua.

## Relación ATDD → BDD → TDD

| Fase | Resultado |
|---|---|
| **ATDD** | Define qué espera el negocio mediante criterios de aceptación sobre el agendamiento de citas. |
| **BDD** | Describe el comportamiento esperado del agendamiento en lenguaje comprensible para todos. |
| **TDD** | Implementa la solución de agendamiento mediante pruebas unitarias antes del código. |

```
Negocio define QUÉ (ATDD) → Equipo describe CÓMO se comporta (BDD) → Desarrollo implementa (TDD)
        Criterios de Aceptación   Escenarios Given-When-Then       Ciclo Rojo-Verde-Refactor
```

---

## 1. ATDD — Acceptance Test-Driven Development

Los Criterios de Aceptación se definen **antes** de programar, en conjunto con negocio, desarrollo y QA.

### Criterios y Pruebas de Aceptación (HU-03)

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

---

## 2. BDD — Behavior-Driven Development

El comportamiento se describe en escenarios Given-When-Then, en lenguaje natural comprensible para todo el equipo, no solo para programadores.

### Feature y Escenarios Gherkin (HU-03)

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

### Escenarios BDD por Historia de Usuario (resumen global)

| HU | Escenarios BDD documentados |
|---|---|
| HU-01 | Exitoso · Error – Correo duplicado · Error – Contraseña débil |
| HU-02 | Exitoso · Error – Credenciales incorrectas · Error – Cuenta bloqueada |
| HU-03 | Exitoso · Error – Horario ocupado · Error – Anticipación |
| HU-04 | Exitoso – Cancelación · Exitoso – Reprogramación · Error – Fuera de tiempo |
| HU-05 | Exitoso · Actualización en tiempo real · Cambio de estado |

Cada Historia de Usuario cuenta con **3 escenarios BDD**, ejecutados como parte del pipeline CI (ver reportes en cada archivo de Sprint).

---

## 3. TDD — Test-Driven Development

Ciclo **Rojo → Verde → Refactor**: primero se escribe la prueba automatizada que falla, luego el código mínimo que la hace pasar, y después se mejora el código.

### Casos de Prueba Unitarios — clase `GestorCitas` (HU-03)

| Caso de Prueba | Objetivo | Resultado Esperado | Estado |
|---|---|---|---|
| `deberiaPermitirAgendarCitaConHorarioDisponible` | Validar que se pueda agendar una cita cuando el horario está disponible y cumple la anticipación mínima | `agendarCita()` retorna `true`; `getCantidadCitas()` = 1 | ✅ PASSED |
| `noDeberiaPermitirAgendarEnHorarioOcupado` | Validar que no se pueda agendar dos veces el mismo horario con el mismo médico | `agendarCita()` retorna `false`; `getCantidadCitas()` permanece en 1 | ✅ PASSED |
| `noDeberiaPermitirAnticipacionInsuficiente` | Validar que se rechace un agendamiento con menos de 2 horas de anticipación | `agendarCita()` retorna `false` | ✅ PASSED |

> **¿POR QUÉ?** TDD invierte el orden tradicional: prueba (Red) → código mínimo (Green) → mejora (Refactor).
>
> **¿PARA QUÉ?** Para detectar errores de lógica (como BUG-001) en segundos dentro del entorno de desarrollo.

### Cómo TDD detectó BUG-001

El caso `noDeberiaPermitirAgendarEnHorarioOcupado` es el que, al ejecutarse dentro del pipeline de Integration Tests, expuso el defecto de doble agendamiento (BUG-001) — demostrando el valor de TDD como red de seguridad antes de que el defecto llegara a QA manual. Ver [`bugs/BUG-001.md`](../bugs/BUG-001.md).

---

## Resumen de resultados de pruebas unitarias por Sprint

| Sprint | HU | Unit Tests | Resultado |
|---|---|---|---|
| Sprint 1 | HU-01 | 64/64 PASA | 🟢 |
| Sprint 1 | HU-02 | 58/58 PASA | 🟢 |
| Sprint 2 | HU-03 | 320/320 PASA | 🟢 (tras fix BUG-001) |
| Sprint 3 | HU-04 | 72/72 PASA | 🟢 |
| Sprint 4 | HU-05 | 48/48 PASA | 🟢 |

**Cobertura total estimada del proyecto: 95%** (KPI Git: > 80% objetivo — CUMPLIDO).

---
⬅️ [Sprint 4](../sprints/sprint-4-agenda-medico.md) · ➡️ [Shift Left / Shift Right Testing](shift-left-right-testing.md)

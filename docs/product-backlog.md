# 📋 Product Backlog priorizado y Planificación de Sprints

## Backlog priorizado

| ID | Historia de Usuario | Prioridad | Sprint asignado | Justificación (por qué este sprint) |
|----|----------------------|-----------|------------------|----------------------------------------|
| HU-01 | Como paciente quiero registrarme en el sistema para poder acceder a los servicios de citas médicas | Alta | Sprint 1 | Base de identidad: sin registro no existe usuario que pueda usar el sistema. |
| HU-02 | Como paciente quiero iniciar sesión para acceder a mi cuenta | Alta | Sprint 1 | Complementa HU-01: sin login no se puede acceder a la cuenta creada. |
| HU-03 | Como paciente quiero agendar una cita con un médico disponible para recibir atención médica en el horario que me convenga | Alta | Sprint 2 | Valor central de negocio; requiere que el paciente ya esté autenticado (Sprint 1). |
| HU-04 | Como paciente quiero cancelar o reprogramar una cita agendada para ajustar mi disponibilidad cuando sea necesario | Media | Sprint 3 | Depende de que existan citas creadas en Sprint 2 para poder cancelarlas/reprogramarlas. |
| HU-05 | Como médico quiero ver mi agenda diaria de citas programadas para organizar mi jornada de atención | Baja | Sprint 4 | Depende del ciclo de vida completo de la cita (creación y modificación) ya estable. |

## Planificación de Sprints

| Sprint | Objetivo del Sprint | Historias incluidas |
|--------|----------------------|----------------------|
| Sprint 1 | Construir la base de acceso al sistema: registro e inicio de sesión de pacientes. | HU-01, HU-02 |
| Sprint 2 | Entregar la funcionalidad principal de negocio: agendamiento de citas médicas. | HU-03 |
| Sprint 3 | Dar flexibilidad al paciente para gestionar sus citas ya agendadas. | HU-04 |
| Sprint 4 | Habilitar la vista operativa del médico sobre su agenda diaria. | HU-05 |

> **¿POR QUÉ?** Agrupar HU-01 y HU-02 en el mismo Sprint se justifica porque ambas conforman una única capacidad de negocio indivisible (gestión de identidad).
>
> **¿PARA QUÉ?** Para entregar, al cierre de cada Sprint, un incremento de producto funcional y potencialmente desplegable.

---
⬅️ [Glosario](glosario-principiantes.md) · ➡️ [Tablero Kanban](kanban-board.md)

# Sprint 4 — HU-05
# Escenarios documentados en sprints/sprint-4-agenda-medico.md
Feature: Agenda diaria del médico
  Como médico
  Quiero ver mi agenda diaria de citas programadas
  Para organizar mi jornada de atención

  Scenario: Visualización de la agenda diaria
    Given el médico tiene citas programadas para el día actual
    When accede a su agenda diaria
    Then visualiza todas las citas del día ordenadas por hora

  Scenario: Actualización en tiempo real
    Given un paciente cancela una cita previamente agendada
    When el médico consulta su agenda
    Then la cita cancelada ya no aparece en la lista

  Scenario: Cambio de estado de la cita
    Given el médico finalizó la atención de un paciente
    When marca la cita como "Atendida"
    Then el estado de la cita se actualiza en el sistema

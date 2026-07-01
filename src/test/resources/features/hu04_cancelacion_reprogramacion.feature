# Sprint 3 — HU-04
# Escenarios documentados en sprints/sprint-3-cancelacion-reprogramacion.md
Feature: Cancelación y reprogramación de citas
  Como paciente
  Quiero cancelar o reprogramar una cita agendada
  Para ajustar mi disponibilidad cuando sea necesario

  Scenario: Cancelación exitosa
    Given el paciente tiene una cita agendada con más de 3 horas de anticipación
    When selecciona cancelar la cita
    Then la cita se cancela
    And se notifica al médico

  Scenario: Reprogramación exitosa
    Given el paciente tiene una cita agendada y existe un nuevo horario disponible
    When selecciona reprogramar y elige el nuevo horario
    Then la cita se actualiza al nuevo horario
    And se notifica al médico

  Scenario: Modificación fuera de tiempo
    Given la cita está a menos de 3 horas de su hora programada
    When el paciente intenta cancelar o reprogramar la cita
    Then se indica la restricción "No es posible modificar la cita con menos de 3 horas de anticipación"

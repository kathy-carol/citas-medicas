# Sprint 2 — HU-03
# Idéntico al Feature documentado en testing/atdd-bdd-tdd.md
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

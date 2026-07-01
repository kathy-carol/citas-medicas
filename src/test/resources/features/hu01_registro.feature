# Sprint 1 — HU-01
# Escenarios documentados en sprints/sprint-1-acceso-sistema.md
Feature: Registro de paciente
  Como paciente
  Quiero registrarme en el sistema
  Para poder acceder a los servicios de citas médicas

  Scenario: Registro exitoso
    Given un formulario de registro con datos válidos y un correo no registrado
    When el paciente envía el formulario de registro
    Then el sistema crea la cuenta en estado inactivo
    And el sistema envía un correo de verificación

  Scenario: Registro con correo duplicado
    Given ya existe una cuenta registrada con el correo "duplicado.bdd@example.com"
    When el paciente intenta registrarse usando ese mismo correo
    Then se muestra el error de registro "Este correo ya está registrado"

  Scenario: Registro con contraseña débil
    Given un formulario de registro con una contraseña que no cumple la política de seguridad
    When el paciente envía el formulario de registro
    Then se muestra el error de registro "La contraseña debe tener al menos 8 caracteres, incluyendo letras y números"

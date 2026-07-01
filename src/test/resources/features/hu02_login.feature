# Sprint 1 — HU-02
# Escenarios documentados en sprints/sprint-1-acceso-sistema.md
Feature: Inicio de sesión de paciente
  Como paciente
  Quiero iniciar sesión
  Para acceder a mi cuenta

  Scenario: Inicio de sesión exitoso
    Given el paciente está registrado y con correo confirmado
    When ingresa el correo y la contraseña correctos
    Then el sistema lo autentica y le entrega un token de sesión

  Scenario: Credenciales incorrectas
    Given el paciente está registrado y con correo confirmado
    When ingresa una contraseña incorrecta
    Then se muestra el error de autenticación "Correo o contraseña incorrectos"

  Scenario: Cuenta bloqueada tras intentos fallidos
    Given el paciente ha fallado 3 intentos de inicio de sesión consecutivos
    When intenta iniciar sesión nuevamente
    Then se muestra el error de autenticación "Cuenta bloqueada temporalmente. Intente nuevamente en 15 minutos"

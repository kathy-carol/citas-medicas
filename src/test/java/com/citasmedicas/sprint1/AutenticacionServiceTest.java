package com.citasmedicas.sprint1;

import com.citasmedicas.dominio.Paciente;
import com.citasmedicas.excepciones.CorreoNoConfirmadoException;
import com.citasmedicas.excepciones.CredencialesInvalidasException;
import com.citasmedicas.excepciones.CuentaBloqueadaException;
import com.citasmedicas.notificaciones.ConsolaNotificacionService;
import com.citasmedicas.repositorio.PacienteRepository;
import com.citasmedicas.seguridad.RelojSistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sprint 1 — HU-02: Inicio de sesión.
 * Casos de prueba TC-1, TC-2, TC-3 documentados en sprints/sprint-1-acceso-sistema.md.
 * Incluye la regresión de BUG-002 y BUG-003.
 */
class AutenticacionServiceTest {

    private PacienteRepository pacienteRepository;
    private ConsolaNotificacionService notificacionService;
    private RelojSistema reloj;
    private RegistroService registroService;
    private AutenticacionService autenticacionService;

    @BeforeEach
    void setUp() {
        pacienteRepository = new PacienteRepository();
        notificacionService = new ConsolaNotificacionService();
        reloj = new RelojSistema();
        reloj.fijarEn(LocalDateTime.of(2026, 7, 6, 8, 0));
        registroService = new RegistroService(pacienteRepository, notificacionService);
        autenticacionService = new AutenticacionService(pacienteRepository, notificacionService, reloj);
    }

    private Paciente registrarYConfirmar(String correo, String password) {
        Paciente p = registroService.registrar("Paciente Prueba", correo, password, "1", "CI-9999");
        registroService.confirmarCorreo(p.getId(), p.getTokenVerificacion());
        return p;
    }

    @Test
    @DisplayName("TC-1: inicio de sesión exitoso devuelve token de sesión (CA-1, CA-5)")
    void tc1_loginExitoso() {
        registrarYConfirmar("login.ok@example.com", "Password1");

        String token = autenticacionService.iniciarSesion("login.ok@example.com", "Password1");

        assertNotNull(token);
        assertFalse(token.isBlank());
    }

    @Test
    @DisplayName("TC-2: bloqueo tras 3 intentos fallidos consecutivos (CA-2)")
    void tc2_bloqueoPorIntentosFallidos() {
        registrarYConfirmar("bloqueo@example.com", "Password1");

        for (int i = 0; i < 3; i++) {
            assertThrows(CredencialesInvalidasException.class, () ->
                    autenticacionService.iniciarSesion("bloqueo@example.com", "incorrecta"));
        }

        assertThrows(CuentaBloqueadaException.class, () ->
                autenticacionService.iniciarSesion("bloqueo@example.com", "Password1"));
    }

    @Test
    @DisplayName("TC-3: recuperación de contraseña envía un token al correo (CA-3)")
    void tc3_recuperacionPassword() {
        registrarYConfirmar("recuperar@example.com", "Password1");

        String token = autenticacionService.solicitarRecuperacionPassword("recuperar@example.com");

        assertNotNull(token);
        assertTrue(notificacionService.getBitacora().stream()
                .anyMatch(msg -> msg.contains("Recuperación de contraseña")));
    }

    @Test
    @DisplayName("BUG-002 (regresión): login rechazado si el correo no ha sido confirmado")
    void bug002_loginSinConfirmarCorreo() {
        registroService.registrar("Sin Confirmar", "sin.confirmar@example.com", "Password1", "2", "CI-8888");

        assertThrows(CorreoNoConfirmadoException.class, () ->
                autenticacionService.iniciarSesion("sin.confirmar@example.com", "Password1"));
    }

    @Test
    @DisplayName("BUG-003 (regresión): el contador de intentos fallidos se reinicia tras login exitoso")
    void bug003_contadorSeReinicia() {
        Paciente p = registrarYConfirmar("reinicio@example.com", "Password1");

        // Dos intentos fallidos (no llega al límite de 3)
        assertThrows(CredencialesInvalidasException.class, () ->
                autenticacionService.iniciarSesion("reinicio@example.com", "mala1"));
        assertThrows(CredencialesInvalidasException.class, () ->
                autenticacionService.iniciarSesion("reinicio@example.com", "mala2"));

        // Login exitoso: debe reiniciar el contador
        autenticacionService.iniciarSesion("reinicio@example.com", "Password1");
        assertEquals(0, p.getIntentosFallidos());

        // Un nuevo intento fallido no debe bloquear la cuenta inmediatamente
        assertThrows(CredencialesInvalidasException.class, () ->
                autenticacionService.iniciarSesion("reinicio@example.com", "mala3"));
        assertDoesNotThrow(() -> autenticacionService.iniciarSesion("reinicio@example.com", "Password1"));
    }
}

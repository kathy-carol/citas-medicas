package com.citasmedicas.sprint1;

import com.citasmedicas.dominio.Paciente;
import com.citasmedicas.excepciones.CampoObligatorioException;
import com.citasmedicas.excepciones.CorreoYaRegistradoException;
import com.citasmedicas.excepciones.PasswordDebilException;
import com.citasmedicas.notificaciones.ConsolaNotificacionService;
import com.citasmedicas.repositorio.PacienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sprint 1 — HU-01: Registro de paciente.
 * Casos de prueba TC-1, TC-2, TC-3 documentados en sprints/sprint-1-acceso-sistema.md.
 */
class RegistroServiceTest {

    private PacienteRepository pacienteRepository;
    private ConsolaNotificacionService notificacionService;
    private RegistroService registroService;

    @BeforeEach
    void setUp() {
        pacienteRepository = new PacienteRepository();
        notificacionService = new ConsolaNotificacionService();
        registroService = new RegistroService(pacienteRepository, notificacionService);
    }

    @Test
    @DisplayName("TC-1: registro exitoso crea cuenta inactiva y envía correo de verificación (CA-1, CA-4, CA-5)")
    void tc1_registroExitoso() {
        Paciente paciente = registroService.registrar(
                "Ana Torres", "ana.torres@example.com", "Password1",
                "70012345", "CI-0001");

        assertNotNull(paciente.getId());
        assertFalse(paciente.isCorreoVerificado(), "CA-5: la cuenta no debe activarse antes de confirmar el correo");
        assertTrue(pacienteRepository.existeCorreo("ana.torres@example.com"));
        assertEquals(1, notificacionService.getBitacora().size(), "CA-4: debe enviarse un correo de verificación");
    }

    @Test
    @DisplayName("TC-2: correo duplicado lanza CorreoYaRegistradoException (CA-2)")
    void tc2_correoDuplicado() {
        registroService.registrar("Ana Torres", "duplicado@example.com", "Password1", "1", "CI-0002");

        assertThrows(CorreoYaRegistradoException.class, () ->
                registroService.registrar("Otro Nombre", "duplicado@example.com", "Password2", "2", "CI-0003"));
    }

    @Test
    @DisplayName("TC-3: contraseña débil lanza PasswordDebilException (CA-3)")
    void tc3_passwordDebil() {
        assertThrows(PasswordDebilException.class, () ->
                registroService.registrar("Luis Gómez", "luis@example.com", "1234", "3", "CI-0004"));
    }

    @Test
    @DisplayName("CA-1: campos obligatorios vacíos son rechazados")
    void ca1_camposObligatorios() {
        assertThrows(CampoObligatorioException.class, () ->
                registroService.registrar("", "sin.nombre@example.com", "Password1", "4", "CI-0005"));
    }

    @Test
    @DisplayName("CA-5: confirmar correo activa la cuenta correctamente")
    void ca5_confirmarCorreoActivaCuenta() {
        Paciente paciente = registroService.registrar(
                "Sofía Ruiz", "sofia@example.com", "Password1", "5", "CI-0006");

        registroService.confirmarCorreo(paciente.getId(), paciente.getTokenVerificacion());

        assertTrue(paciente.isCorreoVerificado());
    }
}

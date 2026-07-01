package com.citasmedicas.bugs;

import com.citasmedicas.dominio.Cita;
import com.citasmedicas.dominio.EstadoCita;
import com.citasmedicas.dominio.Medico;
import com.citasmedicas.eventos.CitaEventPublisher;
import com.citasmedicas.excepciones.*;
import com.citasmedicas.notificaciones.ConsolaNotificacionService;
import com.citasmedicas.repositorio.CitaRepository;
import com.citasmedicas.repositorio.PacienteRepository;
import com.citasmedicas.seguridad.RelojSistema;
import com.citasmedicas.sprint1.AutenticacionService;
import com.citasmedicas.sprint1.RegistroService;
import com.citasmedicas.sprint2.GestorCitas;
import com.citasmedicas.sprint3.GestionCitasPacienteService;
import com.citasmedicas.sprint4.AgendaMedicaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Suite de regresión consolidada: un test por cada defecto cerrado documentado en
 * bugs/bugs-consolidados.md (BUG-001 a BUG-005, todos de origen Shift Left).
 *
 * Ejecutar esta clase completa es la forma más rápida de confirmar que ninguna
 * corrección histórica se ha "reabierto" accidentalmente durante el desarrollo.
 */
class RegresionBugsTest {

    private PacienteRepository pacienteRepository;
    private CitaRepository citaRepository;
    private ConsolaNotificacionService notificacionService;
    private CitaEventPublisher eventPublisher;
    private RelojSistema reloj;
    private LocalDateTime ahora;

    private RegistroService registroService;
    private AutenticacionService autenticacionService;
    private GestorCitas gestorCitas;
    private GestionCitasPacienteService gestionCitasPacienteService;
    private AgendaMedicaService agendaMedicaService;
    private Medico drRamirez;

    @BeforeEach
    void setUp() {
        pacienteRepository = new PacienteRepository();
        citaRepository = new CitaRepository();
        notificacionService = new ConsolaNotificacionService();
        eventPublisher = new CitaEventPublisher();

        reloj = new RelojSistema();
        ahora = LocalDateTime.of(2026, 7, 6, 8, 0);
        reloj.fijarEn(ahora);

        registroService = new RegistroService(pacienteRepository, notificacionService);
        autenticacionService = new AutenticacionService(pacienteRepository, notificacionService, reloj);
        gestorCitas = new GestorCitas(citaRepository, notificacionService, eventPublisher, reloj);
        gestionCitasPacienteService =
                new GestionCitasPacienteService(citaRepository, notificacionService, eventPublisher, reloj);
        agendaMedicaService = new AgendaMedicaService(citaRepository);
        eventPublisher.suscribir(agendaMedicaService);

        drRamirez = new Medico("Ramírez", "Cardiología");
    }

    @Test
    @DisplayName("BUG-001: el sistema ya no permite doble agendamiento en el mismo horario")
    void bug001_dobleAgendamiento() {
        LocalDateTime horario = ahora.plusHours(3);
        gestorCitas.agendarCita("paciente-1", "p1@example.com", drRamirez.getId(), "Cardiología", horario);

        assertThrows(HorarioNoDisponibleException.class, () ->
                gestorCitas.agendarCita("paciente-2", "p2@example.com", drRamirez.getId(), "Cardiología", horario));
    }

    @Test
    @DisplayName("BUG-002: el sistema ya no permite iniciar sesión sin confirmar el correo")
    void bug002_loginSinConfirmar() {
        registroService.registrar("Paciente X", "sin.confirmar@example.com", "Password1", "1", "CI-1");

        assertThrows(CorreoNoConfirmadoException.class, () ->
                autenticacionService.iniciarSesion("sin.confirmar@example.com", "Password1"));
    }

    @Test
    @DisplayName("BUG-003: el contador de intentos fallidos se reinicia tras un login exitoso")
    void bug003_contadorNoSeReinicia() {
        var paciente = registroService.registrar("Paciente Y", "reinicio2@example.com", "Password1", "2", "CI-2");
        registroService.confirmarCorreo(paciente.getId(), paciente.getTokenVerificacion());

        assertThrows(CredencialesInvalidasException.class, () ->
                autenticacionService.iniciarSesion("reinicio2@example.com", "mala"));
        autenticacionService.iniciarSesion("reinicio2@example.com", "Password1");

        assertEquals(0, paciente.getIntentosFallidos());
    }

    @Test
    @DisplayName("BUG-004: al reprogramar, el horario original queda liberado")
    void bug004_horarioNoLiberado() {
        LocalDateTime horarioOriginal = ahora.plusHours(5);
        Cita cita = gestorCitas.agendarCita("paciente-1", "p1@example.com",
                drRamirez.getId(), "Cardiología", horarioOriginal);

        gestionCitasPacienteService.reprogramarCita(cita.getId(), ahora.plusHours(10));

        assertFalse(citaRepository.existeCitaActivaParaMedico(drRamirez.getId(), horarioOriginal));
    }

    @Test
    @DisplayName("BUG-005: la agenda del médico se actualiza automáticamente sin refrescar manualmente")
    void bug005_agendaSinActualizar() {
        Cita cita = gestorCitas.agendarCita("paciente-1", "p1@example.com",
                drRamirez.getId(), "Cardiología", ahora.plusHours(5));

        gestionCitasPacienteService.cancelarCita(cita.getId());

        assertTrue(agendaMedicaService.obtenerAgendaDiaria(drRamirez.getId(), ahora.toLocalDate()).isEmpty());
        assertTrue(agendaMedicaService.getActualizacionesTiempoReal().stream()
                .anyMatch(e -> e.startsWith("CANCELADA:" + cita.getId())));
    }
}

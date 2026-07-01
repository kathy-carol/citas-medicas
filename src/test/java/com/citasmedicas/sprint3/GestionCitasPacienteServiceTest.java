package com.citasmedicas.sprint3;

import com.citasmedicas.dominio.Cita;
import com.citasmedicas.dominio.EstadoCita;
import com.citasmedicas.dominio.Medico;
import com.citasmedicas.eventos.CitaEventPublisher;
import com.citasmedicas.excepciones.AnticipacionInsuficienteException;
import com.citasmedicas.excepciones.LimiteReprogramacionesException;
import com.citasmedicas.notificaciones.ConsolaNotificacionService;
import com.citasmedicas.repositorio.CitaRepository;
import com.citasmedicas.seguridad.RelojSistema;
import com.citasmedicas.sprint2.GestorCitas;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sprint 3 — HU-04: Cancelación y reprogramación de citas.
 * Casos de prueba TC-1, TC-2, TC-3 documentados en sprints/sprint-3-cancelacion-reprogramacion.md.
 * Incluye la regresión de BUG-004.
 */
class GestionCitasPacienteServiceTest {

    private CitaRepository citaRepository;
    private GestorCitas gestorCitas;
    private GestionCitasPacienteService gestionCitasPacienteService;
    private RelojSistema reloj;
    private LocalDateTime ahora;
    private Medico drRamirez;

    @BeforeEach
    void setUp() {
        citaRepository = new CitaRepository();
        ConsolaNotificacionService notificacionService = new ConsolaNotificacionService();
        CitaEventPublisher eventPublisher = new CitaEventPublisher();

        reloj = new RelojSistema();
        ahora = LocalDateTime.of(2026, 7, 6, 8, 0);
        reloj.fijarEn(ahora);

        drRamirez = new Medico("Ramírez", "Cardiología");
        gestorCitas = new GestorCitas(citaRepository, notificacionService, eventPublisher, reloj);
        gestionCitasPacienteService =
                new GestionCitasPacienteService(citaRepository, notificacionService, eventPublisher, reloj);
    }

    private Cita agendarCitaDePrueba(LocalDateTime horario) {
        return gestorCitas.agendarCita("paciente-1", "paciente1@example.com",
                drRamirez.getId(), "Cardiología", horario);
    }

    @Test
    @DisplayName("TC-1: cancelación exitosa con más de 3 horas de anticipación (CA-2)")
    void tc1_cancelacionExitosa() {
        Cita cita = agendarCitaDePrueba(ahora.plusHours(5));

        gestionCitasPacienteService.cancelarCita(cita.getId());

        assertEquals(EstadoCita.CANCELADA, cita.getEstado());
    }

    @Test
    @DisplayName("TC-2: reprogramación exitosa a un nuevo horario disponible (CA-3)")
    void tc2_reprogramacionExitosa() {
        Cita cita = agendarCitaDePrueba(ahora.plusHours(5));
        LocalDateTime nuevoHorario = ahora.plusHours(10);

        gestionCitasPacienteService.reprogramarCita(cita.getId(), nuevoHorario);

        assertEquals(EstadoCita.REPROGRAMADA, cita.getEstado());
        assertEquals(nuevoHorario, cita.getHorario());
    }

    @Test
    @DisplayName("TC-3: no se puede modificar una cita con menos de 3 horas de anticipación")
    void tc3_restriccionTiempoMinimo() {
        Cita cita = agendarCitaDePrueba(ahora.plusHours(2).plusMinutes(30));

        assertThrows(AnticipacionInsuficienteException.class, () ->
                gestionCitasPacienteService.cancelarCita(cita.getId()));
    }

    @Test
    @DisplayName("CA-1: lista únicamente las citas activas del paciente")
    void ca1_listarCitasActivas() {
        agendarCitaDePrueba(ahora.plusHours(5));
        Cita segunda = agendarCitaDePrueba(ahora.plusHours(9));
        gestionCitasPacienteService.cancelarCita(segunda.getId());

        List<Cita> activas = gestionCitasPacienteService.listarCitasActivas("paciente-1");

        assertEquals(1, activas.size());
    }

    @Test
    @DisplayName("CA-5: no se permiten más de 2 reprogramaciones para la misma cita")
    void ca5_limiteReprogramaciones() {
        Cita cita = agendarCitaDePrueba(ahora.plusHours(5));

        gestionCitasPacienteService.reprogramarCita(cita.getId(), ahora.plusHours(10));
        gestionCitasPacienteService.reprogramarCita(cita.getId(), ahora.plusHours(20));

        assertThrows(LimiteReprogramacionesException.class, () ->
                gestionCitasPacienteService.reprogramarCita(cita.getId(), ahora.plusHours(30)));
    }

    @Test
    @DisplayName("BUG-004 (regresión): el horario original queda liberado tras reprogramar")
    void bug004_horarioOriginalLiberado() {
        LocalDateTime horarioOriginal = ahora.plusHours(5);
        Cita cita = agendarCitaDePrueba(horarioOriginal);

        gestionCitasPacienteService.reprogramarCita(cita.getId(), ahora.plusHours(10));

        assertFalse(citaRepository.existeCitaActivaParaMedico(drRamirez.getId(), horarioOriginal),
                "El horario original ya no debe estar ocupado tras la reprogramación");

        // Ese horario ahora debe poder ser usado por otro paciente sin conflicto
        assertDoesNotThrow(() -> gestorCitas.agendarCita("paciente-2", "paciente2@example.com",
                drRamirez.getId(), "Cardiología", horarioOriginal));
    }
}

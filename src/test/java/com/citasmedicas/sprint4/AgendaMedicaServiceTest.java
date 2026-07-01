package com.citasmedicas.sprint4;

import com.citasmedicas.dominio.Cita;
import com.citasmedicas.dominio.EstadoCita;
import com.citasmedicas.dominio.Medico;
import com.citasmedicas.eventos.CitaEventPublisher;
import com.citasmedicas.excepciones.OperacionNoAutorizadaException;
import com.citasmedicas.notificaciones.ConsolaNotificacionService;
import com.citasmedicas.repositorio.CitaRepository;
import com.citasmedicas.seguridad.RelojSistema;
import com.citasmedicas.sprint2.GestorCitas;
import com.citasmedicas.sprint3.GestionCitasPacienteService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sprint 4 — HU-05: Agenda diaria del médico.
 * Casos de prueba TC-1, TC-2, TC-3 documentados en sprints/sprint-4-agenda-medico.md.
 * Incluye la regresión de BUG-005 (actualización en tiempo real).
 */
class AgendaMedicaServiceTest {

    private CitaRepository citaRepository;
    private CitaEventPublisher eventPublisher;
    private GestorCitas gestorCitas;
    private GestionCitasPacienteService gestionCitasPacienteService;
    private AgendaMedicaService agendaMedicaService;
    private RelojSistema reloj;
    private LocalDateTime ahora;
    private Medico drRamirez;

    @BeforeEach
    void setUp() {
        citaRepository = new CitaRepository();
        ConsolaNotificacionService notificacionService = new ConsolaNotificacionService();
        eventPublisher = new CitaEventPublisher();

        reloj = new RelojSistema();
        ahora = LocalDateTime.of(2026, 7, 6, 8, 0);
        reloj.fijarEn(ahora);

        drRamirez = new Medico("Ramírez", "Cardiología");
        gestorCitas = new GestorCitas(citaRepository, notificacionService, eventPublisher, reloj);
        gestionCitasPacienteService =
                new GestionCitasPacienteService(citaRepository, notificacionService, eventPublisher, reloj);

        agendaMedicaService = new AgendaMedicaService(citaRepository);
        eventPublisher.suscribir(agendaMedicaService);
    }

    @Test
    @DisplayName("TC-1: visualización de la agenda ordenada cronológicamente (CA-1, CA-2)")
    void tc1_visualizacionAgenda() {
        Cita temprana = gestorCitas.agendarCita("paciente-1", "p1@example.com",
                drRamirez.getId(), "Cardiología", ahora.plusHours(3));
        Cita tardia = gestorCitas.agendarCita("paciente-2", "p2@example.com",
                drRamirez.getId(), "Cardiología", ahora.plusHours(6));

        List<Cita> agenda = agendaMedicaService.obtenerAgendaDiaria(drRamirez.getId(), ahora.toLocalDate());

        assertEquals(2, agenda.size());
        assertEquals(temprana.getId(), agenda.get(0).getId());
        assertEquals(tardia.getId(), agenda.get(1).getId());
    }

    @Test
    @DisplayName("TC-2 / BUG-005 (regresión): la agenda refleja automáticamente una cancelación")
    void tc2_actualizacionTrasCancelacion() {
        Cita cita = gestorCitas.agendarCita("paciente-1", "p1@example.com",
                drRamirez.getId(), "Cardiología", ahora.plusHours(5));

        gestionCitasPacienteService.cancelarCita(cita.getId());

        List<Cita> agenda = agendaMedicaService.obtenerAgendaDiaria(drRamirez.getId(), ahora.toLocalDate());
        assertTrue(agenda.isEmpty(), "La cita cancelada no debe aparecer en la agenda");

        boolean eventoRecibido = agendaMedicaService.getActualizacionesTiempoReal().stream()
                .anyMatch(e -> e.startsWith("CANCELADA:" + cita.getId()));
        assertTrue(eventoRecibido, "BUG-005: la agenda debe recibir la actualización en tiempo real sin refrescar");
    }

    @Test
    @DisplayName("TC-3: el médico puede marcar una cita como Atendida (CA-3)")
    void tc3_cambioDeEstado() {
        Cita cita = gestorCitas.agendarCita("paciente-1", "p1@example.com",
                drRamirez.getId(), "Cardiología", ahora.plusHours(3));

        agendaMedicaService.marcarAtendida(drRamirez.getId(), cita.getId());

        assertEquals(EstadoCita.ATENDIDA, cita.getEstado());
    }

    @Test
    @DisplayName("CA-1: un médico no puede operar sobre la agenda de otro médico")
    void ca1_seguridadAgendaAjena() {
        Cita cita = gestorCitas.agendarCita("paciente-1", "p1@example.com",
                drRamirez.getId(), "Cardiología", ahora.plusHours(3));
        Medico otroMedico = new Medico("Gómez", "Dermatología");

        assertThrows(OperacionNoAutorizadaException.class, () ->
                agendaMedicaService.marcarAtendida(otroMedico.getId(), cita.getId()));
    }

    @Test
    @DisplayName("BUG-005 (regresión): la agenda también se actualiza en tiempo real ante una reprogramación")
    void bug005_actualizacionTrasReprogramacion() {
        Cita cita = gestorCitas.agendarCita("paciente-1", "p1@example.com",
                drRamirez.getId(), "Cardiología", ahora.plusHours(5));

        LocalDateTime nuevoHorario = ahora.plusHours(9);
        gestionCitasPacienteService.reprogramarCita(cita.getId(), nuevoHorario);

        boolean eventoRecibido = agendaMedicaService.getActualizacionesTiempoReal().stream()
                .anyMatch(e -> e.startsWith("REPROGRAMADA:" + cita.getId()));
        assertTrue(eventoRecibido);

        List<Cita> agenda = agendaMedicaService.obtenerAgendaDiaria(drRamirez.getId(), nuevoHorario.toLocalDate());
        assertEquals(1, agenda.size());
        assertEquals(nuevoHorario, agenda.get(0).getHorario());
    }
}

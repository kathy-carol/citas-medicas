package com.citasmedicas.bdd.steps;

import com.citasmedicas.dominio.Cita;
import com.citasmedicas.dominio.EstadoCita;
import com.citasmedicas.dominio.Medico;
import com.citasmedicas.eventos.CitaEventPublisher;
import com.citasmedicas.notificaciones.ConsolaNotificacionService;
import com.citasmedicas.repositorio.CitaRepository;
import com.citasmedicas.seguridad.RelojSistema;
import com.citasmedicas.sprint2.GestorCitas;
import com.citasmedicas.sprint3.GestionCitasPacienteService;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/** Step definitions para el Feature "Cancelación y reprogramación de citas" (HU-04, Sprint 3). */
public class Hu04CancelacionReprogramacionSteps {

    private CitaRepository citaRepository;
    private ConsolaNotificacionService notificacionService;
    private RelojSistema reloj;
    private GestorCitas gestorCitas;
    private GestionCitasPacienteService gestionCitasPacienteService;
    private Medico drRamirez;
    private LocalDateTime ahora;

    private Cita citaBajoPrueba;
    private LocalDateTime nuevoHorario;
    private RuntimeException errorCapturado;

    @Before
    public void setUp() {
        citaRepository = new CitaRepository();
        notificacionService = new ConsolaNotificacionService();
        CitaEventPublisher eventPublisher = new CitaEventPublisher();

        reloj = new RelojSistema();
        ahora = LocalDateTime.of(2026, 7, 6, 8, 0);
        reloj.fijarEn(ahora);

        drRamirez = new Medico("Ramírez", "Cardiología");
        gestorCitas = new GestorCitas(citaRepository, notificacionService, eventPublisher, reloj);
        gestionCitasPacienteService =
                new GestionCitasPacienteService(citaRepository, notificacionService, eventPublisher, reloj);
    }

    @Dado("el paciente tiene una cita agendada con más de 3 horas de anticipación")
    public void elPacienteTieneUnaCitaAgendadaConMasDe3HorasDeAnticipacion() {
        citaBajoPrueba = gestorCitas.agendarCita("paciente-bdd", "paciente.bdd@example.com",
                drRamirez.getId(), "Cardiología", ahora.plusHours(5));
    }

    @Dado("el paciente tiene una cita agendada y existe un nuevo horario disponible")
    public void elPacienteTieneUnaCitaAgendadaYExisteUnNuevoHorarioDisponible() {
        citaBajoPrueba = gestorCitas.agendarCita("paciente-bdd", "paciente.bdd@example.com",
                drRamirez.getId(), "Cardiología", ahora.plusHours(5));
        nuevoHorario = ahora.plusHours(10);
    }

    @Dado("la cita está a menos de 3 horas de su hora programada")
    public void laCitaEstaAMenosDe3HorasDeSuHoraProgramada() {
        citaBajoPrueba = gestorCitas.agendarCita("paciente-bdd", "paciente.bdd@example.com",
                drRamirez.getId(), "Cardiología", ahora.plusHours(2).plusMinutes(30));
    }

    @Cuando("selecciona cancelar la cita")
    public void seleccionaCancelarLaCita() {
        gestionCitasPacienteService.cancelarCita(citaBajoPrueba.getId());
    }

    @Cuando("selecciona reprogramar y elige el nuevo horario")
    public void seleccionaReprogramarYEligeElNuevoHorario() {
        gestionCitasPacienteService.reprogramarCita(citaBajoPrueba.getId(), nuevoHorario);
    }

    @Cuando("el paciente intenta cancelar o reprogramar la cita")
    public void elPacienteIntentaCancelarOReprogramarLaCita() {
        try {
            gestionCitasPacienteService.cancelarCita(citaBajoPrueba.getId());
        } catch (RuntimeException e) {
            errorCapturado = e;
        }
    }

    @Entonces("la cita se cancela")
    public void laCitaSeCancela() {
        assertEquals(EstadoCita.CANCELADA, citaBajoPrueba.getEstado());
    }

    @Y("se notifica al médico")
    public void seNotificaAlMedico() {
        assertTrue(notificacionService.getBitacora().stream()
                .anyMatch(m -> m.contains("NOTIFICACION MEDICO")));
    }

    @Entonces("la cita se actualiza al nuevo horario")
    public void laCitaSeActualizaAlNuevoHorario() {
        assertEquals(nuevoHorario, citaBajoPrueba.getHorario());
        assertEquals(EstadoCita.REPROGRAMADA, citaBajoPrueba.getEstado());
    }

    @Entonces("se indica la restricción {string}")
    public void seIndicaLaRestriccion(String mensajeEsperado) {
        assertNotNull(errorCapturado);
        assertEquals(mensajeEsperado, errorCapturado.getMessage());
    }
}

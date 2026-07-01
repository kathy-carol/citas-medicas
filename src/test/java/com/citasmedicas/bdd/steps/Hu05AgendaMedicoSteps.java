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
import com.citasmedicas.sprint4.AgendaMedicaService;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** Step definitions para el Feature "Agenda diaria del médico" (HU-05, Sprint 4). */
public class Hu05AgendaMedicoSteps {

    private CitaRepository citaRepository;
    private GestorCitas gestorCitas;
    private GestionCitasPacienteService gestionCitasPacienteService;
    private AgendaMedicaService agendaMedicaService;
    private RelojSistema reloj;
    private Medico drRamirez;
    private LocalDateTime ahora;

    private Cita citaBajoPrueba;
    private List<Cita> agendaObtenida;

    @Before
    public void setUp() {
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

        agendaMedicaService = new AgendaMedicaService(citaRepository);
        eventPublisher.suscribir(agendaMedicaService);
    }

    @Dado("el médico tiene citas programadas para el día actual")
    public void elMedicoTieneCitasProgramadasParaElDiaActual() {
        gestorCitas.agendarCita("paciente-1", "p1@example.com", drRamirez.getId(), "Cardiología", ahora.plusHours(3));
        gestorCitas.agendarCita("paciente-2", "p2@example.com", drRamirez.getId(), "Cardiología", ahora.plusHours(6));
    }

    @Dado("un paciente cancela una cita previamente agendada")
    public void unPacienteCancelaUnaCitaPreviamenteAgendada() {
        citaBajoPrueba = gestorCitas.agendarCita("paciente-1", "p1@example.com",
                drRamirez.getId(), "Cardiología", ahora.plusHours(5));
        gestionCitasPacienteService.cancelarCita(citaBajoPrueba.getId());
    }

    @Dado("el médico finalizó la atención de un paciente")
    public void elMedicoFinalizoLaAtencionDeUnPaciente() {
        citaBajoPrueba = gestorCitas.agendarCita("paciente-1", "p1@example.com",
                drRamirez.getId(), "Cardiología", ahora.plusHours(3));
    }

    @Cuando("accede a su agenda diaria")
    public void accedeASuAgendaDiaria() {
        agendaObtenida = agendaMedicaService.obtenerAgendaDiaria(drRamirez.getId(), ahora.toLocalDate());
    }

    @Cuando("el médico consulta su agenda")
    public void elMedicoConsultaSuAgenda() {
        agendaObtenida = agendaMedicaService.obtenerAgendaDiaria(drRamirez.getId(), ahora.toLocalDate());
    }

    @Cuando("marca la cita como {string}")
    public void marcaLaCitaComo(String estado) {
        if ("Atendida".equalsIgnoreCase(estado)) {
            agendaMedicaService.marcarAtendida(drRamirez.getId(), citaBajoPrueba.getId());
        } else {
            agendaMedicaService.marcarNoAsistio(drRamirez.getId(), citaBajoPrueba.getId());
        }
    }

    @Entonces("visualiza todas las citas del día ordenadas por hora")
    public void visualizaTodasLasCitasDelDiaOrdenadasPorHora() {
        assertEquals(2, agendaObtenida.size());
        assertTrue(agendaObtenida.get(0).getHorario().isBefore(agendaObtenida.get(1).getHorario()));
    }

    @Entonces("la cita cancelada ya no aparece en la lista")
    public void laCitaCanceladaYaNoApareceEnLaLista() {
        assertTrue(agendaObtenida.stream().noneMatch(c -> c.getId().equals(citaBajoPrueba.getId())));
    }

    @Entonces("el estado de la cita se actualiza en el sistema")
    public void elEstadoDeLaCitaSeActualizaEnElSistema() {
        assertEquals(EstadoCita.ATENDIDA, citaBajoPrueba.getEstado());
    }
}

package com.citasmedicas.bdd.steps;

import com.citasmedicas.dominio.Cita;
import com.citasmedicas.dominio.Medico;
import com.citasmedicas.eventos.CitaEventPublisher;
import com.citasmedicas.notificaciones.ConsolaNotificacionService;
import com.citasmedicas.repositorio.CitaRepository;
import com.citasmedicas.repositorio.MedicoRepository;
import com.citasmedicas.seguridad.RelojSistema;
import com.citasmedicas.sprint2.GestorCitas;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/** Step definitions para el Feature "Agendamiento de citas médicas" (HU-03, Sprint 2). */
public class Hu03AgendamientoSteps {

    private CitaRepository citaRepository;
    private ConsolaNotificacionService notificacionService;
    private RelojSistema reloj;
    private GestorCitas gestorCitas;
    private Medico drRamirez;
    private LocalDateTime ahora;
    private LocalDateTime horarioSeleccionado;

    private Cita citaResultante;
    private RuntimeException errorCapturado;

    @Before
    public void setUp() {
        citaRepository = new CitaRepository();
        MedicoRepository medicoRepository = new MedicoRepository();
        notificacionService = new ConsolaNotificacionService();
        CitaEventPublisher eventPublisher = new CitaEventPublisher();

        reloj = new RelojSistema();
        ahora = LocalDateTime.of(2026, 7, 6, 8, 0);
        reloj.fijarEn(ahora);

        drRamirez = medicoRepository.guardar(new Medico("Ramírez", "Cardiología"));
        gestorCitas = new GestorCitas(citaRepository, notificacionService, eventPublisher, reloj);
        horarioSeleccionado = ahora.plusHours(3);
    }

    @Dado("el paciente ha iniciado sesión y existe un horario disponible")
    public void elPacienteHaIniciadoSesionYExisteUnHorarioDisponible() {
        // horario ya disponible por defecto (nadie lo ha reservado en setUp)
    }

    @Dado("el horario seleccionado ya está reservado por otro paciente")
    public void elHorarioSeleccionadoYaEstaReservadoPorOtroPaciente() {
        gestorCitas.agendarCita("paciente-original", "original@example.com",
                drRamirez.getId(), "Cardiología", horarioSeleccionado);
    }

    @Dado("el horario seleccionado está dentro de las próximas 2 horas")
    public void elHorarioSeleccionadoEstaDentroDeLasProximas2Horas() {
        horarioSeleccionado = ahora.plusHours(1);
    }

    @Cuando("el paciente selecciona especialidad, médico y horario")
    public void elPacienteSeleccionaEspecialidadMedicoYHorario() {
        try {
            citaResultante = gestorCitas.agendarCita("paciente-bdd", "paciente.bdd@example.com",
                    drRamirez.getId(), "Cardiología", horarioSeleccionado);
        } catch (RuntimeException e) {
            errorCapturado = e;
        }
    }

    @Cuando("el paciente intenta agendar la cita en ese horario")
    public void elPacienteIntentaAgendarLaCitaEnEseHorario() {
        try {
            citaResultante = gestorCitas.agendarCita("paciente-bdd", "paciente.bdd@example.com",
                    drRamirez.getId(), "Cardiología", horarioSeleccionado);
        } catch (RuntimeException e) {
            errorCapturado = e;
        }
    }

    @Cuando("el paciente intenta agendar la cita")
    public void elPacienteIntentaAgendarLaCita() {
        try {
            citaResultante = gestorCitas.agendarCita("paciente-bdd", "paciente.bdd@example.com",
                    drRamirez.getId(), "Cardiología", horarioSeleccionado);
        } catch (RuntimeException e) {
            errorCapturado = e;
        }
    }

    @Entonces("el agendamiento es aprobado")
    public void elAgendamientoEsAprobado() {
        assertNotNull(citaResultante);
        assertNull(errorCapturado);
    }

    @Y("se envía una confirmación por correo al paciente")
    public void seEnviaUnaConfirmacionPorCorreoAlPaciente() {
        assertTrue(notificacionService.getBitacora().stream()
                .anyMatch(m -> m.contains("Confirmación de cita")));
    }

    @Entonces("el agendamiento es rechazado")
    public void elAgendamientoEsRechazado() {
        assertNull(citaResultante);
        assertNotNull(errorCapturado);
    }

    @Y("se muestra el mensaje {string}")
    public void seMuestraElMensaje(String mensajeEsperado) {
        assertNotNull(errorCapturado);
        assertEquals(mensajeEsperado, errorCapturado.getMessage());
    }
}

package com.citasmedicas.sprint2;

import com.citasmedicas.dominio.Cita;
import com.citasmedicas.dominio.Medico;
import com.citasmedicas.eventos.CitaEventPublisher;
import com.citasmedicas.excepciones.AnticipacionInsuficienteException;
import com.citasmedicas.excepciones.HorarioNoDisponibleException;
import com.citasmedicas.notificaciones.ConsolaNotificacionService;
import com.citasmedicas.repositorio.CitaRepository;
import com.citasmedicas.repositorio.MedicoRepository;
import com.citasmedicas.seguridad.RelojSistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sprint 2 — HU-03: Agendamiento de citas médicas.
 *
 * Estos tres métodos son, literalmente, los casos de prueba unitarios de la clase
 * GestorCitas documentados en testing/atdd-bdd-tdd.md (ciclo TDD Rojo-Verde-Refactor):
 *   - deberiaPermitirAgendarCitaConHorarioDisponible
 *   - noDeberiaPermitirAgendarEnHorarioOcupado (detecta BUG-001)
 *   - noDeberiaPermitirAnticipacionInsuficiente
 */
class GestorCitasTest {

    private GestorCitas gestorCitas;
    private RelojSistema reloj;
    private Medico drRamirez;
    private LocalDateTime ahora;

    @BeforeEach
    void setUp() {
        CitaRepository citaRepository = new CitaRepository();
        MedicoRepository medicoRepository = new MedicoRepository();
        ConsolaNotificacionService notificacionService = new ConsolaNotificacionService();
        CitaEventPublisher eventPublisher = new CitaEventPublisher();

        reloj = new RelojSistema();
        ahora = LocalDateTime.of(2026, 7, 6, 8, 0);
        reloj.fijarEn(ahora);

        drRamirez = medicoRepository.guardar(new Medico("Ramírez", "Cardiología"));
        gestorCitas = new GestorCitas(citaRepository, notificacionService, eventPublisher, reloj);
    }

    @Test
    @DisplayName("deberiaPermitirAgendarCitaConHorarioDisponible")
    void deberiaPermitirAgendarCitaConHorarioDisponible() {
        LocalDateTime horario = ahora.plusHours(3);

        Cita cita = gestorCitas.agendarCita("paciente-1", "paciente1@example.com",
                drRamirez.getId(), "Cardiología", horario);

        assertNotNull(cita);
        assertEquals(1, gestorCitas.getCantidadCitas());
        assertEquals(horario, cita.getHorario());
    }

    @Test
    @DisplayName("noDeberiaPermitirAgendarEnHorarioOcupado (BUG-001)")
    void noDeberiaPermitirAgendarEnHorarioOcupado() {
        LocalDateTime horario = ahora.plusHours(3);
        gestorCitas.agendarCita("paciente-1", "paciente1@example.com",
                drRamirez.getId(), "Cardiología", horario);

        assertThrows(HorarioNoDisponibleException.class, () ->
                gestorCitas.agendarCita("paciente-2", "paciente2@example.com",
                        drRamirez.getId(), "Cardiología", horario));

        assertEquals(1, gestorCitas.getCantidadCitas(), "No debe crearse una segunda cita en el mismo horario");
    }

    @Test
    @DisplayName("noDeberiaPermitirAnticipacionInsuficiente")
    void noDeberiaPermitirAnticipacionInsuficiente() {
        LocalDateTime horarioMuyProximo = ahora.plusHours(1); // menor a las 2h mínimas (CA-4)

        assertThrows(AnticipacionInsuficienteException.class, () ->
                gestorCitas.agendarCita("paciente-1", "paciente1@example.com",
                        drRamirez.getId(), "Cardiología", horarioMuyProximo));

        assertEquals(0, gestorCitas.getCantidadCitas());
    }

    @Test
    @DisplayName("CA-2 (paciente): un mismo paciente no puede tener dos citas activas en el mismo horario")
    void unMismoPacienteNoPuedeDuplicarHorario() {
        LocalDateTime horario = ahora.plusHours(4);
        Medico otroMedico = new Medico("Gómez", "Dermatología");

        gestorCitas.agendarCita("paciente-1", "paciente1@example.com",
                drRamirez.getId(), "Cardiología", horario);

        assertThrows(HorarioNoDisponibleException.class, () ->
                gestorCitas.agendarCita("paciente-1", "paciente1@example.com",
                        otroMedico.getId(), "Dermatología", horario));
    }
}

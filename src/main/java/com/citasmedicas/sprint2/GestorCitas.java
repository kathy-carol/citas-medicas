package com.citasmedicas.sprint2;

import com.citasmedicas.dominio.Cita;
import com.citasmedicas.eventos.CitaEventPublisher;
import com.citasmedicas.excepciones.AnticipacionInsuficienteException;
import com.citasmedicas.excepciones.HorarioNoDisponibleException;
import com.citasmedicas.notificaciones.NotificacionService;
import com.citasmedicas.repositorio.CitaRepository;
import com.citasmedicas.seguridad.RelojSistema;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Sprint 2 — HU-03: "Como paciente quiero agendar una cita con un médico disponible
 * para recibir atención médica en el horario que me convenga".
 *
 * Esta es la clase <code>GestorCitas</code> descrita en el documento original de
 * TDD/BDD/ATDD. Sus métodos {@link #agendarCita} y {@link #getCantidadCitas}
 * corresponden exactamente a los casos de prueba unitarios documentados en
 * testing/atdd-bdd-tdd.md:
 *   - deberiaPermitirAgendarCitaConHorarioDisponible
 *   - noDeberiaPermitirAgendarEnHorarioOcupado   (BUG-001)
 *   - noDeberiaPermitirAnticipacionInsuficiente
 *
 * Criterios de Aceptación:
 *  CA-1: seleccionar especialidad, médico y fecha/hora disponible.
 *  CA-2: no se puede agendar una cita en un horario ya ocupado (BUG-001).
 *  CA-3: se debe enviar notificación de confirmación al paciente.
 *  CA-4: no se puede agendar con menos de 2 horas de anticipación.
 *  CA-5: si el agendamiento es exitoso, se devuelve el resumen de la cita.
 */
public class GestorCitas {

    public static final int ANTICIPACION_MINIMA_HORAS = 2;

    private final CitaRepository citaRepository;
    private final NotificacionService notificacionService;
    private final CitaEventPublisher eventPublisher;
    private final RelojSistema reloj;

    public GestorCitas(CitaRepository citaRepository, NotificacionService notificacionService,
                        CitaEventPublisher eventPublisher, RelojSistema reloj) {
        this.citaRepository = citaRepository;
        this.notificacionService = notificacionService;
        this.eventPublisher = eventPublisher;
        this.reloj = reloj;
    }

    /**
     * Agenda una nueva cita. Retorna la {@link Cita} confirmada (CA-5) o lanza
     * excepción si viola alguna regla de negocio (CA-2 / CA-4).
     */
    public Cita agendarCita(String pacienteId, String correoPaciente, String medicoId,
                             String especialidad, LocalDateTime horario) {

        // CA-4
        Duration anticipacion = Duration.between(reloj.ahora(), horario);
        if (anticipacion.toMinutes() < ANTICIPACION_MINIMA_HORAS * 60L) {
            throw new AnticipacionInsuficienteException(
                    "Anticipación insuficiente. Mínimo " + ANTICIPACION_MINIMA_HORAS + " horas");
        }

        // CA-2 / BUG-001: unicidad de cita por médico+horario y por paciente+horario
        if (citaRepository.existeCitaActivaParaMedico(medicoId, horario)
                || citaRepository.existeCitaActivaParaPaciente(pacienteId, horario)) {
            throw new HorarioNoDisponibleException();
        }

        Cita cita = new Cita(pacienteId, medicoId, especialidad, horario);
        citaRepository.guardar(cita);

        // CA-3
        notificacionService.enviarConfirmacionCita(correoPaciente,
                "Cita %s confirmada con médico %s el %s".formatted(especialidad, medicoId, horario));

        // Notifica a la agenda del médico (HU-05) en tiempo real — corrige BUG-005
        eventPublisher.publicarCitaCreada(cita);

        return cita; // CA-5: resumen de la cita
    }

    /** Utilidad de consulta usada también en las pruebas unitarias (TDD). */
    public long getCantidadCitas() {
        return citaRepository.listarTodas().size();
    }
}

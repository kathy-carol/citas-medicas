package com.citasmedicas.sprint3;

import com.citasmedicas.dominio.Cita;
import com.citasmedicas.eventos.CitaEventPublisher;
import com.citasmedicas.excepciones.AnticipacionInsuficienteException;
import com.citasmedicas.excepciones.CitaNoEncontradaException;
import com.citasmedicas.excepciones.HorarioNoDisponibleException;
import com.citasmedicas.excepciones.LimiteReprogramacionesException;
import com.citasmedicas.notificaciones.NotificacionService;
import com.citasmedicas.repositorio.CitaRepository;
import com.citasmedicas.seguridad.RelojSistema;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Sprint 3 — HU-04: "Como paciente quiero cancelar o reprogramar una cita agendada
 * para ajustar mi disponibilidad cuando sea necesario".
 *
 * Criterios de Aceptación implementados (ver sprints/sprint-3-cancelacion-reprogramacion.md):
 *  CA-1: el paciente debe poder ver el listado de sus citas activas.
 *  CA-2: se puede cancelar hasta 3 horas antes de la hora programada.
 *  CA-3: se puede reprogramar seleccionando un nuevo horario disponible.
 *  CA-4: se notifica al médico al cancelar o reprogramar.
 *  CA-5: no se permiten más de 2 reprogramaciones para la misma cita.
 *
 * Corrección de defecto incorporada:
 *  BUG-004: al reprogramar, el horario original se libera explícitamente (la cita
 *  cambia de horario en la misma entidad, por lo que el horario anterior deja de
 *  estar "ocupado" automáticamente al no existir ya ninguna cita activa en él).
 */
public class GestionCitasPacienteService {

    public static final int ANTICIPACION_MINIMA_HORAS = 3;

    private final CitaRepository citaRepository;
    private final NotificacionService notificacionService;
    private final CitaEventPublisher eventPublisher;
    private final RelojSistema reloj;

    public GestionCitasPacienteService(CitaRepository citaRepository, NotificacionService notificacionService,
                                        CitaEventPublisher eventPublisher, RelojSistema reloj) {
        this.citaRepository = citaRepository;
        this.notificacionService = notificacionService;
        this.eventPublisher = eventPublisher;
        this.reloj = reloj;
    }

    /** CA-1 */
    public List<Cita> listarCitasActivas(String pacienteId) {
        return citaRepository.listarActivasPorPaciente(pacienteId);
    }

    /** CA-2 */
    public void cancelarCita(String citaId) {
        Cita cita = obtenerCitaOFallar(citaId);
        validarVentanaModificacion(cita);

        cita.cancelar();
        // BUG-004: al cancelar el horario queda automáticamente libre (no hay otra cita
        // activa ocupándolo), no se requiere acción adicional sobre el repositorio.

        notificacionService.notificarMedico(cita.getMedicoId(),
                "El paciente canceló la cita del " + cita.getHorario());
        eventPublisher.publicarCitaCancelada(cita);
    }

    /** CA-3, CA-5 */
    public void reprogramarCita(String citaId, LocalDateTime nuevoHorario) {
        Cita cita = obtenerCitaOFallar(citaId);
        validarVentanaModificacion(cita);

        if (!cita.puedeReprogramarseOtraVez()) {
            throw new LimiteReprogramacionesException();
        }

        if (citaRepository.existeCitaActivaParaMedico(cita.getMedicoId(), nuevoHorario)) {
            throw new HorarioNoDisponibleException();
        }

        LocalDateTime horarioAnterior = cita.getHorario();
        cita.reprogramar(nuevoHorario);
        // BUG-004 corregido: al mutar el horario de la MISMA cita, el horario anterior
        // deja de estar ocupado inmediatamente (no queda ninguna cita activa apuntando a él).

        notificacionService.notificarMedico(cita.getMedicoId(),
                "El paciente reprogramó la cita del %s al %s".formatted(horarioAnterior, nuevoHorario));
        eventPublisher.publicarCitaReprogramada(cita, horarioAnterior);
    }

    private void validarVentanaModificacion(Cita cita) {
        Duration anticipacion = Duration.between(reloj.ahora(), cita.getHorario());
        if (anticipacion.toMinutes() < ANTICIPACION_MINIMA_HORAS * 60L) {
            throw new AnticipacionInsuficienteException(
                    "No es posible modificar la cita con menos de " + ANTICIPACION_MINIMA_HORAS + " horas de anticipación");
        }
    }

    private Cita obtenerCitaOFallar(String citaId) {
        return citaRepository.buscarPorId(citaId)
                .orElseThrow(() -> new CitaNoEncontradaException(citaId));
    }
}

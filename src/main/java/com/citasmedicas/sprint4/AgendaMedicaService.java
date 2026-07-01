package com.citasmedicas.sprint4;

import com.citasmedicas.dominio.Cita;
import com.citasmedicas.eventos.CitaEventListener;
import com.citasmedicas.excepciones.CitaNoEncontradaException;
import com.citasmedicas.excepciones.OperacionNoAutorizadaException;
import com.citasmedicas.repositorio.CitaRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Sprint 4 — HU-05: "Como médico quiero ver mi agenda diaria de citas programadas
 * para organizar mi jornada de atención".
 *
 * Criterios de Aceptación implementados (ver sprints/sprint-4-agenda-medico.md):
 *  CA-1: el médico solo ve las citas asignadas a su propia agenda.
 *  CA-2: las citas se muestran ordenadas cronológicamente.
 *  CA-3: el médico puede marcar una cita como "Atendida" o "No asistió".
 *  CA-4: la agenda se actualiza automáticamente ante cancelaciones/reprogramaciones (BUG-005).
 *  CA-5: el médico puede consultar la agenda de cualquier fecha mediante un filtro.
 *
 * Implementa {@link CitaEventListener} para reaccionar en tiempo real a los eventos
 * publicados por HU-03 y HU-04, corrigiendo BUG-005 ("requiere refrescar manualmente").
 */
public class AgendaMedicaService implements CitaEventListener {

    private final CitaRepository citaRepository;
    /** Bitácora de actualizaciones en tiempo real recibidas — útil para verificación en pruebas. */
    private final List<String> actualizacionesTiempoReal = new CopyOnWriteArrayList<>();

    public AgendaMedicaService(CitaRepository citaRepository) {
        this.citaRepository = citaRepository;
    }

    /** CA-1, CA-2, CA-5 */
    public List<Cita> obtenerAgendaDiaria(String medicoId, LocalDate fecha) {
        LocalDateTime desde = LocalDateTime.of(fecha, LocalTime.MIN);
        LocalDateTime hasta = LocalDateTime.of(fecha, LocalTime.MAX);
        return citaRepository.listarPorMedicoYFecha(medicoId, desde, hasta);
    }

    /** CA-3 */
    public void marcarAtendida(String medicoId, String citaId) {
        Cita cita = obtenerCitaDelMedico(medicoId, citaId);
        cita.marcarAtendida();
    }

    /** CA-3 */
    public void marcarNoAsistio(String medicoId, String citaId) {
        Cita cita = obtenerCitaDelMedico(medicoId, citaId);
        cita.marcarNoAsistio();
    }

    private Cita obtenerCitaDelMedico(String medicoId, String citaId) {
        Cita cita = citaRepository.buscarPorId(citaId)
                .orElseThrow(() -> new CitaNoEncontradaException(citaId));
        // CA-1: seguridad — un médico no puede operar sobre la agenda de otro médico
        if (!cita.getMedicoId().equals(medicoId)) {
            throw new OperacionNoAutorizadaException(
                    "El médico no tiene autorización sobre esta cita");
        }
        return cita;
    }

    public List<String> getActualizacionesTiempoReal() {
        return new ArrayList<>(actualizacionesTiempoReal);
    }

    // --- CitaEventListener: actualización automática (corrige BUG-005) ---

    @Override
    public void onCitaCreada(Cita cita) {
        actualizacionesTiempoReal.add("CREADA:" + cita.getId());
    }

    @Override
    public void onCitaCancelada(Cita cita) {
        actualizacionesTiempoReal.add("CANCELADA:" + cita.getId());
    }

    @Override
    public void onCitaReprogramada(Cita cita, LocalDateTime horarioAnterior) {
        actualizacionesTiempoReal.add("REPROGRAMADA:" + cita.getId() + ":" + horarioAnterior + "->" + cita.getHorario());
    }

    @Override
    public void onCitaEstadoActualizado(Cita cita) {
        actualizacionesTiempoReal.add("ESTADO:" + cita.getId() + ":" + cita.getEstado());
    }
}

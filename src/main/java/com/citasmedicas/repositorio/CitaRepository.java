package com.citasmedicas.repositorio;

import com.citasmedicas.dominio.Cita;
import com.citasmedicas.dominio.EstadoCita;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Repositorio en memoria de Citas.
 *
 * Los métodos de consulta de unicidad (existeCitaActivaPara...) implementan
 * la regla de negocio que corrige BUG-001 (doble agendamiento): se considera
 * ocupado un horario si existe una cita ACTIVA (CONFIRMADA o REPROGRAMADA)
 * para el mismo médico o para el mismo paciente en ese horario exacto.
 */
public class CitaRepository {

    private final Map<String, Cita> porId = new LinkedHashMap<>();

    public Cita guardar(Cita cita) {
        porId.put(cita.getId(), cita);
        return cita;
    }

    public Optional<Cita> buscarPorId(String id) {
        return Optional.ofNullable(porId.get(id));
    }

    public Collection<Cita> listarTodas() {
        return porId.values();
    }

    public List<Cita> listarActivasPorPaciente(String pacienteId) {
        return porId.values().stream()
                .filter(c -> c.getPacienteId().equals(pacienteId) && c.estaActiva())
                .toList();
    }

    public List<Cita> listarPorMedicoYFecha(String medicoId, LocalDateTime desde, LocalDateTime hasta) {
        return porId.values().stream()
                .filter(c -> c.getMedicoId().equals(medicoId))
                .filter(c -> !c.getHorario().isBefore(desde) && c.getHorario().isBefore(hasta))
                .filter(c -> c.getEstado() != EstadoCita.CANCELADA)
                .sorted((a, b) -> a.getHorario().compareTo(b.getHorario()))
                .toList();
    }

    /** BUG-001: valida si el MÉDICO ya tiene una cita activa exactamente en ese horario. */
    public boolean existeCitaActivaParaMedico(String medicoId, LocalDateTime horario) {
        return porId.values().stream()
                .anyMatch(c -> c.getMedicoId().equals(medicoId)
                        && c.getHorario().isEqual(horario)
                        && c.estaActiva());
    }

    /** BUG-001: valida si el PACIENTE ya tiene una cita activa exactamente en ese horario. */
    public boolean existeCitaActivaParaPaciente(String pacienteId, LocalDateTime horario) {
        return porId.values().stream()
                .anyMatch(c -> c.getPacienteId().equals(pacienteId)
                        && c.getHorario().isEqual(horario)
                        && c.estaActiva());
    }
}

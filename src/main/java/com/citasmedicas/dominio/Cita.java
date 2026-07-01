package com.citasmedicas.dominio;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entidad Cita — núcleo de negocio compartido por HU-03, HU-04 y HU-05.
 *
 * Reglas incorporadas:
 *  - HU-03 CA-2 / BUG-001: unicidad de cita por paciente+horario y por médico+horario.
 *  - HU-04 CA-5: máximo 2 reprogramaciones por cita (contador reprogramaciones).
 *  - HU-04 / BUG-004: al reprogramar, el horario original debe liberarse (ver GestionCitasPacienteService).
 *  - HU-05 CA-3: estado ATENDIDA / NO_ASISTIO marcado por el médico.
 */
public class Cita {

    public static final int MAX_REPROGRAMACIONES = 2;

    private final String id;
    private final String pacienteId;
    private final String medicoId;
    private final String especialidad;
    private LocalDateTime horario;
    private EstadoCita estado;
    private int reprogramaciones;
    private String motivoConsulta;

    public Cita(String pacienteId, String medicoId, String especialidad, LocalDateTime horario) {
        this.id = UUID.randomUUID().toString();
        this.pacienteId = pacienteId;
        this.medicoId = medicoId;
        this.especialidad = especialidad;
        this.horario = horario;
        this.estado = EstadoCita.CONFIRMADA;
        this.reprogramaciones = 0;
        this.motivoConsulta = "Consulta general";
    }

    public String getId() { return id; }
    public String getPacienteId() { return pacienteId; }
    public String getMedicoId() { return medicoId; }
    public String getEspecialidad() { return especialidad; }
    public LocalDateTime getHorario() { return horario; }
    public EstadoCita getEstado() { return estado; }
    public int getReprogramaciones() { return reprogramaciones; }
    public String getMotivoConsulta() { return motivoConsulta; }

    public void setMotivoConsulta(String motivoConsulta) { this.motivoConsulta = motivoConsulta; }

    public void cancelar() {
        this.estado = EstadoCita.CANCELADA;
    }

    public void reprogramar(LocalDateTime nuevoHorario) {
        this.horario = nuevoHorario;
        this.estado = EstadoCita.REPROGRAMADA;
        this.reprogramaciones++;
    }

    public void marcarAtendida() { this.estado = EstadoCita.ATENDIDA; }
    public void marcarNoAsistio() { this.estado = EstadoCita.NO_ASISTIO; }

    public boolean estaActiva() {
        return estado == EstadoCita.CONFIRMADA || estado == EstadoCita.REPROGRAMADA;
    }

    public boolean puedeReprogramarseOtraVez() {
        return reprogramaciones < MAX_REPROGRAMACIONES;
    }

    @Override
    public String toString() {
        return "Cita{id='%s', paciente='%s', medico='%s', especialidad='%s', horario=%s, estado=%s}"
                .formatted(id, pacienteId, medicoId, especialidad, horario, estado);
    }
}

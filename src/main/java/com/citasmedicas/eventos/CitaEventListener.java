package com.citasmedicas.eventos;

import com.citasmedicas.dominio.Cita;

/**
 * BUG-005: "La agenda no se actualiza automáticamente cuando un paciente reprograma
 * una cita". La corrección aplicada (ver sprints/sprint-4-agenda-medico.md) fue
 * introducir una notificación en tiempo real ("push") desde el módulo de citas hacia
 * la agenda del médico. Aquí se modela mediante el patrón Observer: cualquier
 * componente que implemente esta interfaz puede suscribirse a los eventos de una
 * cita (creación, cancelación, reprogramación) y reaccionar inmediatamente,
 * sin necesidad de que el médico "refresque" manualmente (comportamiento defectuoso
 * original de BUG-005).
 */
public interface CitaEventListener {

    void onCitaCreada(Cita cita);

    void onCitaCancelada(Cita cita);

    void onCitaReprogramada(Cita cita, java.time.LocalDateTime horarioAnterior);

    void onCitaEstadoActualizado(Cita cita);
}

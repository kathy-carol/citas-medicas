package com.citasmedicas.eventos;

import com.citasmedicas.dominio.Cita;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Publicador central de eventos de Cita. GestorCitas (HU-03) y
 * GestionCitasPacienteService (HU-04) publican eventos aquí; AgendaMedicaService
 * (HU-05) se suscribe para mantenerse sincronizada en tiempo real — corrección
 * aplicada para BUG-005.
 */
public class CitaEventPublisher {

    private final List<CitaEventListener> listeners = new ArrayList<>();

    public void suscribir(CitaEventListener listener) {
        listeners.add(listener);
    }

    public void publicarCitaCreada(Cita cita) {
        listeners.forEach(l -> l.onCitaCreada(cita));
    }

    public void publicarCitaCancelada(Cita cita) {
        listeners.forEach(l -> l.onCitaCancelada(cita));
    }

    public void publicarCitaReprogramada(Cita cita, LocalDateTime horarioAnterior) {
        listeners.forEach(l -> l.onCitaReprogramada(cita, horarioAnterior));
    }

    public void publicarCitaEstadoActualizado(Cita cita) {
        listeners.forEach(l -> l.onCitaEstadoActualizado(cita));
    }
}

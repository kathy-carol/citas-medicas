package com.citasmedicas.excepciones;

/** HU-03 CA-2 / BUG-001: no se puede agendar en un horario ya ocupado (mismo médico o mismo paciente). */
public class HorarioNoDisponibleException extends RuntimeException {
    public HorarioNoDisponibleException() {
        super("El horario seleccionado no está disponible");
    }
}

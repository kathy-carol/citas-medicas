package com.citasmedicas.excepciones;

/** Se lanza cuando se referencia una cita inexistente. */
public class CitaNoEncontradaException extends RuntimeException {
    public CitaNoEncontradaException(String citaId) {
        super("No se encontró la cita: " + citaId);
    }
}

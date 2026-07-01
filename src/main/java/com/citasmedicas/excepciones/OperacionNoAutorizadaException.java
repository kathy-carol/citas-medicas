package com.citasmedicas.excepciones;

/** HU-05 CA-1: un médico solo puede ver/operar sobre las citas asignadas a su propia agenda. */
public class OperacionNoAutorizadaException extends RuntimeException {
    public OperacionNoAutorizadaException(String mensaje) {
        super(mensaje);
    }
}

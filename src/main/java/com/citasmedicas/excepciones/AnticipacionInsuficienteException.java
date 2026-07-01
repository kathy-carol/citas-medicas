package com.citasmedicas.excepciones;

/** HU-03 CA-4 / HU-04 CA-2: no se permite agendar, cancelar o reprogramar con anticipación insuficiente. */
public class AnticipacionInsuficienteException extends RuntimeException {
    public AnticipacionInsuficienteException(String mensaje) {
        super(mensaje);
    }
}

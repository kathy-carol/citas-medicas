package com.citasmedicas.excepciones;

/** HU-02: correo o contraseña incorrectos. */
public class CredencialesInvalidasException extends RuntimeException {
    public CredencialesInvalidasException() {
        super("Correo o contraseña incorrectos");
    }
}

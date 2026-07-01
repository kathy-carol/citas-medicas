package com.citasmedicas.excepciones;

/** HU-01 CA-2: el correo electrónico ya está registrado. */
public class CorreoYaRegistradoException extends RuntimeException {
    public CorreoYaRegistradoException(String correo) {
        super("Este correo ya está registrado: " + correo);
    }
}

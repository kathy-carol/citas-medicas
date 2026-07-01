package com.citasmedicas.excepciones;

/**
 * BUG-002: el sistema NO debe permitir iniciar sesión con una cuenta
 * cuyo correo electrónico no ha sido confirmado.
 */
public class CorreoNoConfirmadoException extends RuntimeException {
    public CorreoNoConfirmadoException() {
        super("Debe confirmar su correo electrónico antes de iniciar sesión");
    }
}

package com.citasmedicas.excepciones;

/** HU-01 CA-3: la contraseña debe tener mínimo 8 caracteres, incluyendo letras y números. */
public class PasswordDebilException extends RuntimeException {
    public PasswordDebilException() {
        super("La contraseña debe tener al menos 8 caracteres, incluyendo letras y números");
    }
}

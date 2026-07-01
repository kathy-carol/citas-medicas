package com.citasmedicas.excepciones;

/** HU-02 CA-2: la cuenta se bloquea temporalmente tras 3 intentos fallidos consecutivos. */
public class CuentaBloqueadaException extends RuntimeException {
    public CuentaBloqueadaException() {
        super("Cuenta bloqueada temporalmente. Intente nuevamente en 15 minutos");
    }
}

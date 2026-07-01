package com.citasmedicas.excepciones;

import com.citasmedicas.dominio.Cita;

/** HU-04 CA-5: no se permiten más de 2 reprogramaciones para la misma cita. */
public class LimiteReprogramacionesException extends RuntimeException {
    public LimiteReprogramacionesException() {
        super("No es posible reprogramar: se alcanzó el límite de " + Cita.MAX_REPROGRAMACIONES + " reprogramaciones");
    }
}

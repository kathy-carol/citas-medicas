package com.citasmedicas.dominio;

/**
 * Estados posibles del ciclo de vida de una Cita.
 * Corresponde al detalle funcional de HU-03, HU-04 y HU-05.
 */
public enum EstadoCita {
    CONFIRMADA,
    CANCELADA,
    REPROGRAMADA,
    ATENDIDA,
    NO_ASISTIO
}

package com.citasmedicas.excepciones;

/** HU-01 CA-1: todos los campos obligatorios del formulario deben completarse. */
public class CampoObligatorioException extends RuntimeException {
    public CampoObligatorioException(String campo) {
        super("El campo obligatorio no fue completado: " + campo);
    }
}

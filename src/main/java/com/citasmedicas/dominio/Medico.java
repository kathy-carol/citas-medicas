package com.citasmedicas.dominio;

import java.util.UUID;

/**
 * Entidad Médico — soporta HU-03 (selección de médico) y HU-05 (agenda diaria propia).
 */
public class Medico {

    private final String id;
    private final String nombre;
    private final String especialidad;

    public Medico(String nombre, String especialidad) {
        this.id = UUID.randomUUID().toString();
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }

    @Override
    public String toString() {
        return "Dr(a). %s (%s)".formatted(nombre, especialidad);
    }
}

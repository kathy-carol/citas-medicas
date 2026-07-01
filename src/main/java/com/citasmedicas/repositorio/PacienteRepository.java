package com.citasmedicas.repositorio;

import com.citasmedicas.dominio.Paciente;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Repositorio en memoria de Pacientes.
 * En un entorno productivo esta interfaz se respaldaría con una base de datos
 * (ver docs/testing y sprints para la arquitectura objetivo); para este proyecto
 * de referencia se usa una implementación in-memory para que el sistema
 * compile y se ejecute sin dependencias externas.
 */
public class PacienteRepository {

    private final Map<String, Paciente> porId = new LinkedHashMap<>();

    public Paciente guardar(Paciente paciente) {
        porId.put(paciente.getId(), paciente);
        return paciente;
    }

    public Optional<Paciente> buscarPorId(String id) {
        return Optional.ofNullable(porId.get(id));
    }

    public Optional<Paciente> buscarPorCorreo(String correo) {
        String normalizado = correo.toLowerCase();
        return porId.values().stream()
                .filter(p -> p.getCorreo().equals(normalizado))
                .findFirst();
    }

    public boolean existeCorreo(String correo) {
        return buscarPorCorreo(correo).isPresent();
    }

    public Collection<Paciente> listarTodos() {
        return porId.values();
    }
}

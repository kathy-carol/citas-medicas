package com.citasmedicas.repositorio;

import com.citasmedicas.dominio.Medico;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/** Repositorio en memoria de Médicos. */
public class MedicoRepository {

    private final Map<String, Medico> porId = new LinkedHashMap<>();

    public Medico guardar(Medico medico) {
        porId.put(medico.getId(), medico);
        return medico;
    }

    public Optional<Medico> buscarPorId(String id) {
        return Optional.ofNullable(porId.get(id));
    }

    public Collection<Medico> listarTodos() {
        return porId.values();
    }

    public Collection<Medico> listarPorEspecialidad(String especialidad) {
        return porId.values().stream()
                .filter(m -> m.getEspecialidad().equalsIgnoreCase(especialidad))
                .toList();
    }
}

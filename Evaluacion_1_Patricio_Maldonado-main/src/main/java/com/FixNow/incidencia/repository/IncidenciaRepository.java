package com.FixNow.incidencia.repository;

import com.FixNow.incidencia.model.Incidencia;
import com.FixNow.incidencia.model.EstadoIncidencia;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class IncidenciaRepository {

    private final List<Incidencia> incidencias = new ArrayList<>();
    private Long contadorId = 1L;

    public Incidencia guardar(Incidencia incidencia) {
        incidencia.setId(contadorId++);
        incidencias.add(incidencia);
        return incidencia;
    }

    public List<Incidencia> obtenerTodas() {
        return new ArrayList<>(incidencias);
    }

    public Optional<Incidencia> obtenerPorId(Long id) {
        return incidencias.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst();
    }

    public boolean eliminar(Long id) {
        return incidencias.removeIf(i -> i.getId().equals(id));
    }

    // Búsqueda por estado
    public List<Incidencia> obtenerPorEstado(EstadoIncidencia estado) {
        return incidencias.stream()
                .filter(i -> i.getEstado().equals(estado))
                .collect(Collectors.toList());
    }

    // Ordenadas por prioridad (CRITICA primero)
    public List<Incidencia> obtenerOrdenadoPorPrioridad() {
        return incidencias.stream()
                .sorted(Comparator.comparing(Incidencia::getPrioridad).reversed())
                .collect(Collectors.toList());
    }
}
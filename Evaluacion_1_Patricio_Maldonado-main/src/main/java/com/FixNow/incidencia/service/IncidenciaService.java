package com.FixNow.incidencia.service;

import com.FixNow.incidencia.model.Incidencia;
import com.FixNow.incidencia.model.EstadoIncidencia;
import com.FixNow.incidencia.repository.IncidenciaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class IncidenciaService {

    private final IncidenciaRepository repository;

    public IncidenciaService(IncidenciaRepository repository) {
        this.repository = repository;
    }

    public Incidencia crear(Incidencia incidencia) {
        incidencia.setFechaRegistro(LocalDateTime.now());
        incidencia.setEstado(EstadoIncidencia.ABIERTA);
        return repository.guardar(incidencia);
    }

    public List<Incidencia> obtenerTodas() {
        return repository.obtenerTodas();
    }

    public Optional<Incidencia> obtenerPorId(Long id) {
        return repository.obtenerPorId(id);
    }

    public Optional<Incidencia> actualizar(Long id, Incidencia datos) {
        return repository.obtenerPorId(id).map(existente -> {
            existente.setTitulo(datos.getTitulo());
            existente.setDescripcion(datos.getDescripcion());
            existente.setUsuarioReportador(datos.getUsuarioReportador());
            existente.setEstado(datos.getEstado());
            existente.setPrioridad(datos.getPrioridad());
            return existente;
        });
    }

    public boolean eliminar(Long id) {
        return repository.eliminar(id);
    }

    public List<Incidencia> obtenerPorEstado(EstadoIncidencia estado) {
        return repository.obtenerPorEstado(estado);
    }

    public List<Incidencia> obtenerOrdenadoPorPrioridad() {
        return repository.obtenerOrdenadoPorPrioridad();
    }
}
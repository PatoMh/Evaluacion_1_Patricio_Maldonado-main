package com.FixNow.incidencia.controller;

import com.FixNow.incidencia.exception.RecursoNoEncontradoException;
import com.FixNow.incidencia.model.Incidencia;
import com.FixNow.incidencia.model.EstadoIncidencia;
import com.FixNow.incidencia.service.IncidenciaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidencias")
public class IncidenciaController {

    private final IncidenciaService service;

    public IncidenciaController(IncidenciaService service) {
        this.service = service;
    }

    // POST /api/incidencias — crear
    @PostMapping
    public ResponseEntity<Incidencia> crear(@Valid @RequestBody Incidencia incidencia) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(incidencia));
    }

    // GET /api/incidencias — obtener todas
    @GetMapping
    public ResponseEntity<List<Incidencia>> obtenerTodas() {
        return ResponseEntity.ok(service.obtenerTodas());
    }

    // GET /api/incidencias/{id} — obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Incidencia> obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new RecursoNoEncontradoException("Incidencia con id " + id + " no encontrada"));
    }

    // PUT /api/incidencias/{id} — actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Incidencia> actualizar(@PathVariable Long id,
            @Valid @RequestBody Incidencia datos) {
        return service.actualizar(id, datos)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new RecursoNoEncontradoException("Incidencia con id " + id + " no encontrada"));
    }

    // DELETE /api/incidencias/{id} — eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!service.eliminar(id)) {
            throw new RecursoNoEncontradoException("Incidencia con id " + id + " no encontrada");
        }
        return ResponseEntity.noContent().build();
    }

    // GET /api/incidencias/estado/{estado} — filtrar por estado
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Incidencia>> porEstado(@PathVariable EstadoIncidencia estado) {
        return ResponseEntity.ok(service.obtenerPorEstado(estado));
    }

    // GET /api/incidencias/ordenadas/prioridad — ordenadas por prioridad
    @GetMapping("/ordenadas/prioridad")
    public ResponseEntity<List<Incidencia>> ordenadaPorPrioridad() {
        return ResponseEntity.ok(service.obtenerOrdenadoPorPrioridad());
    }
}
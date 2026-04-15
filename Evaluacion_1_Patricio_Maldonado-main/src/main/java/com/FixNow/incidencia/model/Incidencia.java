package com.FixNow.incidencia.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class Incidencia {

    private Long id;

    @NotBlank(message = "El título no puede estar vacío")
    private String titulo;

    @NotBlank(message = "La descripción no puede estar vacía")
    private String descripcion;

    @NotBlank(message = "El usuario no puede estar vacío")
    private String usuarioReportador;

    @NotNull(message = "El estado no puede ser nulo")
    private EstadoIncidencia estado;

    @NotNull(message = "La prioridad no puede ser nula")
    private PrioridadIncidencia prioridad;

    private LocalDateTime fechaRegistro;

    // Constructor vacío
    public Incidencia() {
    }

    // Constructor completo
    public Incidencia(Long id, String titulo, String descripcion, String usuarioReportador,
            EstadoIncidencia estado, PrioridadIncidencia prioridad) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.usuarioReportador = usuarioReportador;
        this.estado = estado;
        this.prioridad = prioridad;
        this.fechaRegistro = LocalDateTime.now();
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUsuarioReportador() {
        return usuarioReportador;
    }

    public void setUsuarioReportador(String usuarioReportador) {
        this.usuarioReportador = usuarioReportador;
    }

    public EstadoIncidencia getEstado() {
        return estado;
    }

    public void setEstado(EstadoIncidencia estado) {
        this.estado = estado;
    }

    public PrioridadIncidencia getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(PrioridadIncidencia prioridad) {
        this.prioridad = prioridad;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}
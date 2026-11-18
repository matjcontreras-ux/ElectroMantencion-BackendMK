package com.electromantencion.ms_servicios.dto;

import java.time.LocalDate;
import java.util.UUID;

public class ServicioResponse {

    private UUID id;
    private String codigo;
    private String titulo;
    private String descripcion;
    private String direccion;
    private String estado;
    private String prioridad;
    private UUID tecnicoId;
    private LocalDate fechaProgramada;

    public ServicioResponse() {
    }

    public ServicioResponse(
            UUID id,
            String codigo,
            String titulo,
            String descripcion,
            String direccion,
            String estado,
            String prioridad,
            UUID tecnicoId,
            LocalDate fechaProgramada) {

        this.id = id;
        this.codigo = codigo;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.direccion = direccion;
        this.estado = estado;
        this.prioridad = prioridad;
        this.tecnicoId = tecnicoId;
        this.fechaProgramada = fechaProgramada;
    }

    public UUID getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getEstado() {
        return estado;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public UUID getTecnicoId() {
        return tecnicoId;
    }

    public LocalDate getFechaProgramada() {
        return fechaProgramada;
    }
}

package com.electromantencion.ms_asistencia.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class AsistenciaResponse {

    private UUID id;
    private UUID tecnicoId;
    private UUID servicioId;
    private String tipo;
    private LocalDateTime fechaHora;
    private Double latitud;
    private Double longitud;
    private String evidenciaUrl;

    public AsistenciaResponse() {
    }

    public AsistenciaResponse(
            UUID id,
            UUID tecnicoId,
            UUID servicioId,
            String tipo,
            LocalDateTime fechaHora,
            Double latitud,
            Double longitud,
            String evidenciaUrl) {

        this.id = id;
        this.tecnicoId = tecnicoId;
        this.servicioId = servicioId;
        this.tipo = tipo;
        this.fechaHora = fechaHora;
        this.latitud = latitud;
        this.longitud = longitud;
        this.evidenciaUrl = evidenciaUrl;
    }

    public UUID getId() {
        return id;
    }

    public UUID getTecnicoId() {
        return tecnicoId;
    }

    public UUID getServicioId() {
        return servicioId;
    }

    public String getTipo() {
        return tipo;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public Double getLatitud() {
        return latitud;
    }

    public Double getLongitud() {
        return longitud;
    }

    public String getEvidenciaUrl() {
        return evidenciaUrl;
    }
}

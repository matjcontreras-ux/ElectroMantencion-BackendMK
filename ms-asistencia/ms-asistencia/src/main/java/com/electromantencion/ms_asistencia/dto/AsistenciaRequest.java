
package com.electromantencion.ms_asistencia.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.util.UUID;

public class AsistenciaRequest {

    @NotNull(message = "El ID del técnico es obligatorio")
    private UUID tecnicoId;

    private UUID servicioId;

    @NotNull(message = "El tipo de asistencia es obligatorio")
    @Pattern(
        regexp = "ENTRADA|SALIDA",
        message = "El tipo debe ser ENTRADA o SALIDA"
    )
    private String tipo;

    private Double latitud;

    private Double longitud;

    private String evidenciaUrl;

    public UUID getTecnicoId() {
        return tecnicoId;
    }

    public void setTecnicoId(UUID tecnicoId) {
        this.tecnicoId = tecnicoId;
    }

    public UUID getServicioId() {
        return servicioId;
    }

    public void setServicioId(UUID servicioId) {
        this.servicioId = servicioId;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Double getLatitud() {
        return latitud;
    }

    public void setLatitud(Double latitud) {
        this.latitud = latitud;
    }

    public Double getLongitud() {
        return longitud;
    }

    public void setLongitud(Double longitud) {
        this.longitud = longitud;
    }

    public String getEvidenciaUrl() {
        return evidenciaUrl;
    }

    public void setEvidenciaUrl(String evidenciaUrl) {
        this.evidenciaUrl = evidenciaUrl;
    }
}

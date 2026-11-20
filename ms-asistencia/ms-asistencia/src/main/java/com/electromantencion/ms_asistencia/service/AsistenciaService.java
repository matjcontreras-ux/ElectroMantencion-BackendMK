
package com.electromantencion.ms_asistencia.service;

import com.electromantencion.ms_asistencia.dto.AsistenciaRequest;
import com.electromantencion.ms_asistencia.dto.AsistenciaResponse;
import com.electromantencion.ms_asistencia.model.Asistencia;
import com.electromantencion.ms_asistencia.repository.AsistenciaRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AsistenciaService {

    private final AsistenciaRepository asistenciaRepository;

    public AsistenciaService(AsistenciaRepository asistenciaRepository) {
        this.asistenciaRepository = asistenciaRepository;
    }

    public List<AsistenciaResponse> listarTodas() {
        return asistenciaRepository.findAll()
                .stream()
                .map(this::convertirRespuesta)
                .collect(Collectors.toList());
    }

    public List<AsistenciaResponse> listarPorTecnico(UUID tecnicoId) {
        return asistenciaRepository.findByTecnicoId(tecnicoId)
                .stream()
                .map(this::convertirRespuesta)
                .collect(Collectors.toList());
    }

    public List<AsistenciaResponse> listarPorServicio(UUID servicioId) {
        return asistenciaRepository.findByServicioId(servicioId)
                .stream()
                .map(this::convertirRespuesta)
                .collect(Collectors.toList());
    }

    public AsistenciaResponse buscarPorId(UUID id) {
        Asistencia asistencia = asistenciaRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Asistencia no encontrada"));

        return convertirRespuesta(asistencia);
    }

    public AsistenciaResponse registrar(AsistenciaRequest request) {

        Asistencia asistencia = new Asistencia();

        asistencia.setTecnicoId(request.getTecnicoId());
        asistencia.setServicioId(request.getServicioId());
        asistencia.setTipo(request.getTipo());
        asistencia.setFechaHora(LocalDateTime.now());
        asistencia.setLatitud(request.getLatitud());
        asistencia.setLongitud(request.getLongitud());
        asistencia.setEvidenciaUrl(request.getEvidenciaUrl());

        Asistencia guardada = asistenciaRepository.save(asistencia);

        return convertirRespuesta(guardada);
    }

    public void eliminar(UUID id) {
        if (!asistenciaRepository.existsById(id)) {
            throw new RuntimeException("Asistencia no encontrada");
        }

        asistenciaRepository.deleteById(id);
    }

    private AsistenciaResponse convertirRespuesta(Asistencia asistencia) {

        return new AsistenciaResponse(
                asistencia.getId(),
                asistencia.getTecnicoId(),
                asistencia.getServicioId(),
                asistencia.getTipo(),
                asistencia.getFechaHora(),
                asistencia.getLatitud(),
                asistencia.getLongitud(),
                asistencia.getEvidenciaUrl()
        );
    }
}

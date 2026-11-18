package com.electromantencion.ms_servicios.service;

import com.electromantencion.ms_servicios.dto.ServicioRequest;
import com.electromantencion.ms_servicios.dto.ServicioResponse;
import com.electromantencion.ms_servicios.model.Servicio;
import com.electromantencion.ms_servicios.repository.ServicioRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ServicioService {

    private final ServicioRepository servicioRepository;

    public ServicioService(ServicioRepository servicioRepository) {
        this.servicioRepository = servicioRepository;
    }

    public List<ServicioResponse> listarServicios() {
        return servicioRepository.findAll()
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    public ServicioResponse buscarPorId(UUID id) {
        return convertirAResponse(
                servicioRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Servicio no encontrado"))
        );
    }

    public ServicioResponse buscarPorCodigo(String codigo) {
        return convertirAResponse(
                servicioRepository.findByCodigo(codigo)
                        .orElseThrow(() -> new RuntimeException("Servicio no encontrado"))
        );
    }

    public ServicioResponse registrarServicio(ServicioRequest datos) {

        if (servicioRepository.existsByCodigo(datos.getCodigo())) {
            throw new RuntimeException("Ya existe un servicio con ese código");
        }

        Servicio servicio = new Servicio();
        copiarDatos(datos, servicio);

        return convertirAResponse(servicioRepository.save(servicio));
    }

    public ServicioResponse actualizarServicio(UUID id, ServicioRequest datos) {

        Servicio servicio = servicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));

        servicioRepository.findByCodigo(datos.getCodigo())
                .filter(otro -> !otro.getId().equals(id))
                .ifPresent(otro -> {
                    throw new RuntimeException("Ya existe un servicio con ese código");
                });

        copiarDatos(datos, servicio);

        return convertirAResponse(servicioRepository.save(servicio));
    }

    public void eliminarServicio(UUID id) {

        Servicio servicio = servicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));

        servicioRepository.delete(servicio);
    }

    private void copiarDatos(ServicioRequest datos, Servicio servicio) {
        servicio.setCodigo(datos.getCodigo());
        servicio.setTitulo(datos.getTitulo());
        servicio.setDescripcion(datos.getDescripcion());
        servicio.setDireccion(datos.getDireccion());
        servicio.setEstado(datos.getEstado());
        servicio.setPrioridad(datos.getPrioridad());
        servicio.setTecnicoId(datos.getTecnicoId());
        servicio.setFechaProgramada(datos.getFechaProgramada());
    }

    private ServicioResponse convertirAResponse(Servicio servicio) {
        return new ServicioResponse(
                servicio.getId(),
                servicio.getCodigo(),
                servicio.getTitulo(),
                servicio.getDescripcion(),
                servicio.getDireccion(),
                servicio.getEstado(),
                servicio.getPrioridad(),
                servicio.getTecnicoId(),
                servicio.getFechaProgramada()
        );
    }
}
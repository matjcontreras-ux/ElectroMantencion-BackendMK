package com.electromantencion.ms_servicios.controller;

import com.electromantencion.ms_servicios.dto.ServicioRequest;
import com.electromantencion.ms_servicios.dto.ServicioResponse;
import com.electromantencion.ms_servicios.service.ServicioService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/servicios")
@CrossOrigin(origins = "*")
public class ServicioController {

    private final ServicioService servicioService;

    public ServicioController(ServicioService servicioService) {
        this.servicioService = servicioService;
    }

    @GetMapping
    public List<ServicioResponse> listarServicios() {
        return servicioService.listarServicios();
    }

    @GetMapping("/{id}")
    public ServicioResponse buscarPorId(@PathVariable UUID id) {
        return servicioService.buscarPorId(id);
    }

    @GetMapping("/codigo/{codigo}")
    public ServicioResponse buscarPorCodigo(@PathVariable String codigo) {
        return servicioService.buscarPorCodigo(codigo);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ServicioResponse registrarServicio(
            @Valid @RequestBody ServicioRequest solicitud) {
        return servicioService.registrarServicio(solicitud);
    }

    @PutMapping("/{id}")
    public ServicioResponse actualizarServicio(
            @PathVariable UUID id,
            @Valid @RequestBody ServicioRequest solicitud) {
        return servicioService.actualizarServicio(id, solicitud);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarServicio(@PathVariable UUID id) {
        servicioService.eliminarServicio(id);
    }
}
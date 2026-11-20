
package com.electromantencion.ms_asistencia.controller;

import com.electromantencion.ms_asistencia.dto.AsistenciaRequest;
import com.electromantencion.ms_asistencia.dto.AsistenciaResponse;
import com.electromantencion.ms_asistencia.service.AsistenciaService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/asistencias")
@CrossOrigin(origins = "*")
public class AsistenciaController {

    private final AsistenciaService asistenciaService;

    public AsistenciaController(AsistenciaService asistenciaService) {
        this.asistenciaService = asistenciaService;
    }

    @GetMapping
    public ResponseEntity<List<AsistenciaResponse>> listarTodas() {
        return ResponseEntity.ok(asistenciaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AsistenciaResponse> buscarPorId(
            @PathVariable UUID id) {

        return ResponseEntity.ok(asistenciaService.buscarPorId(id));
    }

    @GetMapping("/tecnico/{tecnicoId}")
    public ResponseEntity<List<AsistenciaResponse>> listarPorTecnico(
            @PathVariable UUID tecnicoId) {

        return ResponseEntity.ok(
                asistenciaService.listarPorTecnico(tecnicoId));
    }

    @GetMapping("/servicio/{servicioId}")
    public ResponseEntity<List<AsistenciaResponse>> listarPorServicio(
            @PathVariable UUID servicioId) {

        return ResponseEntity.ok(
                asistenciaService.listarPorServicio(servicioId));
    }

    @PostMapping
    public ResponseEntity<AsistenciaResponse> registrar(
            @Valid @RequestBody AsistenciaRequest request) {

        AsistenciaResponse respuesta = asistenciaService.registrar(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {

        asistenciaService.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}

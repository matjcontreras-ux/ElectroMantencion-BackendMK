
package com.electromantencion.ms_usuarios.controller;

import com.electromantencion.ms_usuarios.dto.UsuarioRequest;
import com.electromantencion.ms_usuarios.dto.UsuarioResponse;
import com.electromantencion.ms_usuarios.dto.LoginRequest;
import com.electromantencion.ms_usuarios.dto.LoginResponse;
import com.electromantencion.ms_usuarios.service.UsuarioService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listarUsuarios() {
        return ResponseEntity.ok(usuarioService.listarUsuarios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponse> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(usuarioService.buscarPorId(id));
    }

    @GetMapping("/rut/{rut}")
    public ResponseEntity<UsuarioResponse> buscarPorRut(@PathVariable String rut) {
        return ResponseEntity.ok(usuarioService.buscarPorRut(rut));
    }

    // INICIO DE SESION
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> iniciarSesion(
            @Valid @RequestBody LoginRequest request) {

        LoginResponse respuesta = usuarioService.iniciarSesion(
                request.rut(),
                request.contrasena()
        );

        return ResponseEntity.ok(respuesta);
    }

    @PostMapping
    public ResponseEntity<UsuarioResponse> registrarUsuario(
            @Valid @RequestBody UsuarioRequest request) {

        UsuarioResponse nuevoUsuario = usuarioService.registrarUsuario(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponse> actualizarUsuario(
            @PathVariable UUID id,
            @Valid @RequestBody UsuarioRequest request) {

        return ResponseEntity.ok(usuarioService.actualizarUsuario(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable UUID id) {
        usuarioService.eliminarUsuario(id);
        return ResponseEntity.noContent().build();
    }
}

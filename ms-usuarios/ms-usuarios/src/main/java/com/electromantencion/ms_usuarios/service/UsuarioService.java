
package com.electromantencion.ms_usuarios.service;

import com.electromantencion.ms_usuarios.model.Usuario;
import com.electromantencion.ms_usuarios.repository.UsuarioRepository;
import com.electromantencion.ms_usuarios.dto.UsuarioRequest;
import com.electromantencion.ms_usuarios.dto.UsuarioResponse;
import com.electromantencion.ms_usuarios.dto.LoginResponse;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordService passwordService;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PasswordService passwordService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordService = passwordService;
    }

    public List<UsuarioResponse> listarUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    public UsuarioResponse buscarPorId(UUID id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return convertirAResponse(usuario);
    }

    public UsuarioResponse buscarPorRut(String rut) {
        Usuario usuario = usuarioRepository.findByRut(rut)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return convertirAResponse(usuario);
    }

    // INICIO DE SESION
    public LoginResponse iniciarSesion(String rut, String contrasena) {

        Usuario usuario = usuarioRepository.findByRut(rut)
                .orElseThrow(() -> new RuntimeException("Credenciales incorrectas"));

        if (!usuario.isActivo()) {
            throw new RuntimeException("Usuario inactivo");
        }

        boolean contrasenaCorrecta = passwordService.verificar(
                contrasena,
                usuario.getContrasenaHash()
        );

        if (!contrasenaCorrecta) {
            throw new RuntimeException("Credenciales incorrectas");
        }

        return new LoginResponse(
                usuario.getId(),
                usuario.getRut(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getRol().name(),
                usuario.getEspecialidad(),
                usuario.isActivo()
        );
    }

    public UsuarioResponse registrarUsuario(UsuarioRequest request) {

        if (usuarioRepository.existsByRut(request.rut())) {
            throw new RuntimeException("El RUT ya está registrado");
        }

        if (usuarioRepository.existsByCorreo(request.correo())) {
            throw new RuntimeException("El correo ya está registrado");
        }

        Usuario usuario = new Usuario(
                request.rut(),
                request.nombre(),
                request.correo(),
                passwordService.encriptar(request.contrasena()),
                request.rol(),
                request.especialidad()
        );

        return convertirAResponse(usuarioRepository.save(usuario));
    }

    public UsuarioResponse actualizarUsuario(UUID id, UsuarioRequest request) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setRut(request.rut());
        usuario.setNombre(request.nombre());
        usuario.setCorreo(request.correo());
        usuario.setRol(request.rol());
        usuario.setEspecialidad(request.especialidad());

        return convertirAResponse(usuarioRepository.save(usuario));
    }

    public void eliminarUsuario(UUID id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuarioRepository.delete(usuario);
    }

    private UsuarioResponse convertirAResponse(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getRut(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getRol(),
                usuario.getEspecialidad(),
                usuario.isActivo()
        );
    }
}

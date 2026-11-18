
package com.electromantencion.ms_usuarios.dto;

import com.electromantencion.ms_usuarios.model.RolUsuario;
import java.util.UUID;

public record UsuarioResponse(
        UUID id,
        String rut,
        String nombre,
        String correo,
        RolUsuario rol,
        String especialidad,
        boolean activo
) {
}

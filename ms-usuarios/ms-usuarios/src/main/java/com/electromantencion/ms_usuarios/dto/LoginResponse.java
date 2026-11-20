
package com.electromantencion.ms_usuarios.dto;

import java.util.UUID;

public record LoginResponse(
        UUID id,
        String rut,
        String nombre,
        String correo,
        String rol,
        String especialidad,
        boolean activo
) {}

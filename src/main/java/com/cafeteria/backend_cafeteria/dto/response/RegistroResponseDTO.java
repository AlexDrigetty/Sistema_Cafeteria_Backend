package com.cafeteria.backend_cafeteria.dto.response;

import com.cafeteria.backend_cafeteria.dto.enums.RolUsuario;


public record RegistroResponseDTO (
        String nombre,
        String correo,
        RolUsuario rol
) {
}

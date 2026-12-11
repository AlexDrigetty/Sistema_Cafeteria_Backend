package com.cafeteria.backend_cafeteria.dto.response;

import com.cafeteria.backend_cafeteria.dto.enums.RolUsuario;

public record LoginResponseDto(
        String token,
        String mensaje,
        RolUsuario rol
) {
}

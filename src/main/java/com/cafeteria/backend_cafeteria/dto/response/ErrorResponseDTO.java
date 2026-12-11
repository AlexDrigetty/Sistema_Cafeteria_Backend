package com.cafeteria.backend_cafeteria.dto.response;

import java.time.LocalDateTime;

public record ErrorResponseDTO(
        LocalDateTime tiempo,
        int status,
        String error,
        String mensaje,
        String path
) {}

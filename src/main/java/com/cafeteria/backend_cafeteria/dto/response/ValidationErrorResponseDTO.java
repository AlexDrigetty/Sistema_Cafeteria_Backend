package com.cafeteria.backend_cafeteria.dto.response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public record ValidationErrorResponseDTO(
        LocalDateTime tiempo,
        int status,
        String error,
        String mensajeGeneral,
        Map<String, List<String>> erroresCampos,
        String path
) {}
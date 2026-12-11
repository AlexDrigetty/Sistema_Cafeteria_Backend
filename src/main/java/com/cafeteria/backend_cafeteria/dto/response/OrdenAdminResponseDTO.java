package com.cafeteria.backend_cafeteria.dto.response;

import com.cafeteria.backend_cafeteria.dto.enums.EstadoOrden;

import java.time.LocalDateTime;

public record OrdenAdminResponseDTO(
        long id,
        LocalDateTime fecha,
        String cliente,
        Double total,
        EstadoOrden estado
) {
}

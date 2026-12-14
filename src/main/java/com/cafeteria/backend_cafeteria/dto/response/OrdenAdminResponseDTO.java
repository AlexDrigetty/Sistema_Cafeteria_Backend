package com.cafeteria.backend_cafeteria.dto.response;

import com.cafeteria.backend_cafeteria.dto.enums.EstadoOrden;

import java.time.LocalDateTime;
import java.util.List;

public record OrdenAdminResponseDTO(
        long id,
        LocalDateTime fecha,
        String cliente,
        List<DetalleOrdenResponseDTO> detalles,
        Double total,
        EstadoOrden estado
) {
}

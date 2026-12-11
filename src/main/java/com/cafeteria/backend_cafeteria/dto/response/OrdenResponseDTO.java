package com.cafeteria.backend_cafeteria.dto.response;

import com.cafeteria.backend_cafeteria.dto.enums.EstadoOrden;
import java.time.LocalDateTime;
import java.util.List;

public record OrdenResponseDTO(
        Long id,
        LocalDateTime fecha,
        EstadoOrden estado,
        List<DetalleOrdenResponseDTO> detalles,
        Double total
) {
}

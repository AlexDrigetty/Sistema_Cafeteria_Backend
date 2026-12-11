package com.cafeteria.backend_cafeteria.dto.request;

import com.cafeteria.backend_cafeteria.dto.enums.EstadoOrden;

public record CambiarEstadoRequestDTO(
        EstadoOrden estado
) {
}

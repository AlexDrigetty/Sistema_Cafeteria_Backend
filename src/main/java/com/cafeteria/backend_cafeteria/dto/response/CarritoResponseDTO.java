package com.cafeteria.backend_cafeteria.dto.response;

import java.util.List;

public record CarritoResponseDTO(
        Long carritoId,
        List<ItemCarritoResponseDTO> items,
        double total
) {

}

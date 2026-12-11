package com.cafeteria.backend_cafeteria.dto.request;

public record ItemCarritoRequestDTO(
        Long productoId,
        Integer cantidad
) {
}

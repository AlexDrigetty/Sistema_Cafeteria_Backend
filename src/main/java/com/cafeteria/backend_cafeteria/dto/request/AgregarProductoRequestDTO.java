package com.cafeteria.backend_cafeteria.dto.request;

public record AgregarProductoRequestDTO(
        Long carritoId,
        Long productoId,
        Integer cantidad
) {
}

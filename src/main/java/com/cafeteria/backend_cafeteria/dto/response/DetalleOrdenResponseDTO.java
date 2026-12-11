package com.cafeteria.backend_cafeteria.dto.response;

public record DetalleOrdenResponseDTO(
        Long id,
        String nombreProducto,
        Double precio,
        Integer cantidad,
        Double total
) {
}

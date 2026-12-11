package com.cafeteria.backend_cafeteria.dto.response;

public record ItemCarritoResponseDTO(
        Long id,
        Long productoId,
        String nombreProducto,
        double precioUnitario,
        Integer cantidad,
        double subtotal
) {}
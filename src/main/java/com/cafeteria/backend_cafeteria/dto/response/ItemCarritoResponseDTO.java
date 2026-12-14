package com.cafeteria.backend_cafeteria.dto.response;

public record ItemCarritoResponseDTO(
        Long id,
        Long productoId,
        String nombreProducto,
        String nombreCategoria,
        double precioUnitario,
        Integer cantidad,
        double subtotal
) {}
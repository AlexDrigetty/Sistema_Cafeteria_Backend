package com.cafeteria.backend_cafeteria.dto.response;

public record ProductoResponseDTO(
        Long id,
        String nombre,
        Double precio,
        Integer stock,
        CategoriaResumenResponseDTO categoria
) {
}

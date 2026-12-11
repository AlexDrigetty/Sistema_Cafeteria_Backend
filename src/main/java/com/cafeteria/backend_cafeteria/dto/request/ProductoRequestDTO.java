package com.cafeteria.backend_cafeteria.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ProductoRequestDTO(

        @NotBlank(message = "El nombre no debe estar vacio")
        @Size(min = 10, max = 150, message = "El nombre debe de tener como minimo 10 caracteres y como maximo 150")
        String nombre,

        @NotNull(message = "El precio es obligatorio")
        @Positive(message = "El precio debe ser mayor a 0")
        Double precio,

        @NotNull(message = "El stock es obligatorio")
        @Positive(message = "El stock debe ser mayor a 0")
        Integer stock,

        @NotNull(message = "El ID de la categoria es obligatorio")
        @Positive(message = "El ID de la categoria debe ser válido")
        Long categoriaId
) {}
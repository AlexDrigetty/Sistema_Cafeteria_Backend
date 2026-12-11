package com.cafeteria.backend_cafeteria.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoriaRequestDTO(
        @NotBlank(message = "El nombre de la categoria no debe estar vacio")
        @Size(min = 10, max = 150, message = "El nombre debe de tener como minimo 10 caracteres y como maximo 150")
        String nombre
) {
}

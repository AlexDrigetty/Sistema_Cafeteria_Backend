package com.cafeteria.backend_cafeteria.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequestDTO(

        @NotBlank(message = "El campo email es obligatorio ")
        @Email(message = "Debe ser un formato de correo válido")
        String email,

        @NotBlank(message = "El campo password es obligatorio")
        String password
) {
}

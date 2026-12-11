package com.cafeteria.backend_cafeteria.dto.request;

import com.cafeteria.backend_cafeteria.validations.PasswordValid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegistroRequestDTO (
        @NotBlank(message = "El nombre es obligatorio")
        String nombre,

        @NotBlank(message = "El correo es obligatorio")
        @Email(message = "Debe ser un formato de correo válido")
        String email,

        @NotBlank(message = "La contraseña es obligatoria")
        @PasswordValid
        String password
){
}

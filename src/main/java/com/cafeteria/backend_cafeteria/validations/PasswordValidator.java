package com.cafeteria.backend_cafeteria.validations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordValidator implements ConstraintValidator<PasswordValid, String> {
    @Override
    public boolean isValid(String password, ConstraintValidatorContext context) {
        if (password == null){
            return false;
        }

        context.disableDefaultConstraintViolation();

        boolean valido = true;
        if (password.length() < 8){
            context.buildConstraintViolationWithTemplate("La contraseña debe de tener al menos 8 caracteres")
                    .addConstraintViolation();
            valido = false;
        }

        if (!password.matches(".*[a-z].*")) {
            context.buildConstraintViolationWithTemplate("La contraseña debe contener al menos una letra minúscula")
                    .addConstraintViolation();
            valido = false;
        }
        if (!password.matches(".*[A-Z].*")) {
            context.buildConstraintViolationWithTemplate("La contraseña debe contener al menos una letra mayúscula")
                    .addConstraintViolation();
            valido = false;
        }
        if (!password.matches(".*\\d.*")) {
            context.buildConstraintViolationWithTemplate("La contraseña debe contener al menos un número")
                    .addConstraintViolation();
            valido = false;
        }

        return valido;
    }
}

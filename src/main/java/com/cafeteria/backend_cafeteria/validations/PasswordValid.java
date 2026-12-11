package com.cafeteria.backend_cafeteria.validations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PasswordValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface PasswordValid {
    String message() default "La contraseña no cumple con los siguientes requisitos";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

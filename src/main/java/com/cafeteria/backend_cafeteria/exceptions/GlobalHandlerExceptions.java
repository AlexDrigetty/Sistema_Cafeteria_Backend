package com.cafeteria.backend_cafeteria.exceptions;

import com.cafeteria.backend_cafeteria.dto.response.ErrorResponseDTO;
import com.cafeteria.backend_cafeteria.dto.response.ValidationErrorResponseDTO;
import com.cafeteria.backend_cafeteria.exceptions.errores.CarritoNoEncontrado;
import com.cafeteria.backend_cafeteria.exceptions.errores.CategoriaNoEncontrada;
import com.cafeteria.backend_cafeteria.exceptions.errores.ProductoNoEncontrado;
import com.cafeteria.backend_cafeteria.exceptions.errores.StockInsuficienteException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalHandlerExceptions {

    @ExceptionHandler(ProductoNoEncontrado.class)
    public ResponseEntity<ErrorResponseDTO> productoNoEncontrado(ProductoNoEncontrado p, HttpServletRequest r){
        ErrorResponseDTO error = new ErrorResponseDTO(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                p.getMessage(),
                r.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(CategoriaNoEncontrada.class)
    public ResponseEntity<ErrorResponseDTO> categoriaNoEncontrada(CategoriaNoEncontrada c, HttpServletRequest r){
        ErrorResponseDTO error = new ErrorResponseDTO(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                c.getMessage(),
                r.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(StockInsuficienteException.class)
    public ResponseEntity<ErrorResponseDTO> StockInsuficienteException(StockInsuficienteException ex, HttpServletRequest r){
        ErrorResponseDTO error = new ErrorResponseDTO(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                ex.getMessage(),
                r.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(CarritoNoEncontrado.class)
    public ResponseEntity<ErrorResponseDTO> CarritoNoEncontrado(CarritoNoEncontrado ex, HttpServletRequest r){
        ErrorResponseDTO error = new ErrorResponseDTO(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                ex.getMessage(),
                r.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDTO> handleIllegalArgumentException(IllegalArgumentException ex, HttpServletRequest r) {
        ErrorResponseDTO error = new ErrorResponseDTO(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                ex.getMessage(),
                r.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorResponseDTO> methoExceptions(MethodArgumentNotValidException ex, HttpServletRequest r){
        Map<String, List<String>> campos = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(fieldError -> {
            campos.computeIfAbsent(fieldError.getField(), k -> new ArrayList<>())
                    .add(fieldError.getDefaultMessage());
        });

        ValidationErrorResponseDTO error = new ValidationErrorResponseDTO(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                "Se encontraron los siguientes errores",
                campos,
                r.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResponseDTO> authenticationException(AuthenticationException ex, HttpServletRequest r){
        ErrorResponseDTO error = new ErrorResponseDTO(
                LocalDateTime.now(),
                HttpStatus.UNAUTHORIZED.value(),
                HttpStatus.UNAUTHORIZED.getReasonPhrase(),
                "Credenciales incorrectas. Verifica tu correo o contraseña",
                r.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
    }
}
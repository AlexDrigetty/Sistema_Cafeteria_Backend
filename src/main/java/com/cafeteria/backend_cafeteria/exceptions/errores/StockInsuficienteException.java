package com.cafeteria.backend_cafeteria.exceptions.errores;

public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException(String message) {
        super(message);
    }
}

package com.cafeteria.backend_cafeteria.exceptions.errores;

public class ProductoNoEncontrado extends RuntimeException{
    public ProductoNoEncontrado(String mensaje){
        super(mensaje);
    }
}

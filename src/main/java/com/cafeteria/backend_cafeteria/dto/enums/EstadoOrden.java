package com.cafeteria.backend_cafeteria.dto.enums;

import java.util.List;

public enum EstadoOrden {
    PENDIENTE, PAGADO, EN_PREPARACION, LISTO, COMPLETADO, CANCELADO;

    public boolean puedeTransicionar(EstadoOrden nuevoEstado){
        return switch (this){
            case PENDIENTE ->       List.of(PAGADO, CANCELADO).contains(nuevoEstado);
            case PAGADO ->          List.of(EN_PREPARACION, CANCELADO).contains(nuevoEstado);
            case EN_PREPARACION ->  List.of(LISTO, CANCELADO).contains(nuevoEstado);
            case LISTO ->           List.of(COMPLETADO, CANCELADO).contains(nuevoEstado);
            case COMPLETADO, CANCELADO -> false;
        };
    }
}
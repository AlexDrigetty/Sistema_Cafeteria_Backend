package com.cafeteria.backend_cafeteria.mapper;

import com.cafeteria.backend_cafeteria.dto.response.DetalleOrdenResponseDTO;
import com.cafeteria.backend_cafeteria.entity.DetalleOrden;
import org.springframework.stereotype.Component;

@Component
public class DetalleOrdenMapper {

    public DetalleOrdenResponseDTO toEntityResponse(DetalleOrden de){
        if (de == null) return null;
        return new DetalleOrdenResponseDTO(
                de.getId(), de.getNombreProducto(), de.getPrecio(), de.getCantidad(), de.getSubtotal()
        );
    }
}

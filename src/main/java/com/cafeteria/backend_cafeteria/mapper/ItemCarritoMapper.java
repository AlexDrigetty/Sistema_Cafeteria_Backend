package com.cafeteria.backend_cafeteria.mapper;

import com.cafeteria.backend_cafeteria.dto.response.ItemCarritoResponseDTO;
import com.cafeteria.backend_cafeteria.entity.ItemCarrito;
import org.springframework.stereotype.Component;

@Component
public class ItemCarritoMapper {

public ItemCarritoResponseDTO toResponseDTO(ItemCarrito i){
    if (i == null) return null;
    return new ItemCarritoResponseDTO(
            i.getId(),
            i.getProducto().getId(),
            i.getProducto().getNombre(),
            i.getProducto().getCategoria().getNombre(),
            i.getProducto().getPrecio(),
            i.getCantidad(),
            i.calcularTotalItem()
    );
}
}

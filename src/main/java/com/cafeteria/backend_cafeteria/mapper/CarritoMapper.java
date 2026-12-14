package com.cafeteria.backend_cafeteria.mapper;

import com.cafeteria.backend_cafeteria.dto.response.CarritoResponseDTO;
import com.cafeteria.backend_cafeteria.dto.response.ItemCarritoResponseDTO;
import com.cafeteria.backend_cafeteria.entity.Carrito;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CarritoMapper {
    private final ItemCarritoMapper itemCarritoMapper;

    public CarritoResponseDTO toResponseDTO(Carrito c){
        List<ItemCarritoResponseDTO> items = Optional.ofNullable(c.getItemCarrito())
                .orElse(List.of())
                .stream()
                .map(itemCarritoMapper::toResponseDTO)
                .toList();

        return new CarritoResponseDTO(c.getId(), items, c.calcularSubTotal());
    }
}

package com.cafeteria.backend_cafeteria.mapper;

import com.cafeteria.backend_cafeteria.dto.response.CategoriaResponseDTO;
import com.cafeteria.backend_cafeteria.entity.Categoria;
import org.springframework.stereotype.Component;

@Component
public class CategoriaMapper {
    public CategoriaResponseDTO toResponseDTO(Categoria c){
        if (c == null) return null;
        return new CategoriaResponseDTO(
                c.getId(),
                c.getNombre()
        );
    }
}

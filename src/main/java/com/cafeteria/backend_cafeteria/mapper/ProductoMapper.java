package com.cafeteria.backend_cafeteria.mapper;

import com.cafeteria.backend_cafeteria.dto.request.ProductoRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.CategoriaResumenResponseDTO;
import com.cafeteria.backend_cafeteria.dto.response.ProductoResponseDTO;
import com.cafeteria.backend_cafeteria.entity.Categoria;
import com.cafeteria.backend_cafeteria.entity.Producto;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    public Producto toEntity(ProductoRequestDTO dto, Categoria categoria) {
        if (dto == null) return null;
        Producto p = new Producto();
        p.setNombre(dto.nombre());
        p.setPrecio(dto.precio());
        p.setStock(dto.stock());
        p.setCategoria(categoria);
        return p;
    }

    public ProductoResponseDTO toResponseDTO(Producto p){
        if (p == null) return null;

        return new ProductoResponseDTO(
                p.getId(),
                p.getNombre(),
                p.getPrecio(),
                p.getStock(),
                new CategoriaResumenResponseDTO(
                        p.getCategoria().getId(),
                        p.getCategoria().getNombre()
                )
        );
    }

    public void updateEntity(Producto p, ProductoRequestDTO req, Categoria categoria) {
        if (p == null || req == null) return;
        p.setNombre(req.nombre());
        p.setPrecio(req.precio());
        p.setStock(req.stock());
        p.setCategoria(categoria);
    }
}

package com.cafeteria.backend_cafeteria.service;

import com.cafeteria.backend_cafeteria.dto.request.ProductoRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.ProductoResponseDTO;
import com.cafeteria.backend_cafeteria.entity.Producto;
import java.util.List;

public interface ProductoService {
    List<Producto> listarProducto();
    ProductoResponseDTO crearProducto(ProductoRequestDTO p);
    ProductoResponseDTO obtenerProducto(Long id);
}

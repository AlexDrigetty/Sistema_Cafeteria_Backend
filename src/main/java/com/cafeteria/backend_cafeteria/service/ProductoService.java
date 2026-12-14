package com.cafeteria.backend_cafeteria.service;

import com.cafeteria.backend_cafeteria.dto.request.ProductoRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.ProductoResponseDTO;
import com.cafeteria.backend_cafeteria.entity.Producto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductoService {
    ProductoResponseDTO crearProducto(ProductoRequestDTO p);
    ProductoResponseDTO obtenerProducto(Long id);
    Page<ProductoResponseDTO> obtenerProductosPaginados(int page, int size, String search, Long categoriaId);
    ProductoResponseDTO editarProducto(Long id, ProductoRequestDTO req);
    void eliminarProducto(Long id);
}

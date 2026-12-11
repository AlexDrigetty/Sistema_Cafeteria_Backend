package com.cafeteria.backend_cafeteria.service.impl;

import com.cafeteria.backend_cafeteria.dto.request.ProductoRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.ProductoResponseDTO;
import com.cafeteria.backend_cafeteria.entity.Categoria;
import com.cafeteria.backend_cafeteria.entity.Producto;
import com.cafeteria.backend_cafeteria.exceptions.errores.CategoriaNoEncontrada;
import com.cafeteria.backend_cafeteria.exceptions.errores.ProductoNoEncontrado;
import com.cafeteria.backend_cafeteria.repository.CategoriaRepository;
import com.cafeteria.backend_cafeteria.repository.ProductoRepository;
import com.cafeteria.backend_cafeteria.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Producto> listarProducto(){
        return productoRepository.findAll();
    }

    @Override
    public ProductoResponseDTO crearProducto(ProductoRequestDTO dto) {
        Categoria categoria = categoriaRepository.findById(dto.categoriaId())
                .orElseThrow(()-> new CategoriaNoEncontrada("No se encontro categoria con el id: " + dto.categoriaId()));

        Producto p = new Producto();
        p.setNombre(dto.nombre());
        p.setPrecio(dto.precio());
        p.setStock(dto.stock());
        p.setCategoria(categoria);

        productoRepository.save(p);

        return new ProductoResponseDTO(p.getId(), p.getNombre(), p.getPrecio(), p.getStock(), p.getCategoria().getId());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoResponseDTO obtenerProducto(Long id) {
        Producto p = productoRepository.findById(id)
                .orElseThrow(()-> new ProductoNoEncontrado("El producto no se ha encontrado"));
        return new ProductoResponseDTO(p.getId(), p.getNombre(), p.getPrecio(), p.getStock(), p.getCategoria().getId());
    }
}

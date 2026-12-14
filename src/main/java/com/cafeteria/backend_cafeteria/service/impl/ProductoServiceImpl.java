package com.cafeteria.backend_cafeteria.service.impl;

import com.cafeteria.backend_cafeteria.dto.request.ProductoRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.ProductoResponseDTO;
import com.cafeteria.backend_cafeteria.entity.Categoria;
import com.cafeteria.backend_cafeteria.entity.Producto;
import com.cafeteria.backend_cafeteria.exceptions.errores.CategoriaNoEncontrada;
import com.cafeteria.backend_cafeteria.exceptions.errores.ProductoNoEncontrado;
import com.cafeteria.backend_cafeteria.mapper.ProductoMapper;
import com.cafeteria.backend_cafeteria.repository.CategoriaRepository;
import com.cafeteria.backend_cafeteria.repository.ProductoRepository;
import com.cafeteria.backend_cafeteria.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProductoMapper productoMapper;

    @Override
    public ProductoResponseDTO crearProducto(ProductoRequestDTO dto) {
        Categoria categoria = categoriaRepository.findById(dto.categoriaId())
                .orElseThrow(()-> new CategoriaNoEncontrada("No se encontro categoria con el id: " + dto.categoriaId()));

        Producto p = productoMapper.toEntity(dto, categoria);

        productoRepository.save(p);

        return productoMapper.toResponseDTO(p);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoResponseDTO obtenerProducto(Long id) {
        Producto p = productoRepository.findById(id)
                .orElseThrow(()-> new ProductoNoEncontrado("El producto no se ha encontrado"));
        return productoMapper.toResponseDTO(p);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductoResponseDTO> obtenerProductosPaginados(int page, int size, String search, Long categoriaId) {
        int limite = Math.min(size, 50);
        Pageable pageable = PageRequest.of(page, limite, Sort.by("nombre").ascending());
        Page<Producto> productoPage = productoRepository.buscarProductos(search, categoriaId, pageable);
        return productoPage.map(productoMapper::toResponseDTO);
    }

    @Override
    public ProductoResponseDTO editarProducto(Long id, ProductoRequestDTO req) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNoEncontrado("No se ha encontrado el producto"));

        Categoria categoria = categoriaRepository.findById(req.categoriaId())
                .orElseThrow(() -> new CategoriaNoEncontrada("No se ha encontrado la categoria que desea asignar"));

        productoMapper.updateEntity(producto, req, categoria);

        productoRepository.save(producto);
        return productoMapper.toResponseDTO(producto);
    }

    @Override
    public void eliminarProducto(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNoEncontrado("No se ha encontrado el producto"));

        productoRepository.delete(producto);
    }
}

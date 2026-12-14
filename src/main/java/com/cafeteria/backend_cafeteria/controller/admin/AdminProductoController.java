package com.cafeteria.backend_cafeteria.controller.admin;

import com.cafeteria.backend_cafeteria.dto.request.ProductoRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.ProductoResponseDTO;
import com.cafeteria.backend_cafeteria.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/productos")
public class AdminProductoController {

    private final ProductoService productoService;

    @PostMapping
    public ResponseEntity<ProductoResponseDTO> crearProducto(@Valid @RequestBody ProductoRequestDTO dto){
        var ms = productoService.crearProducto(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ms);
    }

    @GetMapping
    public ResponseEntity<Page<ProductoResponseDTO>> listarProductos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long categoriaId
    ){
        var ms = productoService.obtenerProductosPaginados(page, size, search, categoriaId);
        return ResponseEntity.ok(ms);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> editarProducto(@PathVariable Long id, @Valid @RequestBody ProductoRequestDTO dto) {
        var ms = productoService.editarProducto(id, dto);
        return ResponseEntity.ok(ms);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
}
package com.cafeteria.backend_cafeteria.controller.admin;

import com.cafeteria.backend_cafeteria.dto.request.ProductoRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.ProductoResponseDTO;
import com.cafeteria.backend_cafeteria.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}

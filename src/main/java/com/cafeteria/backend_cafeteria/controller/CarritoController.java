package com.cafeteria.backend_cafeteria.controller;

import com.cafeteria.backend_cafeteria.dto.request.AgregarProductoRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.CarritoResponseDTO;
import com.cafeteria.backend_cafeteria.service.CarritoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/carrito")
public class CarritoController {

    private final CarritoService carritoService;

    @PostMapping("/agregar")
    public ResponseEntity<CarritoResponseDTO> agregarProductoAlCarrito(@RequestBody AgregarProductoRequestDTO dto){
        var ms = carritoService.agregarProducto(dto);
        return ResponseEntity.ok(ms);
    }

    @GetMapping("/{carritoId}")
    public ResponseEntity<CarritoResponseDTO> obtenerCarritoId(@PathVariable Long carritoId){
        var ms = carritoService.obtenerCarritoId(carritoId);
        return ResponseEntity.ok(ms);
    }
}

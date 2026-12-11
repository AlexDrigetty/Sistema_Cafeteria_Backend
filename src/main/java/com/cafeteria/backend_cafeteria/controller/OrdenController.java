package com.cafeteria.backend_cafeteria.controller;

import com.cafeteria.backend_cafeteria.dto.response.OrdenResponseDTO;
import com.cafeteria.backend_cafeteria.service.OrdenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/ordenes")
public class OrdenController {
    private final OrdenService ordenService;

    @PostMapping("/confirmar/{carritoId}")
    public ResponseEntity<OrdenResponseDTO> confirmarOrden(@PathVariable Long carritoId){
        var ms = ordenService.confirmarPedido(carritoId);
        return ResponseEntity.ok(ms);
    }
}

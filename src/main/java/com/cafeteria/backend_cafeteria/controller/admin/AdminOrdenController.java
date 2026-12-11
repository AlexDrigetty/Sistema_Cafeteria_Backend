package com.cafeteria.backend_cafeteria.controller.admin;

import com.cafeteria.backend_cafeteria.dto.request.CambiarEstadoRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.OrdenAdminResponseDTO;
import com.cafeteria.backend_cafeteria.service.OrdenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/ordenes")
public class AdminOrdenController {
    private final OrdenService ordenService;

    @GetMapping
    public ResponseEntity<List<OrdenAdminResponseDTO>> obtenerOrdenes(){
        var ms = ordenService.obtenerOrdenes();
        return ResponseEntity.ok(ms);
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<OrdenAdminResponseDTO> editarEstadoOrden(@PathVariable long id, @RequestBody CambiarEstadoRequestDTO dto){
        var ms = ordenService.editarEstadoOrden(id, dto);
        return ResponseEntity.ok(ms);
    }
}

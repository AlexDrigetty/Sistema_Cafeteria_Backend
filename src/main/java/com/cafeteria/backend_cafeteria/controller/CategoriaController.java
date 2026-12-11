package com.cafeteria.backend_cafeteria.controller;

import com.cafeteria.backend_cafeteria.dto.request.CategoriaRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.CategoriaResponseDTO;
import com.cafeteria.backend_cafeteria.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/categorias")
public class CategoriaController {
    private final CategoriaService categoriaService;

    @GetMapping
    public ResponseEntity<List<CategoriaResponseDTO>> listarCategorias(){
        var ms = categoriaService.obtenerListaCategorias();
        return ResponseEntity.ok(ms);
    }

    @PostMapping
    public ResponseEntity<CategoriaResponseDTO> crearCategoria(@RequestBody CategoriaRequestDTO dto){
        var ms = categoriaService.crearCategoria(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ms);
    }
}

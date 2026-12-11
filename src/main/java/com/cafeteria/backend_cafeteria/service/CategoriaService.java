package com.cafeteria.backend_cafeteria.service;

import com.cafeteria.backend_cafeteria.dto.request.CategoriaRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.CategoriaResponseDTO;

import java.util.List;

public interface CategoriaService {
    CategoriaResponseDTO crearCategoria(CategoriaRequestDTO dto);
    List<CategoriaResponseDTO> obtenerListaCategorias();
}

package com.cafeteria.backend_cafeteria.service;

import com.cafeteria.backend_cafeteria.dto.request.AgregarProductoRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.CarritoResponseDTO;

public interface CarritoService {
    CarritoResponseDTO agregarProducto(AgregarProductoRequestDTO dto);
    CarritoResponseDTO obtenerCarritoId(Long carritoId);
}

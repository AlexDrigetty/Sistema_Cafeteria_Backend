package com.cafeteria.backend_cafeteria.service;

import com.cafeteria.backend_cafeteria.dto.request.CambiarEstadoRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.OrdenAdminResponseDTO;
import com.cafeteria.backend_cafeteria.dto.response.OrdenResponseDTO;

import java.util.List;

public interface OrdenService {
    OrdenResponseDTO confirmarPedido(Long carritoId);
    List<OrdenAdminResponseDTO> obtenerOrdenes();
    OrdenAdminResponseDTO editarEstadoOrden(long id, CambiarEstadoRequestDTO dto);
}

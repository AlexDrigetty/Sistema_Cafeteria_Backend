package com.cafeteria.backend_cafeteria.mapper;

import com.cafeteria.backend_cafeteria.dto.response.DetalleOrdenResponseDTO;
import com.cafeteria.backend_cafeteria.dto.response.OrdenAdminResponseDTO;
import com.cafeteria.backend_cafeteria.dto.response.OrdenResponseDTO;
import com.cafeteria.backend_cafeteria.entity.Orden;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrdenMapper {
    private final DetalleOrdenMapper detalleOrdenMapper;

    public OrdenResponseDTO toResponseDTO(Orden o){
        if (o == null) return null;
        return new OrdenResponseDTO(
                o.getId(),
                o.getFecha(),
                o.getEstado(),
                o.getDetalles().stream()
                        .map(de-> new DetalleOrdenResponseDTO(
                                de.getId(),
                                de.getNombreProducto(),
                                de.getPrecio(),
                                de.getCantidad(),
                                de.getSubtotal()))
                        .toList(),
                o.getTotal());
    }

    public OrdenAdminResponseDTO toResponseAdminDTO(Orden o){
        if (o == null) return null;
        return new OrdenAdminResponseDTO(
                o.getId(),
                o.getFecha(),
                o.getUsuario() != null ? o.getUsuario().getEmail() : "Anonimo",
                o.getDetalles().stream().map(detalleOrdenMapper::toEntityResponse).toList(),
                o.getTotal(),
                o.getEstado());
    }
}

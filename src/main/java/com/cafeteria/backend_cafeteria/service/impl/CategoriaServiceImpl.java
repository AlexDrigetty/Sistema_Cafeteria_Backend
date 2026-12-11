package com.cafeteria.backend_cafeteria.service.impl;

import com.cafeteria.backend_cafeteria.dto.request.CategoriaRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.CategoriaResponseDTO;
import com.cafeteria.backend_cafeteria.entity.Categoria;
import com.cafeteria.backend_cafeteria.repository.CategoriaRepository;
import com.cafeteria.backend_cafeteria.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    @Override
    public CategoriaResponseDTO crearCategoria(CategoriaRequestDTO dto) {
        Categoria c = new Categoria();
        c.setNombre(dto.nombre());
        categoriaRepository.save(c);

        return new CategoriaResponseDTO(c.getId(), c.getNombre());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaResponseDTO> obtenerListaCategorias() {
        List<Categoria> listar = categoriaRepository.findAll();

        return listar.stream()
                .map(c -> new CategoriaResponseDTO(c.getId(), c.getNombre())).toList();
    }
}

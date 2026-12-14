package com.cafeteria.backend_cafeteria.mapper;

import com.cafeteria.backend_cafeteria.dto.request.RegistroRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.LoginResponseDto;
import com.cafeteria.backend_cafeteria.dto.response.RegistroResponseDTO;
import com.cafeteria.backend_cafeteria.entity.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario toEntity(RegistroRequestDTO dto) {
        if (dto == null) return null;
        Usuario u = new Usuario();
        u.setNombre(dto.nombre());
        u.setEmail(dto.email());
        return u;
    }

    public RegistroResponseDTO toRegistroResponseDTO(Usuario u) {
        if (u == null) return null;
        return new RegistroResponseDTO(
                u.getNombre(),
                u.getEmail(),
                u.getRol()
        );
    }

    public LoginResponseDto toLoginResponseDTO(Usuario u, String token) {
        if (u == null) return null;
        return new LoginResponseDto(
                token,
                "Login Exitoso",
                u.getRol()
        );
    }
}
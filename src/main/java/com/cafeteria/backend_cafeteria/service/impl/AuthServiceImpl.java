package com.cafeteria.backend_cafeteria.service.impl;

import com.cafeteria.backend_cafeteria.config.security.JwtService;
import com.cafeteria.backend_cafeteria.dto.enums.RolUsuario;
import com.cafeteria.backend_cafeteria.dto.request.LoginRequestDTO;
import com.cafeteria.backend_cafeteria.dto.request.RegistroRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.LoginResponseDto;
import com.cafeteria.backend_cafeteria.dto.response.RegistroResponseDTO;
import com.cafeteria.backend_cafeteria.entity.Usuario;
import com.cafeteria.backend_cafeteria.mapper.UsuarioMapper;
import com.cafeteria.backend_cafeteria.repository.UsuarioRepository;
import com.cafeteria.backend_cafeteria.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class AuthServiceImpl implements AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authentication;
    private final JwtService jwtService;
    private final UsuarioMapper usuarioMapper;

    @Override
    public RegistroResponseDTO registro(RegistroRequestDTO dto) {
        Optional<Usuario> existe = usuarioRepository.findByEmail(dto.email());

        if (existe.isPresent()){
            throw new IllegalArgumentException("Ya existe un usuario con el correo: " + dto.email());
        }

        Usuario u = usuarioMapper.toEntity(dto);
        u.setPassword(passwordEncoder.encode(dto.password()));
        u.setRol(RolUsuario.CLIENTE);

        usuarioRepository.save(u);

        return usuarioMapper.toRegistroResponseDTO(u);
    }

    @Override
    public LoginResponseDto login(LoginRequestDTO dto) {

        authentication.authenticate(
                new UsernamePasswordAuthenticationToken(dto.email(), dto.password()));

        Usuario correo = usuarioRepository.findByEmail(dto.email())
                .orElseThrow(()-> new IllegalArgumentException("No se ha encontrado el correo en la bd"));

        String token = jwtService.generarToken(correo);

        return usuarioMapper.toLoginResponseDTO(correo, token);
    }
}

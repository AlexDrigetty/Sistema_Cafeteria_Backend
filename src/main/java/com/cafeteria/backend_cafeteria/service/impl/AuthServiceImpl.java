package com.cafeteria.backend_cafeteria.service.impl;

import com.cafeteria.backend_cafeteria.config.security.JwtService;
import com.cafeteria.backend_cafeteria.dto.enums.RolUsuario;
import com.cafeteria.backend_cafeteria.dto.request.LoginRequestDTO;
import com.cafeteria.backend_cafeteria.dto.request.RegistroRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.LoginResponseDto;
import com.cafeteria.backend_cafeteria.dto.response.RegistroResponseDTO;
import com.cafeteria.backend_cafeteria.entity.Usuario;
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

    @Override
    public RegistroResponseDTO registro(RegistroRequestDTO dto) {
        Optional<Usuario> existe = usuarioRepository.findByEmail(dto.email());

        if (existe.isPresent()){
            throw new IllegalArgumentException("Ya existe un usuario con el correo: " + dto.email());
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(dto.nombre());
        usuario.setEmail(dto.email());
        usuario.setPassword(passwordEncoder.encode(dto.password()));
        usuario.setRol(RolUsuario.CLIENTE);

        usuarioRepository.save(usuario);

        return new RegistroResponseDTO(usuario.getNombre(), usuario.getEmail(), usuario.getRol());
    }

    @Override
    public LoginResponseDto login(LoginRequestDTO dto) {

        authentication.authenticate(
                new UsernamePasswordAuthenticationToken(dto.email(), dto.password()));

        Usuario correo = usuarioRepository.findByEmail(dto.email())
                .orElseThrow(()-> new IllegalArgumentException("No se ha encontrado el correo en la bd"));

        String token = jwtService.generarToken(correo);

        return new LoginResponseDto(token, "Login Exitoso", correo.getRol());
    }
}

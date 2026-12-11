package com.cafeteria.backend_cafeteria.controller;

import com.cafeteria.backend_cafeteria.dto.request.LoginRequestDTO;
import com.cafeteria.backend_cafeteria.dto.request.RegistroRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.LoginResponseDto;
import com.cafeteria.backend_cafeteria.dto.response.RegistroResponseDTO;
import com.cafeteria.backend_cafeteria.service.impl.AuthServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthServiceImpl authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginRequestDTO dto){
        var ms = authService.login(dto);
        return ResponseEntity.ok(ms);
    }

    @PostMapping("/register")
    public ResponseEntity<RegistroResponseDTO> register(@Valid @RequestBody RegistroRequestDTO dto){
        var ms = authService.registro(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ms);
    }
}

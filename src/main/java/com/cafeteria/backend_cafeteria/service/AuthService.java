package com.cafeteria.backend_cafeteria.service;

import com.cafeteria.backend_cafeteria.dto.request.LoginRequestDTO;
import com.cafeteria.backend_cafeteria.dto.request.RegistroRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.LoginResponseDto;
import com.cafeteria.backend_cafeteria.dto.response.RegistroResponseDTO;

public interface AuthService {
    RegistroResponseDTO registro(RegistroRequestDTO dto);
    LoginResponseDto login(LoginRequestDTO dto);
}

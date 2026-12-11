package com.cafeteria.backend_cafeteria.config;

import com.cafeteria.backend_cafeteria.dto.enums.RolUsuario;
import com.cafeteria.backend_cafeteria.entity.Usuario;
import com.cafeteria.backend_cafeteria.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class DataInitializer implements CommandLineRunner {

    private final PasswordEncoder passwordEncoder;
    private final UsuarioRepository usuarioRepository;

    @Override
    public void run(String... args) throws Exception {

        if (usuarioRepository.findByEmail("admin@ambercafe.com").isEmpty()){
            Usuario admin = new Usuario();
            admin.setNombre("Administrador");
            admin.setEmail("admin@ambercafe.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRol(RolUsuario.ADMIN);
            usuarioRepository.save(admin);
            log.info("cuenta admin creado correctamente");
        } else {
            log.error("Cuenta de administrador ya registrada en la bd");
        }
    }
}

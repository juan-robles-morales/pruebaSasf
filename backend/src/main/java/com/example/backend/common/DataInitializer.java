package com.example.backend.common;

import com.example.backend.usuario.RolUsuario;
import com.example.backend.usuario.Usuario;
import com.example.backend.usuario.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {
    private final UsuarioRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner init(@Value("${app.admin.email}")  String email, @Value("${app.admin.password}")String password) {
        return args -> {
            if(!userRepository.findByEmail(email).isPresent()) {
                Usuario user = new Usuario();
                user.setEmail(email);
                user.setNombre("admin");
                user.setPassword(passwordEncoder.encode(password));
                user.setRolUsuario(RolUsuario.ADMIN);
                userRepository.save(user);
            }
        };
    }
}

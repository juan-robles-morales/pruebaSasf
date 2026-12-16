package com.example.backend.auth;

import com.example.backend.auth.dto.AuthResponseDTO;
import com.example.backend.auth.dto.UserLoginRequestDTO;
import com.example.backend.auth.dto.UserLoginResponseDTO;
import com.example.backend.common.security.JwtService;
import com.example.backend.usuario.Usuario;
import com.example.backend.usuario.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UsuarioRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional(readOnly = true)
    public AuthResponseDTO login(UserLoginRequestDTO dto){
        Usuario user = userRepository.findByEmail(dto.email())
                .orElseThrow(() -> new BadCredentialsException("Credenciales inválidas"));

        if (!passwordEncoder.matches(dto.password(), user.getPassword())) {
            throw new BadCredentialsException("Credenciales inválidas");
        }

        String token = jwtService.generateToken(user);
        return new AuthResponseDTO(token, toResponse(user));
    };

    private UserLoginResponseDTO toResponse(Usuario usuario){
        return new UserLoginResponseDTO(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getRolUsuario()
        );
    }
}

package com.example.backend.auth.dto;

public record AuthResponseDTO(
        String token,
        UserLoginResponse usuario
) {
}

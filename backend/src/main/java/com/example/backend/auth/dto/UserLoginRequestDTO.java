package com.example.backend.auth.dto;

import jakarta.validation.constraints.NotBlank;

public record UserLoginRequestDTO(
        @NotBlank (message = "El correo es obligatorio")
        String email,
        @NotBlank (message = "Ingrese su contraseña")
        String password
) {
}

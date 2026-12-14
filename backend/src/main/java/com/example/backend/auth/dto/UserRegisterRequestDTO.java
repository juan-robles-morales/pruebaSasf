package com.example.backend.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRegisterRequestDTO(
        @NotBlank(message = "Ingrese un nombe valido")
        String nombre,

        @NotBlank(message = "El correo es obligatorio")
        @Email( message ="Ingrese un correo valido")
        String email,

        @NotBlank(message = "Ingrese una contraseña")
        String password
) {
}

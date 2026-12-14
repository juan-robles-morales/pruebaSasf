package com.example.backend.auth.dto;

import com.example.backend.usuario.RolUsuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Null;

public record UserRegisterDTO(
        @NotBlank(message = "Ingrese un nombe valido")
        String nombre,

        @NotBlank(message = "El correo es obligatorio")
        @Email( message ="Ingrese un correo valido")
        String email,

        @NotBlank(message = "Ingrese una contraseña")
        String password
) {
}

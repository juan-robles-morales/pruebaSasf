package com.example.backend.usuario.dto;

import com.example.backend.usuario.RolUsuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Null;

public record UsuarioRequestDTO(
        @NotBlank(message = "Ingrese un nombe valido")
        String nombre,

        @NotBlank(message = "El correo es obligatorio")
        @Email(message = "Ingrese un correo valido")
        String email,

        @NotBlank(message = "Ingrese una contraseña")
        String password,

        @NotBlank(message = "Envie un valido")
        RolUsuario rolUsuario
) {
}

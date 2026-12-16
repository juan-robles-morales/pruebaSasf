package com.example.backend.auth.dto;

import com.example.backend.usuario.RolUsuario;

public record UserLoginResponseDTO(
        long id,
        String nombre,
        RolUsuario rol
) {
}

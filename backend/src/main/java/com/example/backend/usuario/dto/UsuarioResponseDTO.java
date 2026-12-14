package com.example.backend.usuario.dto;

import com.example.backend.usuario.RolUsuario;

public record UsuarioResponseDTO(
        long id,
        String nombre,
        String email,
        String password,
        RolUsuario rolUsuario
) {
}

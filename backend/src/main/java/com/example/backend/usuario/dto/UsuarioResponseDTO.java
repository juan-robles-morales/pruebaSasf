package com.example.backend.usuario.dto;

import com.example.backend.reserva.dto.ReservaResponseDTO;
import com.example.backend.usuario.RolUsuario;
import jakarta.validation.constraints.Null;

import java.util.List;

public record UsuarioResponseDTO(
        long id,
        String nombre,
        String email,
        @Null
        RolUsuario rolUsuario,
        @Null
        List<ReservaResponseDTO> reservas
) {
}

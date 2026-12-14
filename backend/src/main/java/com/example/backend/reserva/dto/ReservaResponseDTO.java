package com.example.backend.reserva.dto;

import com.example.backend.reserva.EstadoReserva;

import java.time.LocalDate;

public record ReservaResponseDTO(
        long id,
        long usuarioId,
        String usuarioNombre,
        long habitacionId,
        int  habitacionNumero,
        int  capacidad,
        LocalDate fechaEntrada,
        LocalDate fechaSalida,
        EstadoReserva estado,
        double precioTotal
) {
}

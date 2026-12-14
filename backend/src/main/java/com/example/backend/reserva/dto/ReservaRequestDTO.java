package com.example.backend.reserva.dto;

import com.example.backend.reserva.EstadoReserva;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;

import java.time.LocalDate;

public record ReservaRequestDTO(
        @NotNull(message = "El  usuario es obligaorio")
        long usuarioId,

        @NotNull(message = "La habitación es obligatoria")
        long habitacionId,

        @NotNull(message = "lA fecha y hota entrada es obligatoria")
        LocalDate fechaEntrada,

        @NotNull(message = "La Fecha y hora de salida es obligatoria")
        LocalDate fechaSalida,

        @NotNull(message ="El precio total es obligatorio")
        double precioTotal,

        @Null
        EstadoReserva estado
) {
}

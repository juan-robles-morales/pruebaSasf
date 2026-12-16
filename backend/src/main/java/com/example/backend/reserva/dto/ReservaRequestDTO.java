package com.example.backend.reserva.dto;

import com.example.backend.pago.MetodoPago;
import com.example.backend.reserva.EstadoReserva;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record ReservaRequestDTO(
        @NotNull(message = "El  usuario es obligaorio")
        long usuarioId,

        @NotNull(message = "La habitación es obligatoria")
        long habitacionId,

        @FutureOrPresent(message = "La fecha no puede ser anterior a hoy")
        @NotNull(message = "La fecha de entrada es obligatoria")
        LocalDate fechaEntrada,

        @Future(message = "La fecha no puede ser hoy o anterior")
        @NotNull(message = "La Fecha  de salida es obligatoria")
        LocalDate fechaSalida,

        MetodoPago metodoPago
) {
        @AssertTrue(message = "La fecha de salida debe ser posterior a la fecha de entrada")
        public boolean isRangoFechasValido() {
                if (fechaEntrada == null || fechaSalida == null) {
                        return true;
                }
                return fechaSalida.isAfter(fechaEntrada);
        }
}

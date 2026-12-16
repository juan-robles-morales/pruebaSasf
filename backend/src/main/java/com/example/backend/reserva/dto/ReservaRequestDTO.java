package com.example.backend.reserva.dto;

import com.example.backend.pago.MetodoPago;
import com.example.backend.reserva.EstadoReserva;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record ReservaRequestDTO(

        @Schema(description = "Id del usuario dueño", example = "1")
        @NotNull(message = "El  usuario es obligaorio")
        long usuarioId,

        @Schema(description = "Id de la habitación", example = "5")
        @NotNull(message = "La habitación es obligatoria")
        long habitacionId,

        @Schema(description = "Fecha de entrada", example = "2026-12-20")
        @FutureOrPresent(message = "La fecha no puede ser anterior a hoy")
        @NotNull(message = "La fecha de entrada es obligatoria")
        LocalDate fechaEntrada,

        @Schema(description = "Fecha de salida", example = "2026-12-23")
        @Future(message = "La fecha no puede ser hoy o anterior")
        @NotNull(message = "La Fecha  de salida es obligatoria")
        LocalDate fechaSalida,

        @Schema(description = "Método de pago")
        @NotBlank(message = "Elija un metodo de pago valido")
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

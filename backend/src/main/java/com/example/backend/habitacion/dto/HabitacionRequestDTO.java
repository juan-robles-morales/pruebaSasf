package com.example.backend.habitacion.dto;

import com.example.backend.habitacion.EstadoHabitacion;
import jakarta.validation.constraints.*;

public record HabitacionRequestDTO(
        @NotNull(message = "El numero es obligatorio")
        @Positive(message = "Escoga un numero de habitacion valido")
        int numero,

        @NotNull(message = "La cantidad es obligatoria")
        @Positive(message = "Escoga un numero de habitacion valido")
        int cantidad,

        @PositiveOrZero(message = "La tarifa de ser positiva")
        double tarifa,

        @NotNull(message = "El estado es obligatorio")
        EstadoHabitacion estadoHabitacion
) {
}

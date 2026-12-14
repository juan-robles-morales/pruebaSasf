package com.example.backend.habitacion.dto;

import com.example.backend.habitacion.EstadoHabitacion;

public record HabitacionrResponseDTO(
        long id,
        int numero,
        int cantidad,
        double tarfia,
        EstadoHabitacion estadoHabitacion
) {
}

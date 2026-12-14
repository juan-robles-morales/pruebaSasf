package com.example.backend.pago.dto;

import com.example.backend.pago.EstadoPago;
import com.example.backend.pago.MetodoPago;

public record PagoRequestDTO(
        long id,
        long reservaId,
        MetodoPago metodo,
        EstadoPago estado
) {
}

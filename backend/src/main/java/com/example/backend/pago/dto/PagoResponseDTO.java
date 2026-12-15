package com.example.backend.pago.dto;

import com.example.backend.pago.EstadoPago;
import com.example.backend.pago.MetodoPago;
import com.example.backend.reserva.EstadoReserva;

public record PagoResponseDTO(
        long id,
        long reservaId,
        EstadoReserva estadoReserva,
        MetodoPago metodo,
        EstadoPago estado,
        double monto
) {
}

package com.example.backend.reserva;

import com.example.backend.habitacion.Habitacion;
import com.example.backend.usuario.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="usuario_id", nullable = false )
    private  Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="habitacion_id", nullable = false )
    private Habitacion habitacion;

    @Column(nullable = false)
    private int capacidad;

    @Column(nullable = false)
    private LocalDate fechaEntrada;

    @Column(nullable = false)
    private LocalDate fechaSalida;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoReserva estado;

    @Column(nullable = false)
    private double precioTotal;
}

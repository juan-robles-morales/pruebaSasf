package com.example.backend.habitacion;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Habitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private int numero;

    @Column(nullable = false)
    private int cantidad;

    @Column(nullable = false)
    private double tarifa;

    @Column(nullable = false)
    private EstadoHabitacion estadoHabitacion;
}

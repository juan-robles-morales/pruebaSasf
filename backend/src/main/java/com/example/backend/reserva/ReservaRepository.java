package com.example.backend.reserva;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    List<Reserva> findByUsuarioId(Long id);
    boolean existsByHabitacionIdAndIdNotAndFechaEntradaLessThanEqualAndFechaSalidaGreaterThanEqualAndEstado(
            long habitacionId,//por habitacion
            long id,// AND excluir la propia
            LocalDate fechaSalida,// AND antes o igual que fechaSalida
            LocalDate fechaEntrada,// AND despues o igual que fechaEndara
            EstadoReserva estado);//AND estado Confirmado

    boolean existsByHabitacionIdAndFechaEntradaLessThanEqualAndFechaSalidaGreaterThanEqualAndEstado(
            long habitacionId,//por habitacion
            LocalDate fechaSalida,// AND antes o igual que fechaSalida
            LocalDate fechaEntrada,// AND despues o igual que fechaEndara
            EstadoReserva estado);//AND estado Confirmado

    Optional<Reserva> findByIdAndEstado(long id, EstadoReserva estado);
}

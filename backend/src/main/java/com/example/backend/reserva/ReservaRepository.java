package com.example.backend.reserva;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    List<Reserva> findByUsuarioId(Long id);
    boolean existsByFechaEntradaLessThanEqualAndFechaSalidaGreaterThanEqual(LocalDate fechaSalida, LocalDate fechaEntrada);
}

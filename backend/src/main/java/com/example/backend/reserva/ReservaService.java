package com.example.backend.reserva;

import com.example.backend.habitacion.Habitacion;
import com.example.backend.habitacion.HabitacionRepository;
import com.example.backend.pago.MetodoPago;
import com.example.backend.pago.PagoServicio;
import com.example.backend.reserva.dto.ReservaRequestDTO;
import com.example.backend.reserva.dto.ReservaResponseDTO;
import com.example.backend.usuario.Usuario;
import com.example.backend.usuario.UsuarioRepository;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservaService {
    private final ReservaRepository reservaRepository;
    private final UsuarioRepository usuarioRepository;
    private final HabitacionRepository habitacionRepository;
    private final PagoServicio pagoservice;

    @Transactional(readOnly = true )
    public List<ReservaResponseDTO> getAll(){
        return reservaRepository.findAll().stream().
                map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ReservaResponseDTO getById(long id){
        return toResponse(reservaRepository.findById(id).orElseThrow(EntityNotFoundException::new));
    }

    @Transactional(readOnly = true)
    public List<ReservaResponseDTO> getByUsuarioId(long id){
        return reservaRepository.findByUsuarioId(id).stream().
                map(this::toResponse).toList();
    }

    @Transactional
    public ReservaResponseDTO create(ReservaRequestDTO dto){

        if(reservaRepository.existsByHabitacionIdAndFechaEntradaLessThanEqualAndFechaSalidaGreaterThanEqualAndEstado(
                dto.habitacionId(),
                dto.fechaSalida(),
                dto.fechaEntrada(),
                EstadoReserva.CONFIRMADA)){
            throw new EntityExistsException("Horario no disponible");
        };

        Habitacion habitacion = habitacionRepository.findById(dto.habitacionId()).orElseThrow(
                ()->new EntityNotFoundException("No existe la habitacion a actualizar"));;
        Usuario usuario = usuarioRepository.getReferenceById(dto.usuarioId());
        Reserva r = new Reserva();
        r.setUsuario(usuario);
        r.setHabitacion(habitacion);
        r.setFechaEntrada(dto.fechaEntrada());
        r.setFechaSalida(dto.fechaSalida());

        r.setPrecioTotal(calcularMonto(dto.fechaEntrada(), dto.fechaSalida(),habitacion.getTarifa()));

        return toResponse(reservaRepository.save(r));
    }

    @Transactional
    public ReservaResponseDTO update(ReservaRequestDTO dto, long id){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof Long userId)) {
            throw new AccessDeniedException("No autenticado");
        }
        boolean esAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        Reserva r = reservaRepository.findByIdAndEstado(id, EstadoReserva.CONFIRMADA).orElseThrow(
                ()->new EntityNotFoundException("No existe la reserva a actualizar o fue cancelada"));

        if (!esAdmin && r.getUsuario().getId() != userId) {
            throw new AccessDeniedException("No puede editar esta reserva");
        }
        long nuevoUsuarioId = esAdmin ? dto.usuarioId() : userId;

        if(!dto.fechaSalida().isAfter(dto.fechaEntrada())){
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la entrada");
        }
        if(reservaRepository.existsByHabitacionIdAndIdNotAndFechaEntradaLessThanEqualAndFechaSalidaGreaterThanEqualAndEstado(
                dto.habitacionId(),
                id,
                dto.fechaSalida(),
                dto.fechaEntrada(),
                EstadoReserva.CONFIRMADA)){
            throw new EntityExistsException("Horario no disponible");
        };
        Usuario u = usuarioRepository.findById(nuevoUsuarioId).orElseThrow(()-> new EntityNotFoundException("No existe el usuario"));

        Habitacion h = habitacionRepository.findById(dto.habitacionId()).orElseThrow(()-> new EntityNotFoundException("No existe el numero de habitacion"));

        r.setUsuario(u);
        r.setHabitacion(h);
        r.setFechaEntrada(dto.fechaEntrada());
        r.setFechaSalida(dto.fechaSalida());
        r.setPrecioTotal(calcularMonto(dto.fechaEntrada(), dto.fechaSalida(),h.getTarifa()));

        Reserva reservaGuardada = reservaRepository.save(r);
        pagoservice.crearPagoInmediato(reservaGuardada, MetodoPago.TARJETA);
        return toResponse(reservaRepository.save(r));
    }

    @Transactional
    public void cancelar(long id){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof Long userId)) {
            throw new AccessDeniedException("No autenticado");
        }
        boolean esAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        Reserva r = reservaRepository.findById(id).orElseThrow(
                ()->new EntityNotFoundException("No existe la reserva a cancelar"));

        if (!esAdmin && r.getUsuario().getId() != userId) {
            throw new AccessDeniedException("No puede cancelar esta reserva");
        }

        r.setEstado(EstadoReserva.CANCELADA);
        reservaRepository.save(r);
    }

    private ReservaResponseDTO toResponse(Reserva reserva) {
        return new ReservaResponseDTO(
                reserva.getId(),
                reserva.getUsuario().getId(),
                reserva.getUsuario().getNombre(),
                reserva.getHabitacion().getId(),
                reserva.getHabitacion().getNumero(),
                reserva.getCapacidad(),
                reserva.getFechaEntrada(),
                reserva.getFechaSalida(),
                reserva.getEstado(),
                reserva.getPrecioTotal()
        );
    }

    private double calcularMonto(LocalDate fechaInicio , LocalDate fechaFinal, double tarifa){
        long numNoches = ChronoUnit.DAYS.between(fechaInicio, fechaFinal);
        return tarifa * (numNoches+1);
    }
}

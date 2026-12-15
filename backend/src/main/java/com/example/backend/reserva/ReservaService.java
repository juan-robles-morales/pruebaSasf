package com.example.backend.reserva;

import com.example.backend.habitacion.Habitacion;
import com.example.backend.habitacion.HabitacionRepository;
import com.example.backend.reserva.dto.ReservaRequestDTO;
import com.example.backend.reserva.dto.ReservaResponseDTO;
import com.example.backend.usuario.Usuario;
import com.example.backend.usuario.UsuarioRepository;
import com.example.backend.usuario.UsuarioService;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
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
    private final HabitacionRepository habitacionRespository;
    private final UsuarioService usuarioService;

    @Transactional(readOnly = true )
    public List<ReservaResponseDTO> getAll(){
        return reservaRepository.findAll().stream().
                map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ReservaResponseDTO getById(long id){
        return toResponse(reservaRepository.findById(id).orElseThrow(EntityNotFoundException::new));
    }

    @Transactional
    public ReservaResponseDTO create(ReservaRequestDTO dto){

        if(reservaRepository.existsByFechaEntradaLessThanEqualAndFechaSalidaGreaterThanEqual(dto.fechaSalida(), dto.fechaEntrada())){
            throw new EntityExistsException("Conflicto horario choca con otra reserva");
        };

        Habitacion habitacion = habitacionRespository.getReferenceById(dto.habitacionId());
        Usuario usuario = usuarioRepository.getReferenceById(dto.usuarioId());
        Reserva r = new Reserva();
        r.setUsuario(usuario);
        r.setHabitacion(habitacion);
        r.setFechaEntrada(dto.fechaEntrada());
        r.setFechaSalida(dto.fechaSalida());
        r.setEstado(dto.estado());
        r.setPrecioTotal(calcularMonto(dto.fechaEntrada(), dto.fechaSalida()));

        return toResponse(reservaRepository.save(r));
    }

    @Transactional
    public ReservaResponseDTO update(ReservaRequestDTO dto, long id){
        Usuario u = usuarioRepository.findById(dto.usuarioId()).orElseThrow(()-> new EntityNotFoundException("No existe el usuario"));
        //comparar el usuario sea el dueño
        Reserva r = reservaRepository.findById(id).orElseThrow(
                ()->new EntityNotFoundException("No existe la reserva a actualizar"));

        Habitacion h = habitacionRespository.findById(dto.habitacionId()).orElseThrow(()-> new EntityNotFoundException("No existe el usuario"));

        r.setUsuario(u);
        r.setHabitacion(h);
        r.setFechaEntrada(dto.fechaEntrada());
        r.setFechaSalida(dto.fechaSalida());
        r.setPrecioTotal(calcularMonto(dto.fechaEntrada(), dto.fechaSalida()));
        return toResponse(reservaRepository.save(r));
    }

    @Transactional
    public void deleteById(long id){
        Reserva r = reservaRepository.findById(id).orElseThrow(
                ()->new EntityNotFoundException("No existe la reserva a eliminar"));

        reservaRepository.deleteById(id);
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

    private long calcularMonto(LocalDate fechaInicio , LocalDate fechaFinal){
        long numNoches = ChronoUnit.DAYS.between(fechaInicio, fechaFinal);
        return numNoches+1;
    }
}

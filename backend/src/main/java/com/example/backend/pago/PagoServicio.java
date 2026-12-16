package com.example.backend.pago;

import com.example.backend.pago.dto.PagoRequestDTO;
import com.example.backend.pago.dto.PagoResponseDTO;
import com.example.backend.reserva.EstadoReserva;
import com.example.backend.reserva.Reserva;
import com.example.backend.reserva.ReservaRepository;
import com.example.backend.usuario.Usuario;
import com.example.backend.usuario.UsuarioRepository;
import com.example.backend.usuario.dto.UsuarioResponseDTO;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PagoServicio {
    private final PagoRepository pagoRepository;
    private final ReservaRepository reservaRepository;

    @Transactional(readOnly = true)
    public List<PagoResponseDTO> getAll(){
        return pagoRepository.findAll().stream().
                map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public PagoResponseDTO getById(long id){
        return toResponse(pagoRepository.findById(id).orElseThrow(EntityNotFoundException::new));
    }

    @Transactional
    public PagoResponseDTO create(PagoRequestDTO dto){
        Reserva r = reservaRepository.findById(dto.reservaId()).orElseThrow(
                ()->new EntityNotFoundException("No existe la reserva"));

        Pago p = new Pago();
        p.setReserva(r);
        p.setMonto(r.getPrecioTotal());
        p.setEstado(EstadoPago.PENDIENTE);
        p.setFechaHora(LocalDateTime.now());
        p.setMetodo(dto.metodo());

        return toResponse(pagoRepository.save(p));
    }

    @Transactional
    public PagoResponseDTO update(PagoRequestDTO dto, long id){
        Pago pago = pagoRepository.findById(id).orElseThrow(
                ()->new EntityNotFoundException("No existe la refrencia de pago"));
        Reserva r = reservaRepository.findById(dto.reservaId()).orElseThrow(
                ()->new EntityNotFoundException("La reserva no existe"));;
        pago.setFechaHora(LocalDateTime.now());
        pago.setEstado(dto.estado());
        pago.setMetodo(dto.metodo());
        pago.setMonto(r.getPrecioTotal());
        return toResponse(pagoRepository.save(pago));
    }

    @Transactional
    public void deleteById(long id){
        if(pagoRepository.existsById(id)){
            pagoRepository.deleteById(id);
        }
    }

    @Transactional
    public PagoResponseDTO crearPagoInmediato(Reserva reserva, MetodoPago metodo) { // Cambia String por tu enum si metodo es Enum
        Pago p = new Pago();
        p.setReserva(reserva);
        p.setMonto(reserva.getPrecioTotal());
        p.setEstado(EstadoPago.COMPLETADO);
        p.setFechaHora(LocalDateTime.now());
        p.setMetodo(metodo);

        return toResponse(pagoRepository.save(p));
    }

    private PagoResponseDTO toResponse(Pago p){
        return new PagoResponseDTO(
        p.getId(),
        p.getReserva().getId(),
        p.getReserva().getEstado(),
        p.getMetodo(),
        p.getEstado(),
        p.getMonto()) ;
    }

}

package com.example.backend.habitacion;

import com.example.backend.habitacion.dto.HabitacionRequestDTO;
import com.example.backend.habitacion.dto.HabitacionrResponseDTO;
import com.example.backend.pago.EstadoPago;
import com.example.backend.pago.Pago;
import com.example.backend.pago.dto.PagoRequestDTO;
import com.example.backend.pago.dto.PagoResponseDTO;
import com.example.backend.reserva.Reserva;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HabitacionService {

    private final HabitacionRepository habitacionRepository;

    @Transactional(readOnly = true)
    public List<HabitacionrResponseDTO> getAll(){
        return habitacionRepository.findAll().stream().
                map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public HabitacionrResponseDTO getById(long id){
        if(!habitacionRepository.existsById(id)){
            throw new EntityExistsException("La habitacion no se encuentra reistrada");
        }
        return toResponse(habitacionRepository.findById(id).orElseThrow(EntityNotFoundException::new));
    }

    @Transactional
    public HabitacionrResponseDTO create(HabitacionRequestDTO dto){
        if(habitacionRepository.existsByNumero(dto.numero())){
            throw new EntityExistsException("Ya existe una hbaitacion con ese numero");
        }

        Habitacion habitacion=new Habitacion();
        habitacion.setNumero(dto.numero());
        habitacion.setCantidad(dto.cantidad());
        habitacion.setTarifa(dto.tarifa());

        return toResponse(habitacionRepository.save(habitacion));
    }

    @Transactional
    public HabitacionrResponseDTO update(HabitacionRequestDTO dto, long id){
        Habitacion habitacion = habitacionRepository.findById(id).orElseThrow(
                ()->new EntityNotFoundException("No existe la habitacion"));
        habitacion.setNumero(dto.numero());
        habitacion.setCantidad(dto.cantidad());
        habitacion.setTarifa(dto.tarifa());

        return toResponse(habitacionRepository.save(habitacion));
    }

    @Transactional
    public void deleteById(long id){
        if(habitacionRepository.existsById(id)){
            habitacionRepository.deleteById(id);
        }
    }


    private HabitacionrResponseDTO toResponse(Habitacion h){
        return new HabitacionrResponseDTO(
            h.getId(),
            h.getNumero(),
            h.getCantidad(),
            h.getTarifa(),
            h.getEstadoHabitacion()
        );
    }
}

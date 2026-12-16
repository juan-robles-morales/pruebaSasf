package com.example.backend.habitacion;

import com.example.backend.habitacion.dto.HabitacionRequestDTO;
import com.example.backend.habitacion.dto.HabitacionResponseDTO;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HabitacionService {

    private final HabitacionRepository habitacionRepository;

    @Transactional(readOnly = true)
    public List<HabitacionResponseDTO> getAll(){
        return habitacionRepository.findAll().stream().
                map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public HabitacionResponseDTO getById(long id){
        if(!habitacionRepository.existsById(id)){
            throw new EntityExistsException("La habitacion no se encuentra reistrada");
        }
        return toResponse(habitacionRepository.findById(id).orElseThrow(EntityNotFoundException::new));
    }

    @Transactional
    public HabitacionResponseDTO create(HabitacionRequestDTO dto){
        if(habitacionRepository.existsByNumero(dto.numero())){
            throw new EntityExistsException("Ya existe una hbaitacion con ese numero");
        }

        Habitacion habitacion=new Habitacion();
        habitacion.setNumero(dto.numero());
        habitacion.setCantidad(dto.cantidad());
        habitacion.setTarifa(dto.tarifa());
        habitacion.setEstadoHabitacion(dto.estadoHabitacion());

        return toResponse(habitacionRepository.save(habitacion));
    }

    @Transactional
    public HabitacionResponseDTO update( long id, HabitacionRequestDTO dto){
        Habitacion habitacion = habitacionRepository.findById(id).orElseThrow(
                ()->new EntityNotFoundException("No existe la habitacion"));
        habitacion.setNumero(dto.numero());
        habitacion.setCantidad(dto.cantidad());
        habitacion.setTarifa(dto.tarifa());
        habitacion.setEstadoHabitacion(dto.estadoHabitacion());

        return toResponse(habitacionRepository.save(habitacion));
    }

    @Transactional
    public void deleteById(long id){
        if(habitacionRepository.existsById(id)){
            habitacionRepository.deleteById(id);
        }
    }


    private HabitacionResponseDTO toResponse(Habitacion h){
        return new HabitacionResponseDTO(
            h.getId(),
            h.getNumero(),
            h.getCantidad(),
            h.getTarifa(),
            h.getEstadoHabitacion()
        );
    }
}

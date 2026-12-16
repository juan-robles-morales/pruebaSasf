package com.example.backend.habitacion;

import com.example.backend.habitacion.dto.HabitacionRequestDTO;
import com.example.backend.habitacion.dto.HabitacionResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/habitaciones")
public class HabitacionController {
    private HabitacionService habitacionService;

    @GetMapping("/{id}")
    private ResponseEntity<HabitacionResponseDTO> getById(@PathVariable long id){
        return ResponseEntity.ok(habitacionService.getById(id));
    }

    @GetMapping()
    private ResponseEntity<List<HabitacionResponseDTO>> getAll(){
        return ResponseEntity.ok(habitacionService.getAll());
    }

    @PostMapping()
    private ResponseEntity<HabitacionResponseDTO> create(@PathVariable long id,
                                                         @Valid @RequestBody HabitacionRequestDTO dto){
        return ResponseEntity.ok(habitacionService.create(dto));
    }

    @PutMapping("/{id}")
    private ResponseEntity<HabitacionResponseDTO> update(@PathVariable long id,
                                                         @Valid @RequestBody HabitacionRequestDTO dto){
        return ResponseEntity.ok(habitacionService.update(dto,id));
    }

    @DeleteMapping("/{id}")
    private void  deleteById(@PathVariable long id){
        habitacionService.deleteById(id);
    }
}

package com.example.backend.habitacion;

import com.example.backend.habitacion.dto.HabitacionRequestDTO;
import com.example.backend.habitacion.dto.HabitacionResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @PutMapping("/{id}")
    private ResponseEntity<HabitacionResponseDTO> update(@PathVariable long id,
                                                   @RequestBody HabitacionRequestDTO dto){
        return ResponseEntity.ok(habitacionService.update(dto,id));
    }

    @DeleteMapping("/{id}")
    private void  deleteById(@PathVariable long id){
        habitacionService.deleteById(id);
    }
}

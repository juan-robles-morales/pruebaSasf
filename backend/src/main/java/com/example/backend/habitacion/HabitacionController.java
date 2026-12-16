package com.example.backend.habitacion;

import com.example.backend.habitacion.dto.HabitacionRequestDTO;
import com.example.backend.habitacion.dto.HabitacionResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/habitaciones")
@RequiredArgsConstructor
public class HabitacionController {
    private final HabitacionService habitacionService;

    @GetMapping("/{id}")
    public ResponseEntity<HabitacionResponseDTO> getById(@PathVariable("id") long id){
        return ResponseEntity.ok(habitacionService.getById(id));
    }

    @GetMapping()
    public ResponseEntity<List<HabitacionResponseDTO>> getAll(){
        return ResponseEntity.ok(habitacionService.getAll());
    }

    @PostMapping()
    public ResponseEntity<HabitacionResponseDTO> create(@Valid @RequestBody HabitacionRequestDTO dto){
        return ResponseEntity.ok(habitacionService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HabitacionResponseDTO> update(@PathVariable("id") long id,
                                                         @Valid @RequestBody HabitacionRequestDTO dto){
        return ResponseEntity.ok(habitacionService.update(id,dto));
    }

    @DeleteMapping("/{id}")
    public void  deleteById(@PathVariable("id") long id){
        habitacionService.deleteById(id);
    }
}

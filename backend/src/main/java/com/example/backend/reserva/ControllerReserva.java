package com.example.backend.reserva;

import com.example.backend.reserva.dto.ReservaRequestDTO;
import com.example.backend.reserva.dto.ReservaResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/reservas")
@RequiredArgsConstructor
public class ControllerReserva {

    private final ReservaService reservaService;

    @GetMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> getById(@PathVariable long id){
        return ResponseEntity.ok(reservaService.getById(id));
    }

    @GetMapping()
    public ResponseEntity<List<ReservaResponseDTO>> getAll(){
        return ResponseEntity.ok(reservaService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> update(@PathVariable long id,
                                                      @Valid @RequestBody ReservaRequestDTO dto){
        return ResponseEntity.ok(reservaService.update(dto,id));
    }

    @DeleteMapping("/{id}")
    public void  cancelar(@PathVariable long id){
        reservaService.cancelar(id);
    }
}

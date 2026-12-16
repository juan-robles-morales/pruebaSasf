package com.example.backend.pago;

import com.example.backend.pago.dto.PagoRequestDTO;
import com.example.backend.pago.dto.PagoResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/pagoa")
@RequiredArgsConstructor
public class PagoController {

    private final PagoServicio pagoServicio;

    @GetMapping("/{id}")
    private ResponseEntity<PagoResponseDTO> getById(@PathVariable("id") long id){
        return ResponseEntity.ok(pagoServicio.getById(id));
    }

    @GetMapping()
    private ResponseEntity<List<PagoResponseDTO>> getAll(){
        return ResponseEntity.ok(pagoServicio.getAll());
    }

    @PutMapping("/{id}")
    private ResponseEntity<PagoResponseDTO> update(@PathVariable("id") long id,
                                                      @RequestBody PagoRequestDTO dto){
        return ResponseEntity.ok(pagoServicio.update(dto,id));
    }

    @DeleteMapping("/{id}")
    private void  deleteById(@PathVariable("id") long id){
        pagoServicio.deleteById(id);
    }
}

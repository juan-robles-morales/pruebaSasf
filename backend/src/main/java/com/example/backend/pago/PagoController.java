package com.example.backend.pago;

import com.example.backend.pago.dto.PagoRequestDTO;
import com.example.backend.pago.dto.PagoResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@RestController
//@RequestMapping("api/v1/pagoa")
public class PagoController {

    private PagoServicio pagoServicio;

    @GetMapping("/{id}")
    private ResponseEntity<PagoResponseDTO> getById(@PathVariable long id){
        return ResponseEntity.ok(pagoServicio.getById(id));
    }

    @GetMapping()
    private ResponseEntity<List<PagoResponseDTO>> getAll(){
        return ResponseEntity.ok(pagoServicio.getAll());
    }

    @PutMapping("/{id}")
    private ResponseEntity<PagoResponseDTO> update(@PathVariable long id,
                                                      @RequestBody PagoRequestDTO dto){
        return ResponseEntity.ok(pagoServicio.update(dto,id));
    }

    @DeleteMapping("/{id}")
    private void  deleteById(@PathVariable long id){
        pagoServicio.deleteById(id);
    }
}

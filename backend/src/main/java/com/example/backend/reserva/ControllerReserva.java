package com.example.backend.reserva;

import com.example.backend.reserva.dto.ReservaRequestDTO;
import com.example.backend.reserva.dto.ReservaResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Reservas", description = "Consulta, edición y cancelación de reservas")
@RestController
@RequestMapping("api/v1/reservas")
@RequiredArgsConstructor
public class ControllerReserva {

    private final ReservaService reservaService;

    @Operation(summary = "Obtener reserva por id")
    @ApiResponse(responseCode = "404", description = "No existe", content = @Content)
    @GetMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> getById(@PathVariable("id") long id){
        return ResponseEntity.ok(reservaService.getById(id));
    }

    @Operation(summary = "Listar todas las reservas")
    @GetMapping()
    public ResponseEntity<List<ReservaResponseDTO>> getAll(){
        return ResponseEntity.ok(reservaService.getAll());
    }

    @Operation(summary = "Editar reserva",
            description = "Solo el dueño de la reserva o un ADMIN. Un huésped no puede cambiar el usuario.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Reserva actualizada"),
            @ApiResponse(responseCode = "403", description = "La reserva es de otro usuario", content = @Content),
            @ApiResponse(responseCode = "404", description = "Reserva inexistente o cancelada", content = @Content),
            @ApiResponse(responseCode = "409", description = "Horario no disponible", content = @Content)
    })
    @PutMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> update(@PathVariable("id") long id,
                                                      @Valid @RequestBody ReservaRequestDTO dto){
        return ResponseEntity.ok(reservaService.update(dto,id));
    }

    @PostMapping()
    public ResponseEntity<ReservaResponseDTO> create(@Valid @RequestBody ReservaRequestDTO dto){
        return ResponseEntity.ok(reservaService.create(dto));
    }

    @Operation(summary = "Cancelar reserva")
    @ApiResponse(responseCode = "200", description = "Reserva cancelada")
    @DeleteMapping("/{id}")
    public void  cancelar(@PathVariable("id") long id){
        reservaService.cancelar(id);
    }
}

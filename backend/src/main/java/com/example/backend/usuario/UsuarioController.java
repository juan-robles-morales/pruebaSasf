package com.example.backend.usuario;

import com.example.backend.usuario.dto.UsuarioRequestDTO;
import com.example.backend.usuario.dto.UsuarioResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/usuarios")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioService usuarioService;

    @GetMapping("/{id}")
    private ResponseEntity<UsuarioResponseDTO> getById(@PathVariable long id){
        return ResponseEntity.ok(usuarioService.getById(id));
    }

    @GetMapping()
    private ResponseEntity<List<UsuarioResponseDTO>> getAll(){
        return ResponseEntity.ok(usuarioService.getAll());
    }

    @PostMapping()
    private ResponseEntity<UsuarioResponseDTO> create( @RequestBody UsuarioRequestDTO dto){
        return ResponseEntity.ok(usuarioService.create(dto));
    }

    @PutMapping("/{id}")
    private ResponseEntity<UsuarioResponseDTO> update(@PathVariable long id,
                                                     @Valid @RequestBody UsuarioRequestDTO dto){
        return ResponseEntity.ok(usuarioService.update(dto,id));
    }

    @DeleteMapping("/{id}")
    private void  deleteById(@PathVariable long id){
        usuarioService.deleteById(id);
    }
}

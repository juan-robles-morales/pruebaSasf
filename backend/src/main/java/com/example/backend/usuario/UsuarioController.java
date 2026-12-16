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
    public ResponseEntity<UsuarioResponseDTO> getById(@PathVariable("id") long id){
        return ResponseEntity.ok(usuarioService.getById(id));
    }

    @GetMapping()
    public ResponseEntity<List<UsuarioResponseDTO>> getAll(){
        return ResponseEntity.ok(usuarioService.getAll());
    }

    @PostMapping()
    public ResponseEntity<UsuarioResponseDTO> create( @PathVariable("id") UsuarioRequestDTO dto){
        return ResponseEntity.ok(usuarioService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> update(@PathVariable("id") long id,
                                                     @Valid @RequestBody UsuarioRequestDTO dto){
        return ResponseEntity.ok(usuarioService.update(dto,id));
    }

    @DeleteMapping("/{id}")
    public void  deleteById(@PathVariable("id") long id){
        usuarioService.deleteById(id);
    }
}

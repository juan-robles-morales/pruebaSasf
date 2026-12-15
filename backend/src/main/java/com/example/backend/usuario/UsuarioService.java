package com.example.backend.usuario;

import com.example.backend.reserva.dto.ReservaResponseDTO;
import com.example.backend.usuario.dto.UsuarioRequestDTO;
import com.example.backend.usuario.dto.UsuarioResponseDTO;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public  List<UsuarioResponseDTO> getAll(){
        return usuarioRepository.findAll().stream().
                map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO getById(long id){
        return toResponse(usuarioRepository.findById(id).orElseThrow(EntityNotFoundException::new));
    }

    @Transactional
    public UsuarioResponseDTO create(UsuarioRequestDTO dto){

        if(usuarioRepository.existsByEmail(dto.email())){
            throw new EntityExistsException("Ya exiate un usuario con ese rol");
        };

        Usuario u = new Usuario();
        u.setEmail(dto.email());
        u.setNombre(dto.nombre());
        u.setPassword(passwordEncoder.encode(dto.password()));

        return toResponse(usuarioRepository.save(u));
    }

    @Transactional
    public UsuarioResponseDTO update(UsuarioRequestDTO dto, long id){
        Usuario u = usuarioRepository.findById(id).orElseThrow(
                ()->new EntityNotFoundException("No existe el usuario a actualizar"));
        u.setEmail(dto.email());
        u.setNombre(dto.nombre());
        if(passwordEncoder.matches(u.getPassword(), dto.password()))
            u.setPassword(passwordEncoder.encode(dto.password()));

        return toResponse(usuarioRepository.save(u));
    }

    @Transactional
    public void deleteById(long id){
        Usuario u = usuarioRepository.findById(id).orElseThrow(
                ()->new EntityNotFoundException("No existe el usuario a eliminar"));
        if(u.getReservas().stream().count() >0){
            throw new IllegalArgumentException("El usuario tiene reservas relacionadas, no se puede eliminar");
        }
        usuarioRepository.deleteById(id);
    }

    private UsuarioResponseDTO toResponse(Usuario u){

            List<ReservaResponseDTO> reservas = u.getReservas().stream()
                    .map( reserva ->
                        new ReservaResponseDTO(
                                reserva.getId(),
                                u.getId(),
                                u.getNombre(),
                                reserva.getHabitacion().getId(),
                                reserva.getHabitacion().getNumero(),
                                reserva.getCapacidad(),
                                reserva.getFechaEntrada(),
                                reserva.getFechaSalida(),
                                reserva.getEstado(),
                                reserva.getPrecioTotal()
                        )
                    ).toList();
        return new UsuarioResponseDTO(
                u.getId(),
                u.getNombre(),
                u.getEmail(),
                u.getRolUsuario(),
                reservas
        );
    }
}

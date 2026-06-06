package com.litethinking.application.usecase;

import com.litethinking.application.dto.UsuarioRequestDto;
import com.litethinking.application.dto.UsuarioResponseDto;
import com.litethinking.application.mapper.UsuarioMapper;
import com.litethinking.domain.model.Rol;
import com.litethinking.domain.model.Usuario;
import com.litethinking.domain.repository.RolRepository;
import com.litethinking.domain.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CrearUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioResponseDto execute(UsuarioRequestDto dto) {
        if (usuarioRepository.existsByCorreo(new com.litethinking.domain.valueobjects.Email(dto.getCorreo()))) {
            throw new IllegalArgumentException("Ya existe un usuario con ese correo");
        }
        Rol rol = rolRepository.findById(dto.getRolId())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));
        Usuario usuario = UsuarioMapper.toDomain(dto);
        usuario = Usuario.builder()
                .correo(usuario.getCorreo())
                .password(passwordEncoder.encode(dto.getPassword()))
                .rol(rol)
                .build();
        Usuario guardado = usuarioRepository.save(usuario);
        return UsuarioMapper.toResponseDto(guardado);
    }
}

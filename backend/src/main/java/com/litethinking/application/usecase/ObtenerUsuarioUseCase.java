package com.litethinking.application.usecase;

import com.litethinking.application.dto.UsuarioResponseDto;
import com.litethinking.application.mapper.UsuarioMapper;
import com.litethinking.domain.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ObtenerUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;

    public UsuarioResponseDto execute(Long id) {
        return usuarioRepository.findById(id)
                .map(UsuarioMapper::toResponseDto)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }
}

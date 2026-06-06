package com.litethinking.application.usecase;

import com.litethinking.application.dto.UsuarioResponseDto;
import com.litethinking.application.mapper.UsuarioMapper;
import com.litethinking.domain.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListarUsuariosUseCase {

    private final UsuarioRepository usuarioRepository;

    public List<UsuarioResponseDto> execute() {
        return usuarioRepository.findAll().stream()
                .map(UsuarioMapper::toResponseDto)
                .toList();
    }
}

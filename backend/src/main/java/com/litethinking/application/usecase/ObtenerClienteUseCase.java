package com.litethinking.application.usecase;

import com.litethinking.application.dto.ClienteResponseDto;
import com.litethinking.application.mapper.ClienteMapper;
import com.litethinking.domain.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ObtenerClienteUseCase {

    private final ClienteRepository clienteRepository;

    public ClienteResponseDto execute(Long id) {
        return clienteRepository.findById(id)
                .map(ClienteMapper::toResponseDto)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }
}

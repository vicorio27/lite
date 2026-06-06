package com.litethinking.application.usecase;

import com.litethinking.application.dto.ClienteRequestDto;
import com.litethinking.application.dto.ClienteResponseDto;
import com.litethinking.application.mapper.ClienteMapper;
import com.litethinking.domain.model.Cliente;
import com.litethinking.domain.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ActualizarClienteUseCase {

    private final ClienteRepository clienteRepository;

    public ClienteResponseDto execute(Long id, ClienteRequestDto dto) {
        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException("Cliente no encontrado");
        }
        Cliente cliente = Cliente.builder()
                .id(id)
                .nombre(dto.getNombre())
                .email(dto.getEmail())
                .build();
        Cliente guardado = clienteRepository.save(cliente);
        return ClienteMapper.toResponseDto(guardado);
    }
}

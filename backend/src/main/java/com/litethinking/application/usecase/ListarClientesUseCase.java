package com.litethinking.application.usecase;

import com.litethinking.application.dto.ClienteResponseDto;
import com.litethinking.application.mapper.ClienteMapper;
import com.litethinking.domain.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListarClientesUseCase {

    private final ClienteRepository clienteRepository;

    public List<ClienteResponseDto> execute() {
        return clienteRepository.findAll().stream()
                .map(ClienteMapper::toResponseDto)
                .toList();
    }
}

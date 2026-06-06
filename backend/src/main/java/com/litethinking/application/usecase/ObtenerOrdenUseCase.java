package com.litethinking.application.usecase;

import com.litethinking.application.dto.OrdenResponseDto;
import com.litethinking.application.mapper.OrdenMapper;
import com.litethinking.domain.repository.OrdenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ObtenerOrdenUseCase {

    private final OrdenRepository ordenRepository;

    public OrdenResponseDto execute(Long id) {
        return ordenRepository.findById(id)
                .map(OrdenMapper::toResponseDto)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada"));
    }
}
